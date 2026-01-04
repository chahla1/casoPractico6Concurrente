package com.magia.sistemamisterios.batch;
import com.magia.sistemamisterios.model.datoMagico;
import org.springframework.batch.item.ItemReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class datoMagicoReader implements ItemReader<datoMagico> {

    private Iterator<datoMagico> datos;

    public datoMagicoReader() {
        List<datoMagico> lista = Arrays.asList(
                new datoMagico("Hechizo Luz", 10),
                new datoMagico("Pocion Fuerza", 20),
                new datoMagico("Artefacto Oscuro", 30)
        );
        datos = lista.iterator();
    }

    @Override
    public datoMagico read() {
        return datos.hasNext() ? datos.next() : null;
    }
}
