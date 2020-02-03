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
@Table(name = "tu_usuario_contenido")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioContenido.findAll", query = "SELECT c FROM CuUsuarioContenido c"),
    @NamedQuery(name = "CuUsuarioContenido.findByIdUC", query = "SELECT c FROM CuUsuarioContenido c WHERE c.idUC = :idUC")})
public class CuUsuarioContenido implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UC")
    private Integer idUC;
    @JoinColumn(name = "Id_Usuario_UC", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUC;
    @JoinColumn(name = "Id_Contenido_EC", referencedColumnName = "Id_Contenido")
    @ManyToOne(optional = false)
    private CContenido idContenidoEC;

    public CuUsuarioContenido() {
    }

    public CuUsuarioContenido(Integer idUC, CUsuario idUsuarioUC, CContenido idContenidoEC) {
        this.idUC = idUC;
        this.idUsuarioUC = idUsuarioUC;
        this.idContenidoEC = idContenidoEC;
    }
        

    public CuUsuarioContenido(Integer idUC) {
        this.idUC = idUC;
    }

    public Integer getIdUC() {
        return idUC;
    }

    public void setIdUC(Integer idUC) {
        this.idUC = idUC;
    }

    public CUsuario getIdUsuarioUC() {
        return idUsuarioUC;
    }

    public void setIdUsuarioUC(CUsuario idUsuarioUC) {
        this.idUsuarioUC = idUsuarioUC;
    }

    public CContenido getIdContenidoEC() {
        return idContenidoEC;
    }

    public void setIdContenidoEC(CContenido idContenidoEC) {
        this.idContenidoEC = idContenidoEC;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUC != null ? idUC.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioContenido)) {
            return false;
        }
        CuUsuarioContenido other = (CuUsuarioContenido) object;
        if ((this.idUC == null && other.idUC != null) || (this.idUC != null && !this.idUC.equals(other.idUC))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioContenido[ idUC=" + idUC + " ]";
    }
    
}
