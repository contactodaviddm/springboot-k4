package com.k4.proyecto_springboot_k4.repository;

import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    //El crud se encuentra precargado al extender o heredar a jparepository
    //save(), findById(), findAll(), delete();
    /*
    *save(entity) -> insert into venta (...) values (...)
    * findById(Long id) -> select * from venta where id=9;
    * findAll(); -> select * from venta;
    * delete(entity) -> delete from venta;
     */
}
