package ec.edu.uce.domain.infrastructure.repository;

import ec.edu.uce.domain.model.Estudiante;

// Contrato para acceder a la base de datos
// Se crea para cada entidad con el nombre correspondiente
public interface EstudianteRepository {
    
    public void crear(Estudiante estudiante);
    public Estudiante seleccionarPorId(Integer id);
    public void actualizar(Estudiante estudiante);
    public void eliminar(Integer id);

}
