package com.health.controller;

import com.health.dto.LaboratoryDTO;
import com.health.model.laboratory;
import com.health.service.ILaboratoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/laboratory")
//@AllArgsConstructor  /* Reemplazar contructor*/
@RequiredArgsConstructor  /*Constructor de la primera variable si esq esta con final*/
@CrossOrigin(origins = "*")
public class LaboratoryController {
    private final ILaboratoryService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<LaboratoryDTO>> findAll(){

        //Mapeo automático
        List<LaboratoryDTO> list = service.findAll().stream().map(this::convertToDto).toList(); //e-> convertToDto(e)
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LaboratoryDTO> findById(@PathVariable("id") Integer id){
        // Hospital h = service.findById(id);
//      Hospitaldto h = mapper.map(service.findById(id), Hospitaldto.class);

        LaboratoryDTO h = convertToDto(service.findById(id));
        return ResponseEntity.ok(h);
    }

    @PostMapping
    public ResponseEntity<laboratory> save(@Valid @RequestBody LaboratoryDTO dto) throws Exception {
        laboratory hospital = service.save(mapper.map(dto, laboratory.class));
        return ResponseEntity.ok(hospital);
    }

    @PutMapping("/{id}")
    public ResponseEntity<laboratory> update(@Valid @RequestBody LaboratoryDTO dto, @PathVariable("id") Integer id) {
        //Patient pat = servicee.update(patient, id);
        //Patient pat = servicee.update(modelMapper.map(dto, Patient.class), id);
        //return ResponseEntity.ok(pat);
        laboratory pat = service.update(mapper.map(dto, laboratory.class), id);
        return ResponseEntity.ok(pat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

//Métodos Nivel 2

    //Convertir de un modelo a un dto
    private LaboratoryDTO convertToDto(laboratory h) {
        return mapper.map(h, LaboratoryDTO.class);
    }
    //Convertir de un dto a un modelo
    private laboratory convertToEntity(LaboratoryDTO dto) {
        return mapper.map(dto, laboratory.class);
    }
}
