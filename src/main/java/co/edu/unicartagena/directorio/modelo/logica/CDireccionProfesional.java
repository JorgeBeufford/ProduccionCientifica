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
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "t_direccion_profesional")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CDireccionProfesional.findAll", query = "SELECT c FROM CDireccionProfesional c"),
    @NamedQuery(name = "CDireccionProfesional.findByInstitucion", query = "SELECT c FROM CDireccionProfesional c WHERE c.institucion = :institucion"),
    @NamedQuery(name = "CDireccionProfesional.findByProvincia", query = "SELECT c FROM CDireccionProfesional c WHERE c.provincia = :provincia"),
    @NamedQuery(name = "CDireccionProfesional.findByCiudad", query = "SELECT c FROM CDireccionProfesional c WHERE c.ciudad = :ciudad"),
    @NamedQuery(name = "CDireccionProfesional.findByIdUsuario", query = "SELECT c FROM CDireccionProfesional c WHERE c.idUsuario = :idUsuario")})
public class CDireccionProfesional implements Serializable {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Institucion")
    private String institucion;
    @Lob
    @Size(max = 65535)
    @Column(name = "Direccion")
    private String direccion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Provincia")
    private String provincia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Ciudad")
    private String ciudad;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Id_Usuario")
    private String idUsuario;
    @JoinColumn(name = "Id_Usuario", referencedColumnName = "Codigo", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private CUsuario cUsuario;

    public CDireccionProfesional() {
    }

    public CDireccionProfesional(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public CDireccionProfesional(String idUsuario, String institucion, String provincia, String ciudad) {
        this.idUsuario = idUsuario;
        this.institucion = institucion;
        this.provincia = provincia;
        this.ciudad = ciudad;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public CUsuario getCUsuario() {
        return cUsuario;
    }

    public void setCUsuario(CUsuario cUsuario) {
        this.cUsuario = cUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUsuario != null ? idUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CDireccionProfesional)) {
            return false;
        }
        CDireccionProfesional other = (CDireccionProfesional) object;
        if ((this.idUsuario == null && other.idUsuario != null) || (this.idUsuario != null && !this.idUsuario.equals(other.idUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CDireccionProfesional[ idUsuario=" + idUsuario + " ]";
    }
    
}
