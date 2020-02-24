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
@Table(name = "tu_usuario_ec")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioEc.findAll", query = "SELECT c FROM CuUsuarioEc c"),
    @NamedQuery(name = "CuUsuarioEc.findByIdUEC", query = "SELECT c FROM CuUsuarioEc c WHERE c.idUEC = :idUEC")})
public class CuUsuarioEc implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UEC")
    private Integer idUEC;
    @JoinColumn(name = "Id_UsuarioUEC", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUEC;
    @JoinColumn(name = "Id_EventoEC", referencedColumnName = "Id_EC")
    @ManyToOne(optional = false)
    private CEventoCientifico idEventoEC;

    public CuUsuarioEc() {
    }

    public CuUsuarioEc(Integer idUEC, CUsuario idUsuarioUEC, CEventoCientifico idEventoEC) {
        this.idUEC = idUEC;
        this.idUsuarioUEC = idUsuarioUEC;
        this.idEventoEC = idEventoEC;
    }

    public CuUsuarioEc(Integer idUEC) {
        this.idUEC = idUEC;
    }

    public Integer getIdUEC() {
        return idUEC;
    }

    public void setIdUEC(Integer idUEC) {
        this.idUEC = idUEC;
    }

    public CUsuario getIdUsuarioUEC() {
        return idUsuarioUEC;
    }

    public void setIdUsuarioUEC(CUsuario idUsuarioUEC) {
        this.idUsuarioUEC = idUsuarioUEC;
    }

    public CEventoCientifico getIdEventoEC() {
        return idEventoEC;
    }

    public void setIdEventoEC(CEventoCientifico idEventoEC) {
        this.idEventoEC = idEventoEC;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUEC != null ? idUEC.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioEc)) {
            return false;
        }
        CuUsuarioEc other = (CuUsuarioEc) object;
        if ((this.idUEC == null && other.idUEC != null) || (this.idUEC != null && !this.idUEC.equals(other.idUEC))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioEc[ idUEC=" + idUEC + " ]";
    }
    
}
