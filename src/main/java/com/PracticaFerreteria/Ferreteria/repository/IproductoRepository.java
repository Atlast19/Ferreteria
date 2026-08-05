package com.PracticaFerreteria.Ferreteria.repository;

import com.PracticaFerreteria.Ferreteria.models.Productos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IproductoRepository extends JpaRepository<Productos, Long> {
}
