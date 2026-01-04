package com.magia.sistemamisterios.batch;

import com.magia.sistemamisterios.model.datoMagico;
import org.springframework.batch.item.ItemProcessor;

public class DatoMagicoProcessor implements ItemProcessor<datoMagico, datoMagico> {

    @Override
    public datoMagico process(datoMagico item) {
        item.setPoder(item.getPoder() * 2);
        return item;
    }
}
