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
@Table(name = "tu_contenido_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuContenidoEspecialidad.findAll", query = "SELECT c FROM CuContenidoEspecialidad c"),
    @NamedQuery(name = "CuContenidoEspecialidad.findByIdCE", query = "SELECT c FROM CuContenidoEspecialidad c WHERE c.idCE = :idCE")})
public class CuContenidoEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_CE")
    private Integer idCE;
    @JoinColumn(name = "Id_ContenidoCE", referencedColumnName = "Id_Contenido")
    @ManyToOne(optional = false)
    private CContenido idContenidoCE;
    @JoinColumn(name = "Id_EspecialidadCE", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadCE;

    public CuContenidoEspecialidad() {
    }

    public CuContenidoEspecialidad(Integer idCE, CContenido idContenidoCE, CEspecialidad idEspecialidadCE) {
        this.idCE = idCE;
        this.idContenidoCE = idContenidoCE;
        this.idEspecialidadCE = idEspecialidadCE;
    }        

    public CuContenidoEspecialidad(Integer idCE) {
        this.idCE = idCE;
    }

    public Integer getIdCE() {
        return idCE;
    }

    public void setIdCE(Integer idCE) {
        this.idCE = idCE;
    }

    public CContenido getIdContenidoCE() {
        return idContenidoCE;
    }

    public void setIdContenidoCE(CContenido idContenidoCE) {
        this.idContenidoCE = idContenidoCE;
    }

    public CEspecialidad getIdEspecialidadCE() {
        return idEspecialidadCE;
    }

    public void setIdEspecialidadCE(CEspecialidad idEspecialidadCE) {
        this.idEspecialidadCE = idEspecialidadCE;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCE != null ? idCE.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuContenidoEspecialidad)) {
            return false;
        }
        CuContenidoEspecialidad other = (CuContenidoEspecialidad) object;
        if ((this.idCE == null && other.idCE != null) || (this.idCE != null && !this.idCE.equals(other.idCE))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuContenidoEspecialidad[ idCE=" + idCE + " ]";
    }
    
}
