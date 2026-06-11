package com.its.libri.service;

import com.its.libri.entity.Libri;

import java.util.List;

public interface LibriService {
    List<Libri> getAll();

    String createAvanzata(Libri libri);

    String eliminaLibro(int id);
}
