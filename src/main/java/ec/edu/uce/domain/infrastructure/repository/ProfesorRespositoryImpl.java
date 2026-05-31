package ec.edu.uce.domain.infrastructure.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRespositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id));
    }

    // 1. Query
    // 1.1 TypedQuery
    @Override
    public List<Profesor> seleccionarTodos() {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p", Profesor.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> buscarPorMateria(String materia) {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.materia LIKE :materia",
                Profesor.class);
        miQuery.setParameter("materia", materia);
        return miQuery.getResultList();
    }

    @Override
    public Profesor seleccionarPorCedula(String cedula) {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.cedula LIKE :cedula",
        Profesor.class);
        miQuery.setParameter("cedula", cedula);
        return miQuery.getResultList().getLast();
    }

    @Override
    public List<Profesor> buscarPorGenero(String genero) {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.genero LIKE :genero", 
        Profesor.class);
        miQuery.setParameter("genero", genero);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> buscarPorMateriaNamed(String materia) {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarPorMateria", Profesor.class);
        myQuery.setParameter("materia", materia);
        return myQuery.getResultList();
    }

    @Override
    public List<Profesor> buscarPorRangoSalario(double cantMin, double cantMax) {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarPorRangoSalario", Profesor.class);
        myQuery.setParameter("cantMin", cantMin);
        myQuery.setParameter("cantMax", cantMax);
        return myQuery.getResultList();
    }

    @Override
    public List<Profesor> buscarPorFechaNacimiento(LocalDate inicio, LocalDate fin) {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarPorRangoNacimiento", Profesor.class);
        myQuery.setParameter("inicio", inicio);
        myQuery.setParameter("fin", fin);
        return myQuery.getResultList();
    }

    

}
