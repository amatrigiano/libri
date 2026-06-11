package com.its.libri.controller;

import com.its.libri.entity.Libri;
import com.its.libri.service.LibriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.GetExchange;

import java.util.List;

@RestController
@RequestMapping("api/libri")
public class LibriController {
    @Autowired
    private LibriService libriService;

    @GetMapping("/elenco")
    public List<Libri> getAll(){
        return libriService.getAll();
    }

    @PostMapping("/salva-libri-avanzato")
    public String createAvanzata(@RequestBody Libri libri){
        return libriService.createAvanzata(libri);
    }


    @GetMapping("/rimuovi-libri/{id}")
    public String eliminaLibro (@PathVariable ("id") int id){
        return libriService.eliminaLibro(id);
    }

}

