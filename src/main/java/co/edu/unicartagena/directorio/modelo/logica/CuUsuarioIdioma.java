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
@Table(name = "tu_usuario_idioma")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioIdioma.findAll", query = "SELECT c FROM CuUsuarioIdioma c"),
    @NamedQuery(name = "CuUsuarioIdioma.findByIdUI", query = "SELECT c FROM CuUsuarioIdioma c WHERE c.idUI = :idUI")})
public class CuUsuarioIdioma implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UI")
    private Integer idUI;
    @JoinColumn(name = "Id_UsuarioUI", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUI;
    @JoinColumn(name = "Id_IdiomaUI", referencedColumnName = "Id")
    @ManyToOne(optional = false)
    private CIdioma idIdiomaUI;

    public CuUsuarioIdioma() {
    }

    public CuUsuarioIdioma(Integer idUI) {
        this.idUI = idUI;
    }

    public Integer getIdUI() {
        return idUI;
    }

    public void setIdUI(Integer idUI) {
        this.idUI = idUI;
    }

    public CUsuario getIdUsuarioUI() {
        return idUsuarioUI;
    }

    public void setIdUsuarioUI(CUsuario idUsuarioUI) {
        this.idUsuarioUI = idUsuarioUI;
    }

    public CIdioma getIdIdiomaUI() {
        return idIdiomaUI;
    }

    public void setIdIdiomaUI(CIdioma idIdiomaUI) {
        this.idIdiomaUI = idIdiomaUI;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUI != null ? idUI.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioIdioma)) {
            return false;
        }
        CuUsuarioIdioma other = (CuUsuarioIdioma) object;
        if ((this.idUI == null && other.idUI != null) || (this.idUI != null && !this.idUI.equals(other.idUI))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioIdioma[ idUI=" + idUI + " ]";
    }
    
}
