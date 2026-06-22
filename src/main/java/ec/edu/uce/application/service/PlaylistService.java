package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Playlist;
import ec.edu.uce.domain.repository.PlaylistRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PlaylistService {

    @Inject
    private PlaylistRepository playlistRepository;

    public void insertar(Playlist playlist) {
        this.playlistRepository.insertar(playlist);
    }

    public Playlist buscaPorId(Integer id){
        return this.playlistRepository.seleccionarPorId(id);
    }

}
