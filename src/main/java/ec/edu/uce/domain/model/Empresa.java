package ec.edu.uce.domain.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "empresa")
public class Empresa {

    @Id
    @SequenceGenerator(name = "seq_empresa_generador", sequenceName = "seq_empresa", allocationSize = 1)
    
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_empresa_generator")
    @Column(name = "empr_id")
    private Integer id;

    @Column(name = "empr_razon_social")
    private String razonSocial;

    @Column(name = "empr_sectorComercial")
    private String sectorComercial;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "empr_registro_fiscal")
    private RegistroFiscal registroFiscal;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public RegistroFiscal getRegistroFiscal() {
        return registroFiscal;
    }

    public void setRegistroFiscal(RegistroFiscal registroFiscal) {
        this.registroFiscal = registroFiscal;
    }

    public String getSectorComercial() {
        return sectorComercial;
    }

    public void setSectorComercial(String sectorComercial) {
        this.sectorComercial = sectorComercial;
    }

    @Override
    public String toString() {
        return "Empresa [id=" + id + ", razonSocial=" + razonSocial + ", sectorComercial=" + sectorComercial
                + ", registroFiscal=" + registroFiscal + "]";
    }

}
