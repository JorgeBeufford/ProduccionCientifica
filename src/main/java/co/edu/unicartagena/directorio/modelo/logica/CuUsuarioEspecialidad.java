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
@Table(name = "tu_usuario_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioEspecialidad.findAll", query = "SELECT c FROM CuUsuarioEspecialidad c"),
    @NamedQuery(name = "CuUsuarioEspecialidad.findByIdUE", query = "SELECT c FROM CuUsuarioEspecialidad c WHERE c.idUE = :idUE")})
public class CuUsuarioEspecialidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UE")
    private Integer idUE;
    @JoinColumn(name = "Id_UsuarioUE", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUE;
    @JoinColumn(name = "Id_EspecialidadUE", referencedColumnName = "Id_Especialidad")
    @ManyToOne(optional = false)
    private CEspecialidad idEspecialidadUE;

    public CuUsuarioEspecialidad() {
    }

    public CuUsuarioEspecialidad(Integer idUE, CUsuario idUsuarioUE, CEspecialidad idEspecialidadUE) {
        this.idUE = idUE;
        this.idUsuarioUE = idUsuarioUE;
        this.idEspecialidadUE = idEspecialidadUE;
    }

    public CuUsuarioEspecialidad(Integer idUE) {
        this.idUE = idUE;
    }

    public Integer getIdUE() {
        return idUE;
    }

    public void setIdUE(Integer idUE) {
        this.idUE = idUE;
    }

    public CUsuario getIdUsuarioUE() {
        return idUsuarioUE;
    }

    public void setIdUsuarioUE(CUsuario idUsuarioUE) {
        this.idUsuarioUE = idUsuarioUE;
    }

    public CEspecialidad getIdEspecialidadUE() {
        return idEspecialidadUE;
    }

    public void setIdEspecialidadUE(CEspecialidad idEspecialidadUE) {
        this.idEspecialidadUE = idEspecialidadUE;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUE != null ? idUE.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioEspecialidad)) {
            return false;
        }
        CuUsuarioEspecialidad other = (CuUsuarioEspecialidad) object;
        if ((this.idUE == null && other.idUE != null) || (this.idUE != null && !this.idUE.equals(other.idUE))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioEspecialidad[ idUE=" + idUE + " ]";
    }
    
}
