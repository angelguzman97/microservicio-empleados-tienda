package com.mx.MicroservicioEmpleados.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.MicroservicioEmpleados.dominio.Empleados;

public interface EmpleadosDao extends JpaRepository<Empleados, Integer>{
	public List<Empleados> findByTiendaId(int tiendaId);

}
