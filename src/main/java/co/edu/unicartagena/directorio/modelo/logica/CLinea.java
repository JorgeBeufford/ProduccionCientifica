/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "t_linea")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CLinea.findAll", query = "SELECT c FROM CLinea c"),
    @NamedQuery(name = "CLinea.findByActivo", query = "SELECT c FROM CLinea c WHERE c.activo = :activo"),
    @NamedQuery(name = "CLinea.findByIdLinea", query = "SELECT c FROM CLinea c WHERE c.idLinea = :idLinea")})
public class CLinea implements Serializable {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Activo")
    private boolean activo;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Linea")
    private Integer idLinea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idLineaUL")
    private List<CuUsuarioLinea> cuUsuarioLineaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idLineaGL")
    private List<CuGrupoLinea> cuGrupoLineaList;

    public CLinea() {
    }

    public CLinea(Integer idLinea) {
        this.idLinea = idLinea;
    }

    public CLinea(Integer idLinea, String nombre, boolean activo) {
        this.idLinea = idLinea;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String estado(){
        if(this.activo){
            return "Activa";
        }
        return "Inactiva";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Integer getIdLinea() {
        return idLinea;
    }

    public void setIdLinea(Integer idLinea) {
        this.idLinea = idLinea;
    }

    @XmlTransient
    public List<CuUsuarioLinea> getCuUsuarioLineaList() {
        return cuUsuarioLineaList;
    }

    public void setCuUsuarioLineaList(List<CuUsuarioLinea> cuUsuarioLineaList) {
        this.cuUsuarioLineaList = cuUsuarioLineaList;
    }

    @XmlTransient
    public List<CuGrupoLinea> getCuGrupoLineaList() {
        return cuGrupoLineaList;
    }

    public void setCuGrupoLineaList(List<CuGrupoLinea> cuGrupoLineaList) {
        this.cuGrupoLineaList = cuGrupoLineaList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLinea != null ? idLinea.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CLinea)) {
            return false;
        }
        CLinea other = (CLinea) object;
        if ((this.idLinea == null && other.idLinea != null) || (this.idLinea != null && !this.idLinea.equals(other.idLinea))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CLinea[ idLinea=" + idLinea + " ]";
    }
    
}
