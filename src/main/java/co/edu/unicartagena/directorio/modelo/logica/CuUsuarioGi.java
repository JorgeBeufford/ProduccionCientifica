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
@Table(name = "tu_usuario_gi")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioGi.findAll", query = "SELECT c FROM CuUsuarioGi c"),
    @NamedQuery(name = "CuUsuarioGi.findByCargo", query = "SELECT c FROM CuUsuarioGi c WHERE c.cargo = :cargo"),
    @NamedQuery(name = "CuUsuarioGi.findByIdUGI", query = "SELECT c FROM CuUsuarioGi c WHERE c.idUGI = :idUGI")})
public class CuUsuarioGi implements Serializable {
    private static final long serialVersionUID = 1L;
    @Size(max = 15)
    @Column(name = "Cargo")
    private String cargo;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UGI")
    private Integer idUGI;
    @JoinColumn(name = "Codigo_GI", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion codigoGI;
    @JoinColumn(name = "Codigo_Usuario", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario codigoUsuario;

    public CuUsuarioGi() {
    }

    public CuUsuarioGi(Integer idUGI, CGrupoDeInvestigacion codigoGI, CUsuario codigoUsuario, String cargo) {
        this.idUGI = idUGI;
        this.codigoGI = codigoGI;
        this.codigoUsuario = codigoUsuario;
        this.cargo = cargo;
    }    

    public CuUsuarioGi(Integer idUGI, CuUsuarioGi cuUsuarioGi) {        
        this.idUGI = idUGI;
        this.codigoGI = cuUsuarioGi.codigoGI;
        this.codigoUsuario = cuUsuarioGi.codigoUsuario;
        this.cargo = cuUsuarioGi.cargo;
    }
    
    public CuUsuarioGi(Integer idUGI) {
        this.idUGI = idUGI;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Integer getIdUGI() {
        return idUGI;
    }

    public void setIdUGI(Integer idUGI) {
        this.idUGI = idUGI;
    }

    public CGrupoDeInvestigacion getCodigoGI() {
        return codigoGI;
    }

    public void setCodigoGI(CGrupoDeInvestigacion codigoGI) {
        this.codigoGI = codigoGI;
    }

    public CUsuario getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(CUsuario codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUGI != null ? idUGI.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioGi)) {
            return false;
        }
        CuUsuarioGi other = (CuUsuarioGi) object;
        if ((this.idUGI == null && other.idUGI != null) || (this.idUGI != null && !this.idUGI.equals(other.idUGI))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi[ idUGI=" + idUGI + " ]";
    }
    
}
