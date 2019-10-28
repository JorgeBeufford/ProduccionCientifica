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
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "tu_usuario_publicacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioPublicacion.findAll", query = "SELECT c FROM CuUsuarioPublicacion c"),
    @NamedQuery(name = "CuUsuarioPublicacion.findByPublicacion", query = "SELECT c FROM CuUsuarioPublicacion c WHERE c.publicacion = :publicacion"),
    @NamedQuery(name = "CuUsuarioPublicacion.findByPermiso", query = "SELECT c FROM CuUsuarioPublicacion c WHERE c.permiso = :permiso"),
    @NamedQuery(name = "CuUsuarioPublicacion.findByIdUP", query = "SELECT c FROM CuUsuarioPublicacion c WHERE c.idUP = :idUP")})
public class CuUsuarioPublicacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Publicacion")
    private String publicacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Permiso")
    private boolean permiso;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UP")
    private Integer idUP;
    @JoinColumn(name = "Id_PublicacionTU", referencedColumnName = "Id_Publicacion")
    @ManyToOne(optional = false)
    private CPublicacionBibliografica idPublicacionTU;
    @JoinColumn(name = "Id_UsuarioTU", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioTU;

    public CuUsuarioPublicacion() {
    }

    public CuUsuarioPublicacion(Integer idUP) {
        this.idUP = idUP;
    }

    public CuUsuarioPublicacion(Integer idUP, String publicacion, boolean permiso, CPublicacionBibliografica idPublicacionTU, CUsuario idUsuarioTU) {
        this.idUP = idUP;
        this.publicacion = publicacion;
        this.permiso = permiso;
        this.idPublicacionTU = idPublicacionTU;
        this.idUsuarioTU = idUsuarioTU;
    }

    public String getPublicacion() {
        return publicacion;
    }

    public void setPublicacion(String publicacion) {
        this.publicacion = publicacion;
    }

    public boolean getPermiso() {
        return permiso;
    }

    public void setPermiso(boolean permiso) {
        this.permiso = permiso;
    }

    public Integer getIdUP() {
        return idUP;
    }

    public void setIdUP(Integer idUP) {
        this.idUP = idUP;
    }

    public CPublicacionBibliografica getIdPublicacionTU() {
        return idPublicacionTU;
    }

    public void setIdPublicacionTU(CPublicacionBibliografica idPublicacionTU) {
        this.idPublicacionTU = idPublicacionTU;
    }

    public CUsuario getIdUsuarioTU() {
        return idUsuarioTU;
    }

    public void setIdUsuarioTU(CUsuario idUsuarioTU) {
        this.idUsuarioTU = idUsuarioTU;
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
        if (!(object instanceof CuUsuarioPublicacion)) {
            return false;
        }
        CuUsuarioPublicacion other = (CuUsuarioPublicacion) object;
        if ((this.idUP == null && other.idUP != null) || (this.idUP != null && !this.idUP.equals(other.idUP))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPublicacion[ idUP=" + idUP + " ]";
    }
    
}
