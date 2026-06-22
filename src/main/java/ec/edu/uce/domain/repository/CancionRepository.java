package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Cancion;

public interface CancionRepository {

    public void insertar(Cancion cancion);
    public Cancion seleccionarPorId(Integer id);

}
