package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ec.edu.uce.domain.repository.ProfesorRepository;


@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository ProfesorRepository;

    public void guardar(Profesor profesor){
        this.ProfesorRepository.crear(profesor);
    }

    public Profesor buscar(Integer id){
        return this.ProfesorRepository.seleccionarPorId(id);
    }

    public void actualizar(Profesor profesor){
        this.ProfesorRepository.actualizar(profesor);
    }

    public void eliminar(Integer id){
        this.ProfesorRepository.eliminar(id);
    }

    public List<Profesor> buscarTodos(){
        return this.ProfesorRepository.seleccionarTodos();
    }

    public List<Profesor> consultarPorMateria(String materia){
        return this.ProfesorRepository.buscarPorMateria(materia);
    }

    public Profesor consultarPorCedula(String cedula){
        return this.ProfesorRepository.seleccionarPorCedula(cedula);
    }

    public List<Profesor> consultarPorGenero(String genero){
        return this.ProfesorRepository.buscarPorGenero(genero);
    }

    // NamedQuery

    public List<Profesor> consultarPorMateriaNamed(String materia){
        return this.ProfesorRepository.buscarPorMateriaNamed(materia);
    }

    public List<Profesor> consultarPorSalario(double cantMin, double cantMax){
        return this.ProfesorRepository.buscarPorRangoSalario(cantMin, cantMax);
    }

    public List<Profesor> consultarPorFechaNacimiento(LocalDate inicio, LocalDate fin){
        return this.ProfesorRepository.buscarPorFechaNacimiento(inicio, fin);
    }

    // NativeQuery

    public List<Profesor> buscarTodosNative(){
        return this.ProfesorRepository.seleccionarTodosNative();
    }

    public List<Profesor> consultarMayorSueldo(int cantidadMostrar){
        return this.ProfesorRepository.seleccionarMayorSueldo(cantidadMostrar);
    }    

    public Double consultarPromedioSalario(){
        return this.ProfesorRepository.promedioSueldo();
    }

    public List<Profesor> consultarPorApellido(String apellido){
        return this.ProfesorRepository.seleccionarPorApellido(apellido);
    } 

    // Criteria Api Query

    public List<Profesor> buscarTodosCriteria(){
        return this.ProfesorRepository.seleccionarTodosCriteria();
    }

    public List<Profesor> buscarPorGeneroCriteria(String genero){
        return this.ProfesorRepository.seleccionarPorGeneroCriteria(genero);
    }

    public List<Profesor> buscarPorDinamicoCriteria(String nombre, String apellido){
        return this.ProfesorRepository.seleccionarDinamicoCriteria(nombre, apellido);
    }

}
