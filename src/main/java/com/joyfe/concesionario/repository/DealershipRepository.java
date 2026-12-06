package com.joyfe.concesionario.repository;

import com.joyfe.concesionario.model.Dealership;

// El repositorio es quien sabe cómo se guardan los concesionarios, así que también sabe generar
// identificadores que no se repitan (con una BD será una secuencia, 09.06).
public interface DealershipRepository extends Repository<Dealership, Long> {

    Long nextId();
}
