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
@Table(name = "tu_proyecto_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuProyectoEspecialidad.findAll", query = "SELECT c FROM CuProyectoEspecialidad c"),
    @NamedQuery(name = "CuProyectoEspecialidad.findByIdPE", query = "SELECT c FROM CuProyectoEspecialidad c WHERE c.idPE = :idPE")})
public class CuProyectoEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_PE")
    private Integer idPE;
    @JoinColumn(name = "Id_ProyectoPrE", referencedColumnName = "Id_Proyecto")
    @ManyToOne(optional = false)
    private CProyecto idProyectoPrE;
    @JoinColumn(name = "Id_EspecialidadPrE", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadPrE;

    public CuProyectoEspecialidad() {
    }

    public CuProyectoEspecialidad(Integer idPE) {
        this.idPE = idPE;
    }

    public CuProyectoEspecialidad(Integer idPE, CProyecto idProyectoPrE, CEspecialidad idEspecialidadPrE) {
        this.idPE = idPE;
        this.idProyectoPrE = idProyectoPrE;
        this.idEspecialidadPrE = idEspecialidadPrE;
    }

    public Integer getIdPE() {
        return idPE;
    }

    public void setIdPE(Integer idPE) {
        this.idPE = idPE;
    }

    public CProyecto getIdProyectoPrE() {
        return idProyectoPrE;
    }

    public void setIdProyectoPrE(CProyecto idProyectoPrE) {
        this.idProyectoPrE = idProyectoPrE;
    }

    public CEspecialidad getIdEspecialidadPrE() {
        return idEspecialidadPrE;
    }

    public void setIdEspecialidadPrE(CEspecialidad idEspecialidadPrE) {
        this.idEspecialidadPrE = idEspecialidadPrE;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPE != null ? idPE.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuProyectoEspecialidad)) {
            return false;
        }
        CuProyectoEspecialidad other = (CuProyectoEspecialidad) object;
        if ((this.idPE == null && other.idPE != null) || (this.idPE != null && !this.idPE.equals(other.idPE))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuProyectoEspecialidad[ idPE=" + idPE + " ]";
    }
    
}
