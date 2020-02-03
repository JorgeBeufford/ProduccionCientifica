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
@Table(name = "tu_ia_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuIaEspecialidad.findAll", query = "SELECT c FROM CuIaEspecialidad c"),
    @NamedQuery(name = "CuIaEspecialidad.findByIdIAE", query = "SELECT c FROM CuIaEspecialidad c WHERE c.idIAE = :idIAE")})
public class CuIaEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_IAE")
    private Integer idIAE;
    @JoinColumn(name = "Id_EspecialidadIAE", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadIAE;
    @JoinColumn(name = "Id_InvestigacionIAE", referencedColumnName = "Id_IA")
    @ManyToOne(optional = false)
    private CInvestigacionAnimal idInvestigacionIAE;

    public CuIaEspecialidad() {
    }

    public CuIaEspecialidad(Integer idIAE, CEspecialidad idEspecialidadIAE, CInvestigacionAnimal idInvestigacionIAE) {
        this.idIAE = idIAE;
        this.idEspecialidadIAE = idEspecialidadIAE;
        this.idInvestigacionIAE = idInvestigacionIAE;
    }

    public CuIaEspecialidad(Integer idIAE) {
        this.idIAE = idIAE;
    }

    public Integer getIdIAE() {
        return idIAE;
    }

    public void setIdIAE(Integer idIAE) {
        this.idIAE = idIAE;
    }

    public CEspecialidad getIdEspecialidadIAE() {
        return idEspecialidadIAE;
    }

    public void setIdEspecialidadIAE(CEspecialidad idEspecialidadIAE) {
        this.idEspecialidadIAE = idEspecialidadIAE;
    }

    public CInvestigacionAnimal getIdInvestigacionIAE() {
        return idInvestigacionIAE;
    }

    public void setIdInvestigacionIAE(CInvestigacionAnimal idInvestigacionIAE) {
        this.idInvestigacionIAE = idInvestigacionIAE;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idIAE != null ? idIAE.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuIaEspecialidad)) {
            return false;
        }
        CuIaEspecialidad other = (CuIaEspecialidad) object;
        if ((this.idIAE == null && other.idIAE != null) || (this.idIAE != null && !this.idIAE.equals(other.idIAE))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuIaEspecialidad[ idIAE=" + idIAE + " ]";
    }
    
}
