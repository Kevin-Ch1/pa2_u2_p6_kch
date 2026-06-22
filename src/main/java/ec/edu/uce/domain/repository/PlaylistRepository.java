package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Playlist;

public interface PlaylistRepository {

    public void insertar(Playlist playlist);
    public Playlist seleccionarPorId(Integer id);

}
