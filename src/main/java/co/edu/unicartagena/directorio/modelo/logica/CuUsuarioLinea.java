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
@Table(name = "tu_usuario_linea")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioLinea.findAll", query = "SELECT c FROM CuUsuarioLinea c"),
    @NamedQuery(name = "CuUsuarioLinea.findByIdUL", query = "SELECT c FROM CuUsuarioLinea c WHERE c.idUL = :idUL")})
public class CuUsuarioLinea implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UL")
    private Integer idUL;
    @JoinColumn(name = "Id_UsuarioUL", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUL;
    @JoinColumn(name = "Id_LineaUL", referencedColumnName = "Id_Linea")
    @ManyToOne(optional = false)
    private CLinea idLineaUL;

    public CuUsuarioLinea() {
    }

    public CuUsuarioLinea(Integer idUL) {
        this.idUL = idUL;
    }

    public Integer getIdUL() {
        return idUL;
    }

    public void setIdUL(Integer idUL) {
        this.idUL = idUL;
    }

    public CUsuario getIdUsuarioUL() {
        return idUsuarioUL;
    }

    public void setIdUsuarioUL(CUsuario idUsuarioUL) {
        this.idUsuarioUL = idUsuarioUL;
    }

    public CLinea getIdLineaUL() {
        return idLineaUL;
    }

    public void setIdLineaUL(CLinea idLineaUL) {
        this.idLineaUL = idLineaUL;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUL != null ? idUL.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioLinea)) {
            return false;
        }
        CuUsuarioLinea other = (CuUsuarioLinea) object;
        if ((this.idUL == null && other.idUL != null) || (this.idUL != null && !this.idUL.equals(other.idUL))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioLinea[ idUL=" + idUL + " ]";
    }
    
}
