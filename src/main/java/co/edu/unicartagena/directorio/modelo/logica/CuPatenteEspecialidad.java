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
@Table(name = "tu_patente_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuPatenteEspecialidad.findAll", query = "SELECT c FROM CuPatenteEspecialidad c"),
    @NamedQuery(name = "CuPatenteEspecialidad.findByIdEP", query = "SELECT c FROM CuPatenteEspecialidad c WHERE c.idEP = :idEP")})
public class CuPatenteEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_EP")
    private Integer idEP;
    @JoinColumn(name = "Id_EspecialidadEP", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadEP;
    @JoinColumn(name = "Id_PatenteEP", referencedColumnName = "NumPatente")
    @ManyToOne(optional = false)
    private CPatente idPatenteEP;

    public CuPatenteEspecialidad() {
    }

    public CuPatenteEspecialidad(Integer idEP, CEspecialidad idEspecialidadEP, CPatente idPatenteEP) {
        this.idEP = idEP;
        this.idEspecialidadEP = idEspecialidadEP;
        this.idPatenteEP = idPatenteEP;
    }

    public CuPatenteEspecialidad(Integer idEP) {
        this.idEP = idEP;
    }

    public Integer getIdEP() {
        return idEP;
    }

    public void setIdEP(Integer idEP) {
        this.idEP = idEP;
    }

    public CEspecialidad getIdEspecialidadEP() {
        return idEspecialidadEP;
    }

    public void setIdEspecialidadEP(CEspecialidad idEspecialidadEP) {
        this.idEspecialidadEP = idEspecialidadEP;
    }

    public CPatente getIdPatenteEP() {
        return idPatenteEP;
    }

    public void setIdPatenteEP(CPatente idPatenteEP) {
        this.idPatenteEP = idPatenteEP;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEP != null ? idEP.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuPatenteEspecialidad)) {
            return false;
        }
        CuPatenteEspecialidad other = (CuPatenteEspecialidad) object;
        if ((this.idEP == null && other.idEP != null) || (this.idEP != null && !this.idEP.equals(other.idEP))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuPatenteEspecialidad[ idEP=" + idEP + " ]";
    }
    
}
