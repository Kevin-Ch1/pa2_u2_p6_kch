package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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

    // NamedQuery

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

    // NativeQuery

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarTodosNative() {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor", Profesor.class);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarMayorSueldo(int cantidadMostrar) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor ORDER BY prof_sueldo DESC LIMIT :cantMostrar",
                Profesor.class);
        myQuery.setParameter("cantMostrar", cantidadMostrar);
        return myQuery.getResultList();
    }

    @Override
    public Double promedioSueldo() {
        Query myQuery = this.em.createNativeQuery("SELECT AVG(prof_sueldo) FROM profesor", Double.class);
        return (Double) myQuery.getSingleResult();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorApellido(String apellido) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_apellido LIKE :apellido",
                Profesor.class);
        myQuery.setParameter("apellido", apellido);
        return myQuery.getResultList();
    }

    // Criteria Api Query

    @Override
    public List<Profesor> seleccionarTodosCriteria() {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);
        myQuery.select(root);

        TypedQuery<Profesor> query = this.em.createQuery(myQuery);

        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorGeneroCriteria(String genero) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);

        Predicate p1 = cb.equal(root.get("genero"), genero);
        myQuery.select(root).where(p1);

        TypedQuery<Profesor> query = this.em.createQuery(myQuery);

        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarDinamicoCriteria(String nombre, String apellido) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);

        List<Predicate> predic = new ArrayList<>();

        if (nombre != null) {
            Predicate p1 = cb.equal(root.get("nombre"), nombre);
            predic.add(p1);
        }

        if (apellido != null) {
            Predicate p2 = cb.equal(root.get("apellido"), apellido);
            predic.add(p2);
        }

        myQuery.select(root).where(predic);

        TypedQuery<Profesor> query = this.em.createQuery(myQuery);

        return query.getResultList();
    }

}
