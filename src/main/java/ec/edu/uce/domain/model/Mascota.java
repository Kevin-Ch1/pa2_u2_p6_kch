package ec.edu.uce.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "mascota")
public class Mascota {

    @Id
    @SequenceGenerator(name = "seq_mascota_generador", sequenceName = "seq_mascota", allocationSize = 1)

    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_mascota_generador")
    @Column(name = "masc_id")
    private Integer id;

    @Column(name = "masc_nombre")
    private String nombre;

    @Column(name = "masc_especie")
    private String especie;

    @OneToMany(mappedBy = "mascota", cascade = CascadeType.ALL)
    private List<RegistroMedico> registrosMedicos;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public List<RegistroMedico> getRegistrosMedicos() {
        return registrosMedicos;
    }

    public void setRegistrosMedicos(List<RegistroMedico> registrosMedicos) {
        this.registrosMedicos = registrosMedicos;
    }

}
