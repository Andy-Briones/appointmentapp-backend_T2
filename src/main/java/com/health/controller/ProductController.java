package com.health.controller;

import com.health.dto.ProductDTO;
import com.health.model.category;
import com.health.model.family;
import com.health.model.laboratory;
import com.health.model.product;
import com.health.repository.ICategoryRepository;
import com.health.repository.IFamilyRepository;
import com.health.repository.ILaboratoryRepository;
import com.health.service.ICategoryService;
import com.health.service.ILaboratoryService;
import com.health.service.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
//@AllArgsConstructor  /* Reemplazar contructor*/
@RequiredArgsConstructor  /*Constructor de la primera variable si esq esta con final*/
@CrossOrigin(origins = "*")
public class ProductController {
    private final IProductService service;
    private final ModelMapper mapper;
    private final ICategoryRepository repoc;
    private final IFamilyRepository repof;
    private final ILaboratoryRepository repol;

    @GetMapping("/category")
    public ResponseEntity<List<category>> getCategories() {
        List<category> list = repoc.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/family")
    public ResponseEntity<List<family>> getFamilies() {
        List<family> list = repof.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/laboratory")
    public ResponseEntity<List<laboratory>> getLaboratories() {
        List<laboratory> list = repol.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> findAll(){
        List<ProductDTO> list = service.findAll().stream()
                .map(this::convertToDto)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> findById(@PathVariable("id") Integer id){
        product producto = service.findById(id);
        if(producto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(convertToDto(producto));
    }

    @PostMapping
    public ResponseEntity<product> save(@Valid @RequestBody ProductDTO dto) throws Exception {
        // DTO a entidad
        product producto = mapper.map(dto, product.class);

        // Asignar category
        category categoria = repoc.findById(dto.getCategory())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrado con id " + dto.getCategory()));
        producto.setCategory(categoria);

        //Asignar family
        family familia = repof.findById(dto.getFamily())
                .orElseThrow(() -> new RuntimeException("Familia no encontrada" + dto.getFamily()));
        producto.setFamily(familia);

        //Asignar laboratory
        laboratory laboratorio = repol.findById(dto.getLaboratory())
                .orElseThrow(() -> new  RuntimeException("Laboratorio no encontrada" + dto.getLaboratory()));
        producto.setLaboratory(laboratorio);

        // Guardar
        product saved = service.save(producto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<product> update(@Valid @RequestBody ProductDTO dto, @PathVariable("id") Integer id) {
        // Buscar producto existente
        product existe = service.findById(id);
        if(existe == null) {
            return ResponseEntity.notFound().build();
        }

        // Actualizar datos
        mapper.map(dto, existe);

        // Resolver Categoria
        if(dto.getCategory() != 0){
            category categoria = repoc.findById(dto.getCategory())
                    .orElseThrow(() -> new RuntimeException("Docente no encontrado con id " + dto.getCategory()));
            existe.setCategory(categoria);
        }

        // Resolver Family
        if(dto.getFamily() != 0){
            family familia = repof.findById(dto.getFamily())
                    .orElseThrow(()-> new RuntimeException("Familia no encontrada con id" + dto.getFamily()));
            existe.setFamily(familia);
        }

        //Resolver Laboratory
        if (dto.getLaboratory() != 0){
            laboratory laboratorio = repol.findById(dto.getLaboratory())
                    .orElseThrow(()->new RuntimeException("Laboratorio no encontrada" + dto.getLaboratory()));
            existe.setLaboratory(laboratorio);
        }

        // Guardar cambios
        product updated = service.update(existe, id);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Métodos nivel 2
    private ProductDTO convertToDto(product producto){
        return mapper.map(producto, ProductDTO.class);
    }

    private product convertToEntity(ProductDTO dto){
        return mapper.map(dto, product.class);
    }

    //Funciona (copia de seguridad)
}
