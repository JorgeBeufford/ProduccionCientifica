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
@Table(name = "tu_usuario_proyecto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioProyecto.findAll", query = "SELECT c FROM CuUsuarioProyecto c"),
    @NamedQuery(name = "CuUsuarioProyecto.findByIdUP", query = "SELECT c FROM CuUsuarioProyecto c WHERE c.idUP = :idUP"),
    @NamedQuery(name = "CuUsuarioProyecto.findByPermiso", query = "SELECT c FROM CuUsuarioProyecto c WHERE c.permiso = :permiso")})
public class CuUsuarioProyecto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UP")
    private Integer idUP;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Permiso")
    private boolean permiso;
    @JoinColumn(name = "Id_UsuarioUPr", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUPr;
    @JoinColumn(name = "Id_ProyectoUPr", referencedColumnName = "Id_Proyecto")
    @ManyToOne(optional = false)
    private CProyecto idProyectoUPr;

    public CuUsuarioProyecto() {
    }

    public CuUsuarioProyecto(Integer idUP) {
        this.idUP = idUP;
    }

    public CuUsuarioProyecto(Integer idUP, CUsuario idUsuarioUPr, CProyecto idProyectoUPr) {
        this.idUP = idUP;
        this.idUsuarioUPr = idUsuarioUPr;
        this.idProyectoUPr = idProyectoUPr;
    }

    public CuUsuarioProyecto(Integer idUP, boolean permiso, CProyecto idProyectoUPr, CUsuario idUsuarioUPr) {
        this.idUP = idUP;
        this.permiso = permiso;
        this.idProyectoUPr = idProyectoUPr;
        this.idUsuarioUPr = idUsuarioUPr;
    }

    public Integer getIdUP() {
        return idUP;
    }

    public void setIdUP(Integer idUP) {
        this.idUP = idUP;
    }

    public boolean getPermiso() {
        return permiso;
    }

    public void setPermiso(boolean permiso) {
        this.permiso = permiso;
    }

    public CUsuario getIdUsuarioUPr() {
        return idUsuarioUPr;
    }

    public void setIdUsuarioUPr(CUsuario idUsuarioUPr) {
        this.idUsuarioUPr = idUsuarioUPr;
    }

    public CProyecto getIdProyectoUPr() {
        return idProyectoUPr;
    }

    public void setIdProyectoUPr(CProyecto idProyectoUPr) {
        this.idProyectoUPr = idProyectoUPr;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUP != null ? idUP.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioProyecto)) {
            return false;
        }
        CuUsuarioProyecto other = (CuUsuarioProyecto) object;
        if ((this.idUP == null && other.idUP != null) || (this.idUP != null && !this.idUP.equals(other.idUP))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto[ idUP=" + idUP + " ]";
    }
    
}
