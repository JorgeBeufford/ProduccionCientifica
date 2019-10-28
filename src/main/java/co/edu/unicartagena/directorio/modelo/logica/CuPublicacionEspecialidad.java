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
@Table(name = "tu_publicacion_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuPublicacionEspecialidad.findAll", query = "SELECT c FROM CuPublicacionEspecialidad c"),
    @NamedQuery(name = "CuPublicacionEspecialidad.findByIdPE", query = "SELECT c FROM CuPublicacionEspecialidad c WHERE c.idPE = :idPE")})
public class CuPublicacionEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_PE")
    private Integer idPE;
    @JoinColumn(name = "Id_PublicacionPE", referencedColumnName = "Id_Publicacion")
    @ManyToOne(optional = false)
    private CPublicacionBibliografica idPublicacionPE;
    @JoinColumn(name = "Id_EspecialidadPE", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadPE;

    public CuPublicacionEspecialidad() {
    }

    public CuPublicacionEspecialidad(Integer idPE) {
        this.idPE = idPE;
    }

    public CuPublicacionEspecialidad(Integer idPE, CPublicacionBibliografica idPublicacionPE, CEspecialidad idEspecialidadPE) {
        this.idPE = idPE;
        this.idPublicacionPE = idPublicacionPE;
        this.idEspecialidadPE = idEspecialidadPE;
    }

    public Integer getIdPE() {
        return idPE;
    }

    public void setIdPE(Integer idPE) {
        this.idPE = idPE;
    }

    public CPublicacionBibliografica getIdPublicacionPE() {
        return idPublicacionPE;
    }

    public void setIdPublicacionPE(CPublicacionBibliografica idPublicacionPE) {
        this.idPublicacionPE = idPublicacionPE;
    }

    public CEspecialidad getIdEspecialidadPE() {
        return idEspecialidadPE;
    }

    public void setIdEspecialidadPE(CEspecialidad idEspecialidadPE) {
        this.idEspecialidadPE = idEspecialidadPE;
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
        if (!(object instanceof CuPublicacionEspecialidad)) {
            return false;
        }
        CuPublicacionEspecialidad other = (CuPublicacionEspecialidad) object;
        if ((this.idPE == null && other.idPE != null) || (this.idPE != null && !this.idPE.equals(other.idPE))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuPublicacionEspecialidad[ idPE=" + idPE + " ]";
    }
    
}
