package com.health.controller;

import com.health.model.Exam;
import com.health.model.Patient;
import com.health.service.IExamService;
import com.health.service.IPatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/exams")
//@AllArgsConstructor  /* Reemplazar contructor*/
@RequiredArgsConstructor  /*Constructor de la primera variable si esq esta con final*/
@CrossOrigin(origins = "*")
public class ExamController {
    private final IExamService service;

    @GetMapping
    public List<Exam> findAll() throws Exception {
        return service.findAll();
    }

    //Listar unico elemento
    @GetMapping("/{id}")
    public Exam findById(@PathVariable("id") Integer id) throws Exception{
        return service.findById(id);
    }

    @PostMapping
    public Exam save(@RequestBody Exam examen) throws Exception
    {
        return service.save(examen);
    }

    @PutMapping("/{id}")
    public Exam update(@RequestBody Exam examen, @PathVariable("id") Integer id) throws Exception
    {
        examen.setIdExam(id);
        return service.save(examen);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception
    {
        service.delete(id);
    }
}
