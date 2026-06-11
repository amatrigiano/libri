package com.its.libri.service.serviceImpl;

import com.its.libri.entity.Libri;
import com.its.libri.service.LibriService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibriServiceImpl implements LibriService {
    private List<Libri> libro = new ArrayList<>();

    public LibriServiceImpl() {
        Libri libri = new Libri();
        libri.setId(1);
        libri.setAutore("Alessandro");
        libri.setTitolo("ach");
        libri.setCodice(12345);
        libro.add(libri);

        Libri libri2 = new Libri();
        libri2.setId(2);
        libri2.setAutore("Giueppe");
        libri2.setTitolo("Simone");
        libri2.setCodice(54321);
        libro.add(libri2);

    }

    @Override
    public List<Libri> getAll() {
        return libro;
    }


    @Override
    public String createAvanzata(Libri libri) {
        String msg = "";
        boolean libroTrovato = false;

        if (libri != null) {

            for (Libri libroLista : libro) {

                if (libri.getId() == libroLista.getId() || libri.getCodice() == libroLista.getCodice()) {
                    msg = "Impossibile registrare: esiste già un libro con lo stesso ID o lo stesso codice!";
                    libroTrovato = true;
                    break;
                }

            }
            if (!libroTrovato) {
                if (libri.getAutore() != null && libri.getTitolo() != null && libri.getId() > 0 && libri.getCodice() > 0) {

                    libro.add(libri);
                    msg = "Libro registrato con successo!";
                } else {
                    msg = "Impossibile registrare il libro: valorizzare tutti i campi e inserire ID e Codice maggiori di 0!";
                }
            }

        } else {
            msg = "Impossibile registrare un libro non valorizzato";
        }

        return msg;
    }

    @Override
    public String eliminaLibro(int id) {
        String msg = "";

        for (Libri libri : libro) {
            if (libri.getId() == id) {
                libro.remove(libri);

                msg = "Libro eliminato con successo";
                return msg;
            }
        }

        msg = "Nessun libro trovato con questo ID";
        return msg;
    }
}