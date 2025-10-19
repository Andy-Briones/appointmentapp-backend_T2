package com.health.controller;

import com.health.dto.CategoryDTO;
import com.health.model.category;
import com.health.service.ICategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
//@AllArgsConstructor  /* Reemplazar contructor*/
@RequiredArgsConstructor  /*Constructor de la primera variable si esq esta con final*/
@CrossOrigin(origins = "*")
public class CategoryController {
    private final ICategoryService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<CategoryDTO>> findAll(){

        //Mapeo automático
        List<CategoryDTO> list = service.findAll().stream().map(this::convertToDto).toList(); //e-> convertToDto(e)
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> findById(@PathVariable("id") Integer id){
        // Hospital h = service.findById(id);
//      Hospitaldto h = mapper.map(service.findById(id), Hospitaldto.class);

        CategoryDTO h = convertToDto(service.findById(id));
        return ResponseEntity.ok(h);
    }

    @PostMapping
    public ResponseEntity<category> save(@Valid @RequestBody CategoryDTO dto) throws Exception {
        category hospital = service.save(mapper.map(dto, category.class));
        return ResponseEntity.ok(hospital);
    }

    @PutMapping("/{id}")
    public ResponseEntity<category> update(@Valid @RequestBody CategoryDTO dto, @PathVariable("id") Integer id) {
        //Patient pat = servicee.update(patient, id);
        //Patient pat = servicee.update(modelMapper.map(dto, Patient.class), id);
        //return ResponseEntity.ok(pat);
        category pat = service.update(mapper.map(dto, category.class), id);
        return ResponseEntity.ok(pat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

//Métodos Nivel 2

    //Convertir de un modelo a un dto
    private CategoryDTO convertToDto(category h) {
        return mapper.map(h, CategoryDTO.class);
    }
    //Convertir de un dto a un modelo
    private category convertToEntity(CategoryDTO dto) {
        return mapper.map(dto, category.class);
    }
}
