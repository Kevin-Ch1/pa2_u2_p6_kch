package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity // La representación de la tabla en java
@Table(name = "estudiante") // Se mapea la clase con la base de datos
public class Estudiante {
    // Cada atributo de la clase representa una columna
    // @Column Mapea con la columna de la base de datos

    @Id // Cuando tiene clave primaria
    // name: Le da el nombre al generador
    // sequenceName: nombre que esta en la base
    // allocationSize: como va a incrementar
    @SequenceGenerator(name = "seq_estudiante_generador", sequenceName = "seq_estudiante", allocationSize = 1)

    // generator: Le dice que utilize el generador
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_estudiante_generador")
    @Column(name = "estu_id") // Nomenclatura de las columnas (recomendable)
    private Integer id; // Clave primaria

    @Column(name = "estu_cedula")
    private String cedula;

    @Column(name = "estu_nombre")
    private String nombre;

    @Column(name = "estu_apellido")
    private String apellido;

    @Column(name = "estu_genero")
    private String genero;

    @Column(name = "estu_fecha_nacimiento")
    private LocalDate fechaNacimiento; // Solo se quiere la fecha

    // SET y GET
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    @Override
    public String toString() {
        return "Estudiante [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido
                + ", genero=" + genero + ", fechaNacimiento=" + fechaNacimiento + "]";
    }

}
