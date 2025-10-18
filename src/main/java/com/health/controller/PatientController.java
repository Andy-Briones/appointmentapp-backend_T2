package com.health.controller;

import com.health.dto.PatientDTO;
import com.health.model.Patient;
import com.health.service.IPatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/patients")
//@AllArgsConstructor  /* Reemplazar contructor*/
@RequiredArgsConstructor  /*Constructor de la primera variable si esq esta con final*/
@CrossOrigin(origins = "*")
public class PatientController {
    //@Autowired
    private final IPatientService servicee;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<PatientDTO>> findAll(){
        //List<Patient> list = servicee.findAll();
        //Mapeo manual
        /*List<PatientDTO> list = servicee.findAll().stream().map(e-> new PatientDTO(
               e.getIdPatient(), e.getFirstName(), e.getLastName(), e.getDni(), e.getAddress(),
                e.getPhone(), e.getEmail()
        )).toList();

         */
        //Mapeo automático
        //ModelMapper mapper = new ModelMapper();
        //List<PatientDTO> list = servicee.findAll().stream().map(e-> modelMapper.map(e, PatientDTO.class)).toList();
        //List<PatientDTO> list = servicee.findAll().stream().map(this::convertToDto).toList(); //e-> convertToDto(e)
        List<PatientDTO> list = servicee.findAll().stream().map(this::convertToDtoWithLinks).toList(); //e-> convertToDto(e)
        return ResponseEntity.ok(list);
    }

    //Listar unico elemento
    @GetMapping("/{id}")
    public ResponseEntity<PatientDTO> findById(@PathVariable("id") Integer id) {
        //Patient patient = servicee.findById(id);
        //PatientDTO patient = modelMapper.map(servicee.findById(id), PatientDTO.class);
        //PatientDTO patient = convertToDto(servicee.findById(id));
        PatientDTO patient = convertToDtoWithLinks(servicee.findById(id));
        return ResponseEntity.ok(patient);
    }

    @PostMapping
    public ResponseEntity<PatientDTO> save(@Valid @RequestBody PatientDTO dto) throws Exception
    {
        //Patient pat = servicee.save(patient);
        //Patient pat = servicee.save(modelMapper.map(dto, Patient.class));
        Patient pat = servicee.save(convertToEntity(dto));
        URI localtion = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(pat.getIdPatient()).toUri();
        //return ResponseEntity.ok(pat);
        //return new ResponseEntity<>(pat, HttpStatus.CREATED);
        return ResponseEntity.created(localtion).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientDTO> update(@Valid @RequestBody PatientDTO dto, @PathVariable("id") Integer id)
    {
        //Patient pat = servicee.update(patient, id);
        //Patient pat = servicee.update(modelMapper.map(dto, Patient.class), id);
        //return ResponseEntity.ok(pat);
        //Patient pat = servicee.update(modelMapper.map(dto, Patient.class), id);
        //return ResponseEntity.ok(modelMapper.map(pat, PatientDTO.class));
        Patient pat = servicee.update(convertToEntity(dto), id);
        PatientDTO newPat = convertToDtoWithLinks(pat);
        return ResponseEntity.ok(newPat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id)
    {
        servicee.delete(id);
        return ResponseEntity.noContent().build();
    }
    /*
    public PatientController(IPatientService service) {
        this.service = service;
    }

     */
/*
    @GetMapping
    public Patient savePatient(){
        // Pedirle al servicio que me envie informacion
        //service = new PatientService();
        return savePatient();
        //return new Patient(1,"Carlos","Valdivia");
    }

 */

    //Métodos Nivel 2
    /*
    //Convertir de un modelo a un dto
    private PatientDTO convertToDto(Patient p) {
        return modelMapper.map(p, PatientDTO.class);
    }
    //Convertir de un dto a un modelo
    private Patient convertToEntity(PatientDTO dto) {
        return modelMapper.map(dto, Patient.class);
    }

     */

    //Metodo Nivel 3
    private PatientDTO convertToDtoWithLinks(Patient patient) {
        PatientDTO dto = modelMapper.map(patient, PatientDTO.class);

        // Enlace "self" para el paciente
        Link selfLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(PatientController.class)
                .findById(patient.getIdPatient())).withRel("Buscar por Id");

        // Enlace para actualizar el paciente
        Link updateLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(PatientController.class)
                .update(null, patient.getIdPatient())).withRel("Actualizar");

        // Enlace para eliminar el paciente
        Link deleteLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(PatientController.class)
                .delete(patient.getIdPatient())).withRel("Borrar");

        // Enlace para listar todos los pacientes
        Link allPatientsLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(PatientController.class)
                .findAll()).withRel("Todos los pacientes");

        // Agregar los enlaces al DTO
        dto.add(selfLink, updateLink, deleteLink, allPatientsLink);

        return dto;
    }

    //Convertir de un dto a un modelo
    private Patient convertToEntity(PatientDTO dto) {
        return modelMapper.map(dto, Patient.class);
    }
}
