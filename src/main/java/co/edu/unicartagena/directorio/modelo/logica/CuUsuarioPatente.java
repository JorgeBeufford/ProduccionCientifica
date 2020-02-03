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
@Table(name = "tu_usuario_patente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioPatente.findAll", query = "SELECT c FROM CuUsuarioPatente c"),
    @NamedQuery(name = "CuUsuarioPatente.findByIdPU", query = "SELECT c FROM CuUsuarioPatente c WHERE c.idPU = :idPU")})
public class CuUsuarioPatente implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_PU")
    private Integer idPU;
    @JoinColumn(name = "Id_UsuarioPU", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioPU;
    @JoinColumn(name = "Id_PatentePU", referencedColumnName = "NumPatente")
    @ManyToOne(optional = false)
    private CPatente idPatentePU;

    public CuUsuarioPatente() {
    }

    public CuUsuarioPatente(Integer idPU, CUsuario idUsuarioPU, CPatente idPatentePU) {
        this.idPU = idPU;
        this.idUsuarioPU = idUsuarioPU;
        this.idPatentePU = idPatentePU;
    }

    public CuUsuarioPatente(Integer idPU) {
        this.idPU = idPU;
    }

    public Integer getIdPU() {
        return idPU;
    }

    public void setIdPU(Integer idPU) {
        this.idPU = idPU;
    }

    public CUsuario getIdUsuarioPU() {
        return idUsuarioPU;
    }

    public void setIdUsuarioPU(CUsuario idUsuarioPU) {
        this.idUsuarioPU = idUsuarioPU;
    }

    public CPatente getIdPatentePU() {
        return idPatentePU;
    }

    public void setIdPatentePU(CPatente idPatentePU) {
        this.idPatentePU = idPatentePU;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPU != null ? idPU.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioPatente)) {
            return false;
        }
        CuUsuarioPatente other = (CuUsuarioPatente) object;
        if ((this.idPU == null && other.idPU != null) || (this.idPU != null && !this.idPU.equals(other.idPU))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPatente[ idPU=" + idPU + " ]";
    }
    
}
