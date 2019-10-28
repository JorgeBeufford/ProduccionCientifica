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
@Table(name = "t_gran_area")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CGranArea.findAll", query = "SELECT c FROM CGranArea c"),
    @NamedQuery(name = "CGranArea.findByNombre", query = "SELECT c FROM CGranArea c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "CGranArea.findByIdGranArea", query = "SELECT c FROM CGranArea c WHERE c.idGranArea = :idGranArea")})
public class CGranArea implements Serializable {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Nombre")
    private String nombre;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Gran_Area")
    private Integer idGranArea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGranArea")
    private List<CArea> cAreaList;

    public CGranArea() {
    }

    public CGranArea(Integer idGranArea) {
        this.idGranArea = idGranArea;
    }

    public CGranArea(Integer idGranArea, String nombre) {
        this.idGranArea = idGranArea;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getIdGranArea() {
        return idGranArea;
    }

    public void setIdGranArea(Integer idGranArea) {
        this.idGranArea = idGranArea;
    }

    @XmlTransient
    public List<CArea> getCAreaList() {
        return cAreaList;
    }

    public void setCAreaList(List<CArea> cAreaList) {
        this.cAreaList = cAreaList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGranArea != null ? idGranArea.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CGranArea)) {
            return false;
        }
        CGranArea other = (CGranArea) object;
        if ((this.idGranArea == null && other.idGranArea != null) || (this.idGranArea != null && !this.idGranArea.equals(other.idGranArea))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CGranArea[ idGranArea=" + idGranArea + " ]";
    }
    
}
