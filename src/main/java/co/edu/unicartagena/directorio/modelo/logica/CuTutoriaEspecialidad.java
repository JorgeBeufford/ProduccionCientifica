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
@Table(name = "tu_tutoria_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuTutoriaEspecialidad.findAll", query = "SELECT c FROM CuTutoriaEspecialidad c"),
    @NamedQuery(name = "CuTutoriaEspecialidad.findByIdTE", query = "SELECT c FROM CuTutoriaEspecialidad c WHERE c.idTE = :idTE")})
public class CuTutoriaEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_TE")
    private Integer idTE;
    @JoinColumn(name = "Id_EspecialidadTE", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadTE;
    @JoinColumn(name = "Id_TutoriaTE", referencedColumnName = "Id_Tutoria")
    @ManyToOne(optional = false)
    private CTutoria idTutoriaTE;

    public CuTutoriaEspecialidad() {
    }

    public CuTutoriaEspecialidad(Integer idTE) {
        this.idTE = idTE;
    }

    public CuTutoriaEspecialidad(Integer idTE, CEspecialidad idEspecialidadTE, CTutoria idTutoriaTE) {
        this.idTE = idTE;
        this.idEspecialidadTE = idEspecialidadTE;
        this.idTutoriaTE = idTutoriaTE;
    }

    public Integer getIdTE() {
        return idTE;
    }

    public void setIdTE(Integer idTE) {
        this.idTE = idTE;
    }

    public CEspecialidad getIdEspecialidadTE() {
        return idEspecialidadTE;
    }

    public void setIdEspecialidadTE(CEspecialidad idEspecialidadTE) {
        this.idEspecialidadTE = idEspecialidadTE;
    }

    public CTutoria getIdTutoriaTE() {
        return idTutoriaTE;
    }

    public void setIdTutoriaTE(CTutoria idTutoriaTE) {
        this.idTutoriaTE = idTutoriaTE;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTE != null ? idTE.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuTutoriaEspecialidad)) {
            return false;
        }
        CuTutoriaEspecialidad other = (CuTutoriaEspecialidad) object;
        if ((this.idTE == null && other.idTE != null) || (this.idTE != null && !this.idTE.equals(other.idTE))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuTutoriaEspecialidad[ idTE=" + idTE + " ]";
    }
    
}
