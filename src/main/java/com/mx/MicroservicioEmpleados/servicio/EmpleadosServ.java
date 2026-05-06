package com.mx.MicroservicioEmpleados.servicio;

import java.util.List;

import com.mx.MicroservicioEmpleados.dominio.Empleados;

public interface EmpleadosServ {
public Empleados guardar(Empleados empleado);
public List<Empleados> listar();
public Empleados buscar(int idEmpleado);
public List<Empleados> listEmpPorTienda(int tiendaId);


}
