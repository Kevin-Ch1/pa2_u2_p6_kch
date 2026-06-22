package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.CancionService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.PlaylistService;
import ec.edu.uce.domain.model.Cancion;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.model.Playlist;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CancionService cancionService;

        @Inject
        private PlaylistService playlistService;

        @Override
        public int run(String... args) {

            // Cancion c1 = new Cancion();

            // c1.setArtista("Skillet");
            // c1.setTitulo("Monster");

            // Cancion c2 = new Cancion();

            // c2.setArtista("Mon Laferte");
            // c2.setTitulo("Tu falta de Querer");

            // Playlist p1 = new Playlist();
            // p1.setNombreLista("No se");
            // p1.setUsuarioCreador("Julia");
            // p1.setCanciones(List.of(c2, c1));
            // this.playlistService.insertar(p1);

            Playlist p2 = this.playlistService.buscaPorId(3);

            for(Cancion c : p2.getCanciones()){
                System.out.println(c.getTitulo());
            }

            return 0;
        }

    }
}
