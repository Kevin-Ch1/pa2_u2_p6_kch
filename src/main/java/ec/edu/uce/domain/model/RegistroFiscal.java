package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "registro_fiscal")
public class RegistroFiscal {

    @Id
    @SequenceGenerator(name = "seq_registro_fiscal_generator", sequenceName = "seq_registro_fiscal", allocationSize = 1)

    @GeneratedValue(strategy = GenerationType.SEQUENCE ,generator = "seq_registro_fiscal_generator")
    @Column(name = "regi_id")
    private Integer id;

    @Column(name = "regi_identificador_fiscal")
    private String IdentificadorFiscal;

    @Column(name = "regi_direccion_fiscal")
    private String direccionFiscal;

    @Column(name = "regi_fecha_inscripcion")
    private LocalDate fechaInscripcion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIdentificadorFiscal() {
        return IdentificadorFiscal;
    }

    public void setIdentificadorFiscal(String identificadorFiscal) {
        IdentificadorFiscal = identificadorFiscal;
    }

    public String getDireccionFiscal() {
        return direccionFiscal;
    }

    public void setDireccionFiscal(String direccionFiscal) {
        this.direccionFiscal = direccionFiscal;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    @Override
    public String toString() {
        return "RegistroFiscal [id=" + id + ", IdentificadorFiscal=" + IdentificadorFiscal + ", direccionFiscal="
                + direccionFiscal + ", fechaInscripcion=" + fechaInscripcion + "]";
    }

}
