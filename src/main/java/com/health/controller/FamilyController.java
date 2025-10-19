package com.health.controller;

import com.health.dto.CategoryDTO;
import com.health.dto.FamilyDTO;
import com.health.model.category;
import com.health.model.family;
import com.health.service.ICategoryService;
import com.health.service.IFamilyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/family")
//@AllArgsConstructor  /* Reemplazar contructor*/
@RequiredArgsConstructor  /*Constructor de la primera variable si esq esta con final*/
@CrossOrigin(origins = "*")
public class FamilyController {
    private final IFamilyService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<FamilyDTO>> findAll(){

        //Mapeo automático
        List<FamilyDTO> list = service.findAll().stream().map(this::convertToDto).toList(); //e-> convertToDto(e)
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FamilyDTO> findById(@PathVariable("id") Integer id){
        // Hospital h = service.findById(id);
//      Hospitaldto h = mapper.map(service.findById(id), Hospitaldto.class);

        FamilyDTO h = convertToDto(service.findById(id));
        return ResponseEntity.ok(h);
    }

    @PostMapping
    public ResponseEntity<family> save(@Valid @RequestBody FamilyDTO dto) throws Exception {
        family hospital = service.save(mapper.map(dto, family.class));
        return ResponseEntity.ok(hospital);
    }

    @PutMapping("/{id}")
    public ResponseEntity<family> update(@Valid @RequestBody FamilyDTO dto, @PathVariable("id") Integer id) {
        //Patient pat = servicee.update(patient, id);
        //Patient pat = servicee.update(modelMapper.map(dto, Patient.class), id);
        //return ResponseEntity.ok(pat);
        family pat = service.update(mapper.map(dto, family.class), id);
        return ResponseEntity.ok(pat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

//Métodos Nivel 2

    //Convertir de un modelo a un dto
    private FamilyDTO convertToDto(family h) {
        return mapper.map(h, FamilyDTO.class);
    }
    //Convertir de un dto a un modelo
    private family convertToEntity(FamilyDTO dto) {
        return mapper.map(dto, family.class);
    }
}
