package ec.edu.uce.domain.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;

// Contrato para acceder a la base de datos
// Se crea para cada entidad con el nombre correspondiente
public interface EstudianteRepository {

    public void crear(Estudiante estudiante);

    public Estudiante seleccionarPorId(Integer id);

    public void actualizar(Estudiante estudiante);

    public void eliminar(Integer id);

    public List<Estudiante> seleccionarTodos();

    public List<Estudiante> buscarPorNomber(String nombre);

    public Estudiante seleccionarPorCedula(String cedula);
}
