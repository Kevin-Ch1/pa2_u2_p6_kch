package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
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

    // 1. Query
    // 1.1 TypedQuery
    @Override
    public List<Estudiante> seleccionarTodos() {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Estudiante> buscarPorNomber(String nombre) {
        // :nombre1 es darle un nombre a una variable, no lo que viene como atributo del
        // metodo
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1",
                Estudiante.class);
        // Para :nombre1 con que se debe remplzar
        miQuery.setParameter("nombre1", nombre);
        return miQuery.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula",
                Estudiante.class);
        miQuery.setParameter("cedula", cedula);
        // Retorna un solo resultado, da error si hay más de un resultado
        // return miQuery.getSingleResult();
        // Retorna el primero resultado
        // return miQuery.getResultList().get(0);
        return miQuery.getResultList().getLast();
    }

    // 1.2 Named Query
    // Query
    @Override
    public List<Estudiante> seleccionarPorGenero(String genero) {
        Query myQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero");
        myQuery.setParameter("genero", genero);
        return (List<Estudiante>) myQuery.getResultList();
    }

    // TypedQuery
    @Override
    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
        myQuery.setParameter("genero", genero);
        return (List<Estudiante>) myQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorRangoFecha(LocalDate fechaInicio, LocalDate fechaFin) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        myQuery.setParameter("inicio", fechaInicio);
        myQuery.setParameter("fin", fechaFin);
        return myQuery.getResultList();
    }

    @Override
    public Long seleccionarContar() {
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Estudiante.contar", Long.class);
        return myQuery.getSingleResult();
    }

    // NativeQuery

    @Override
    @SuppressWarnings("unchecked") // Quita la advertencia, solo visual
    public List<Estudiante> seleccionarTodosNative() {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM estudiante", Estudiante.class);
        return myQuery.getResultList();
    }

}
