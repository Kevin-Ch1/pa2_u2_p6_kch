package ec.edu.uce.domain.infrastructure.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor profesor);

    public Profesor seleccionarPorId(Integer id);

    public void actualizar(Profesor profesor);

    public void eliminar(Integer id);

    public List<Profesor> seleccionarTodos();

    public List<Profesor> buscarPorMateria(String nombre);
    
    public List<Profesor> buscarPorGenero(String genero);

    public Profesor seleccionarPorCedula(String cedula);

    // Named Query

    public List<Profesor> buscarPorMateriaNamed(String materia);

    public List<Profesor> buscarPorRangoSalario(double cantMin, double cantMax);

    public List<Profesor> buscarPorFechaNacimiento(LocalDate inicio, LocalDate fin);



}
