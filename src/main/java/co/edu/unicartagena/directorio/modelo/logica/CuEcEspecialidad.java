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
@Table(name = "tu_ec_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuEcEspecialidad.findAll", query = "SELECT c FROM CuEcEspecialidad c"),
    @NamedQuery(name = "CuEcEspecialidad.findByIdECES", query = "SELECT c FROM CuEcEspecialidad c WHERE c.idECES = :idECES")})
public class CuEcEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_ECES")
    private Integer idECES;
    @JoinColumn(name = "Id_EventoECES", referencedColumnName = "Id_EC")
    @ManyToOne(optional = false)
    private CEventoCientifico idEventoECES;
    @JoinColumn(name = "Id_EspecialidadECES", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadECES;

    public CuEcEspecialidad() {
    }

    public CuEcEspecialidad(Integer idECES, CEventoCientifico idEventoECES, CEspecialidad idEspecialidadECES) {
        this.idECES = idECES;
        this.idEventoECES = idEventoECES;
        this.idEspecialidadECES = idEspecialidadECES;
    }

    public CuEcEspecialidad(Integer idECES) {
        this.idECES = idECES;
    }

    public Integer getIdECES() {
        return idECES;
    }

    public void setIdECES(Integer idECES) {
        this.idECES = idECES;
    }

    public CEventoCientifico getIdEventoECES() {
        return idEventoECES;
    }

    public void setIdEventoECES(CEventoCientifico idEventoECES) {
        this.idEventoECES = idEventoECES;
    }

    public CEspecialidad getIdEspecialidadECES() {
        return idEspecialidadECES;
    }

    public void setIdEspecialidadECES(CEspecialidad idEspecialidadECES) {
        this.idEspecialidadECES = idEspecialidadECES;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idECES != null ? idECES.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuEcEspecialidad)) {
            return false;
        }
        CuEcEspecialidad other = (CuEcEspecialidad) object;
        if ((this.idECES == null && other.idECES != null) || (this.idECES != null && !this.idECES.equals(other.idECES))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuEcEspecialidad[ idECES=" + idECES + " ]";
    }
    
}
