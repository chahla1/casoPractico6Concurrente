package com.magia.sistemamisterios.batch;

import com.magia.sistemamisterios.model.datoMagico;
import org.springframework.batch.item.ItemWriter;

import java.util.List;

public class DatoMagicoWriter implements ItemWriter<datoMagico> {

    @Override
    public void write(List<? extends datoMagico> items) {
        items.forEach(d ->
                System.out.println("Procesado: " + d.getNombre() + " - Poder: " + d.getPoder())
        );
    }
}
