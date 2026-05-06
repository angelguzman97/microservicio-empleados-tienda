package com.mx.MicroservicioEmpleados.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.MicroservicioEmpleados.dao.EmpleadosDao;
import com.mx.MicroservicioEmpleados.dominio.Empleados;
@Service
public class EmpleadosServImp implements EmpleadosServ{

	@Autowired
	EmpleadosDao empleadosDao;
	
	@Transactional
	@Override
	public Empleados guardar(Empleados empleado) {
		// TODO Auto-generated method stub
		return empleadosDao.save(empleado);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Empleados> listar() {
		// TODO Auto-generated method stub
		return empleadosDao.findAll();
	}

	@Transactional(readOnly = true)
	@Override
	public Empleados buscar(int idEmpleado) {
		// TODO Auto-generated method stub
		return empleadosDao.findById(idEmpleado).orElse(null);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Empleados> listEmpPorTienda(int tiendaId) {
		// TODO Auto-generated method stub
		return empleadosDao.findByTiendaId(tiendaId);
	}

}
