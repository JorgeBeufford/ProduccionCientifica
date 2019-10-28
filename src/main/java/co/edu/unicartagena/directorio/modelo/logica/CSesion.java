/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "t_sesion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CSesion.findAll", query = "SELECT c FROM CSesion c"),
    @NamedQuery(name = "CSesion.findByCodigo", query = "SELECT c FROM CSesion c WHERE c.codigo = :codigo"),
    @NamedQuery(name = "CSesion.findByCorreo", query = "SELECT c FROM CSesion c WHERE c.correo = :correo"),
    @NamedQuery(name = "CSesion.findByContrasenia", query = "SELECT c FROM CSesion c WHERE c.contrasenia = :contrasenia"),
    @NamedQuery(name = "CSesion.findByIdGoogle", query = "SELECT c FROM CSesion c WHERE c.idGoogle = :idGoogle"),
    @NamedQuery(name = "CSesion.findByPrimeraSesion", query = "SELECT c FROM CSesion c WHERE c.primeraSesion = :primeraSesion"),
    @NamedQuery(name = "CSesion.findByUltimaSesion", query = "SELECT c FROM CSesion c WHERE c.ultimaSesion = :ultimaSesion")})
public class CSesion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Codigo")
    private String codigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Correo")
    private String correo;
    @Size(max = 200)
    @Column(name = "Contrasenia")
    private String contrasenia;
    @Size(max = 50)
    @Column(name = "IdGoogle")
    private String idGoogle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "PrimeraSesion")
    private boolean primeraSesion;
    @Column(name = "UltimaSesion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ultimaSesion;
    @JoinColumn(name = "Codigo", referencedColumnName = "Codigo", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private CUsuario cUsuario;

    public CSesion() {
    }

    public CSesion(String codigo) {
        this.codigo = codigo;
    }

    public CSesion(String codigo, String correo, boolean primeraSesion) {
        this.codigo = codigo;
        this.correo = correo;
        this.primeraSesion = primeraSesion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getIdGoogle() {
        return idGoogle;
    }

    public void setIdGoogle(String idGoogle) {
        this.idGoogle = idGoogle;
    }

    public boolean getPrimeraSesion() {
        return primeraSesion;
    }

    public void setPrimeraSesion(boolean primeraSesion) {
        this.primeraSesion = primeraSesion;
    }

    public Date getUltimaSesion() {
        return ultimaSesion;
    }

    public void setUltimaSesion(Date ultimaSesion) {
        this.ultimaSesion = ultimaSesion;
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
        hash += (codigo != null ? codigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CSesion)) {
            return false;
        }
        CSesion other = (CSesion) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CSesion[ codigo=" + codigo + " ]";
    }
    
}
