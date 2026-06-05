package ec.edu.uce.domain.repository;

import java.time.LocalDate;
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

    public List<Estudiante> seleccionarPorGenero(String genero);

    public List<Estudiante> seleccionarPorGeneroTyped(String genero);

    public List<Estudiante> seleccionarPorRangoFecha(LocalDate fechaInicio, LocalDate fechaFin);

    public Long seleccionarContar();

    public List<Estudiante> seleccionarTodosNative();

    // Criteria Api Query
    public List<Estudiante> seleccionarTodosCriteria();

    public List<Estudiante> seleccionarPorNomberCriteria(String nombre);

    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido);
}
