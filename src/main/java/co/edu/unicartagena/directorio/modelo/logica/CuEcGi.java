/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "tu_ec_gi")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuEcGi.findAll", query = "SELECT c FROM CuEcGi c"),
    @NamedQuery(name = "CuEcGi.findByIdEG", query = "SELECT c FROM CuEcGi c WHERE c.idEG = :idEG")})
public class CuEcGi implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_EG")
    private Integer idEG;
    @JoinColumn(name = "Id_GrupoEG", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion idGrupoEG;
    @JoinColumn(name = "Id_ECEG", referencedColumnName = "Id_EC")
    @ManyToOne(optional = false)
    private CEventoCientifico idECEG;

    public CuEcGi() {
    }

    public CuEcGi(Integer idEG, CGrupoDeInvestigacion idGrupoEG, CEventoCientifico idECEG) {
        this.idEG = idEG;
        this.idGrupoEG = idGrupoEG;
        this.idECEG = idECEG;
    }

    public CuEcGi(Integer idEG) {
        this.idEG = idEG;
    }

    public Integer getIdEG() {
        return idEG;
    }

    public void setIdEG(Integer idEG) {
        this.idEG = idEG;
    }

    public CGrupoDeInvestigacion getIdGrupoEG() {
        return idGrupoEG;
    }

    public void setIdGrupoEG(CGrupoDeInvestigacion idGrupoEG) {
        this.idGrupoEG = idGrupoEG;
    }

    public CEventoCientifico getIdECEG() {
        return idECEG;
    }

    public void setIdECEG(CEventoCientifico idECEG) {
        this.idECEG = idECEG;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEG != null ? idEG.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuEcGi)) {
            return false;
        }
        CuEcGi other = (CuEcGi) object;
        if ((this.idEG == null && other.idEG != null) || (this.idEG != null && !this.idEG.equals(other.idEG))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuEcGi[ idEG=" + idEG + " ]";
    }
    
}
