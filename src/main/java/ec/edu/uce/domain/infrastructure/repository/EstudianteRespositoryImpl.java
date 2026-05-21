package ec.edu.uce.domain.infrastructure.repository;

import ec.edu.uce.domain.model.Estudiante;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional // Se debe abrir una transaccion a la base
public class EstudianteRespositoryImpl implements EstudianteRepository {

    @Inject
    private EntityManager em;
    

    @Override
    public void crear(Estudiante estudiante) {
        // persist es guardar en la base de daatos
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
        // Se utiliza find para la busqueda
        return this.em.find(Estudiante.class, id);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        // merge: Actualiza los datos ya exitentes
        // La entidad que ingresa si o si debe tener el dato de clave primaria
        this.em.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id));
    }

    

}
