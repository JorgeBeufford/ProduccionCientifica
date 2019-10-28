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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "t_area")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CArea.findAll", query = "SELECT c FROM CArea c"),
    @NamedQuery(name = "CArea.findByNombre", query = "SELECT c FROM CArea c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "CArea.findByIdArea", query = "SELECT c FROM CArea c WHERE c.idArea = :idArea")})
public class CArea implements Serializable {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Nombre")
    private String nombre;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Area")
    private Integer idArea;
    @JoinColumn(name = "Id_GranArea", referencedColumnName = "Id_Gran_Area")
    @ManyToOne(optional = false)
    private CGranArea idGranArea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idArea")
    private List<CEspecialidad> cEspecialidadList;

    public CArea() {
    }

    public CArea(Integer idArea) {
        this.idArea = idArea;
    }

    public CArea(Integer idArea, String nombre) {
        this.idArea = idArea;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getIdArea() {
        return idArea;
    }

    public void setIdArea(Integer idArea) {
        this.idArea = idArea;
    }

    public CGranArea getIdGranArea() {
        return idGranArea;
    }

    public void setIdGranArea(CGranArea idGranArea) {
        this.idGranArea = idGranArea;
    }

    @XmlTransient
    public List<CEspecialidad> getCEspecialidadList() {
        return cEspecialidadList;
    }

    public void setCEspecialidadList(List<CEspecialidad> cEspecialidadList) {
        this.cEspecialidadList = cEspecialidadList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idArea != null ? idArea.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CArea)) {
            return false;
        }
        CArea other = (CArea) object;
        if ((this.idArea == null && other.idArea != null) || (this.idArea != null && !this.idArea.equals(other.idArea))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CArea[ idArea=" + idArea + " ]";
    }
    
}
