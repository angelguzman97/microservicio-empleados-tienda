package com.mx.MicroservicioEmpleados.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.MicroservicioEmpleados.dominio.Empleados;
import com.mx.MicroservicioEmpleados.servicio.EmpleadosServImp;

@RestController
@RequestMapping(path = "EmpleadosWs")
@CrossOrigin
public class EmpleadosWs {

	@Autowired
	EmpleadosServImp empleadosServImp;

	// http://localhost:8032/EmpleadosWS
	@PostMapping
	public ResponseEntity<Empleados> guardar(@RequestBody Empleados empleado) {
		return new ResponseEntity<>(empleadosServImp.guardar(empleado), HttpStatus.CREATED);
	}

	// http://localhost:8032/EmpleadosWs
	@GetMapping
	public List<Empleados> listar() {
		return empleadosServImp.listar();
	} 

	// http://localhost:8032/EmpleadosWS/{idEmpleado}
	// http://localhost:8032/EmpleadosWS/3
	@GetMapping(path = "/{idEmpleado}") 
	public Empleados buscar(@PathVariable("idEmpleado") int idEmpleado) {
		return empleadosServImp.buscar(idEmpleado);
	} 

	// http://localhost:8032/EmpleadosWS/tienda/{tiendaId}
	// http://localhost:8032/EmpleadosWS/tienda/2
	@GetMapping(path = "/tienda/{tiendaId}")
	public List<Empleados> listEmpPorTiendaId(@PathVariable("tiendaId") int tiendaId) {
		return empleadosServImp.listEmpPorTienda(tiendaId);
	}
}
