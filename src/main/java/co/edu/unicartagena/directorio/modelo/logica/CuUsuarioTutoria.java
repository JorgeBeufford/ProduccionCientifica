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
@Table(name = "tu_usuario_tutoria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioTutoria.findAll", query = "SELECT c FROM CuUsuarioTutoria c"),
    @NamedQuery(name = "CuUsuarioTutoria.findByIdUT", query = "SELECT c FROM CuUsuarioTutoria c WHERE c.idUT = :idUT"),
    @NamedQuery(name = "CuUsuarioTutoria.findByPermiso", query = "SELECT c FROM CuUsuarioTutoria c WHERE c.permiso = :permiso")})
public class CuUsuarioTutoria implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UT")
    private Integer idUT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Permiso")
    private boolean permiso;
    @JoinColumn(name = "Id_UsuarioUT", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUT;
    @JoinColumn(name = "Id_TutoriaUT", referencedColumnName = "Id_Tutoria")
    @ManyToOne(optional = false)
    private CTutoria idTutoriaUT;

    public CuUsuarioTutoria() {
    }

    public CuUsuarioTutoria(Integer idUT) {
        this.idUT = idUT;
    }

    public CuUsuarioTutoria(Integer idUT, boolean permiso, CTutoria idTutoriaUT, CUsuario idUsuarioUT) {
        this.idUT = idUT;
        this.permiso = permiso;
        this.idUsuarioUT = idUsuarioUT;
        this.idTutoriaUT = idTutoriaUT;
    }

    public Integer getIdUT() {
        return idUT;
    }

    public void setIdUT(Integer idUT) {
        this.idUT = idUT;
    }

    public boolean getPermiso() {
        return permiso;
    }

    public void setPermiso(boolean permiso) {
        this.permiso = permiso;
    }

    public CUsuario getIdUsuarioUT() {
        return idUsuarioUT;
    }

    public void setIdUsuarioUT(CUsuario idUsuarioUT) {
        this.idUsuarioUT = idUsuarioUT;
    }

    public CTutoria getIdTutoriaUT() {
        return idTutoriaUT;
    }

    public void setIdTutoriaUT(CTutoria idTutoriaUT) {
        this.idTutoriaUT = idTutoriaUT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUT != null ? idUT.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioTutoria)) {
            return false;
        }
        CuUsuarioTutoria other = (CuUsuarioTutoria) object;
        if ((this.idUT == null && other.idUT != null) || (this.idUT != null && !this.idUT.equals(other.idUT))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioTutoria[ idUT=" + idUT + " ]";
    }
    
}
