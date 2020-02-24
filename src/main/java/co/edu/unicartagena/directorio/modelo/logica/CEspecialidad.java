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
@Table(name = "t_especialidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CEspecialidad.findAll", query = "SELECT c FROM CEspecialidad c"),
    @NamedQuery(name = "CEspecialidad.findByNombre", query = "SELECT c FROM CEspecialidad c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "CEspecialidad.findByIdEspecialidad", query = "SELECT c FROM CEspecialidad c WHERE c.idEspecialidad = :idEspecialidad")})
public class CEspecialidad implements Serializable {
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadECES")
    private List<CuEcEspecialidad> cuEcEspecialidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadIAE")
    private List<CuIaEspecialidad> cuIaEspecialidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadEP")
    private List<CuPatenteEspecialidad> cuPatenteEspecialidadList;
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Nombre")
    private String nombre;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Especialidad")
    private Integer idEspecialidad;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadTE")
    private List<CuTutoriaEspecialidad> cuTutoriaEspecialidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadPE")
    private List<CuPublicacionEspecialidad> cuPublicacionEspecialidadList;
    @JoinColumn(name = "Id_Area", referencedColumnName = "Id_Area")
    @ManyToOne(optional = false)
    private CArea idArea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadUE")
    private List<CuUsuarioEspecialidad> cuUsuarioEspecialidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadCE")
    private List<CuContenidoEspecialidad> cuContenidoEspecialidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEspecialidadPrE")
    private List<CuProyectoEspecialidad> cuProyectoEspecialidadList;

    public CEspecialidad() {
    }

    public CEspecialidad(Integer idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public CEspecialidad(Integer idEspecialidad, String nombre) {
        this.idEspecialidad = idEspecialidad;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(Integer idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    @XmlTransient
    public List<CuTutoriaEspecialidad> getCuTutoriaEspecialidadList() {
        return cuTutoriaEspecialidadList;
    }

    public void setCuTutoriaEspecialidadList(List<CuTutoriaEspecialidad> cuTutoriaEspecialidadList) {
        this.cuTutoriaEspecialidadList = cuTutoriaEspecialidadList;
    }

    @XmlTransient
    public List<CuPublicacionEspecialidad> getCuPublicacionEspecialidadList() {
        return cuPublicacionEspecialidadList;
    }

    public void setCuPublicacionEspecialidadList(List<CuPublicacionEspecialidad> cuPublicacionEspecialidadList) {
        this.cuPublicacionEspecialidadList = cuPublicacionEspecialidadList;
    }

    public CArea getIdArea() {
        return idArea;
    }

    public void setIdArea(CArea idArea) {
        this.idArea = idArea;
    }

    @XmlTransient
    public List<CuUsuarioEspecialidad> getCuUsuarioEspecialidadList() {
        return cuUsuarioEspecialidadList;
    }

    public void setCuUsuarioEspecialidadList(List<CuUsuarioEspecialidad> cuUsuarioEspecialidadList) {
        this.cuUsuarioEspecialidadList = cuUsuarioEspecialidadList;
    }

    @XmlTransient
    public List<CuContenidoEspecialidad> getCuContenidoEspecialidadList() {
        return cuContenidoEspecialidadList;
    }

    public void setCuContenidoEspecialidadList(List<CuContenidoEspecialidad> cuContenidoEspecialidadList) {
        this.cuContenidoEspecialidadList = cuContenidoEspecialidadList;
    }

    @XmlTransient
    public List<CuProyectoEspecialidad> getCuProyectoEspecialidadList() {
        return cuProyectoEspecialidadList;
    }

    public void setCuProyectoEspecialidadList(List<CuProyectoEspecialidad> cuProyectoEspecialidadList) {
        this.cuProyectoEspecialidadList = cuProyectoEspecialidadList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEspecialidad != null ? idEspecialidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CEspecialidad)) {
            return false;
        }
        CEspecialidad other = (CEspecialidad) object;
        if ((this.idEspecialidad == null && other.idEspecialidad != null) || (this.idEspecialidad != null && !this.idEspecialidad.equals(other.idEspecialidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CEspecialidad[ idEspecialidad=" + idEspecialidad + " ]";
    }

    @XmlTransient
    public List<CuPatenteEspecialidad> getCuPatenteEspecialidadList() {
        return cuPatenteEspecialidadList;
    }

    public void setCuPatenteEspecialidadList(List<CuPatenteEspecialidad> cuPatenteEspecialidadList) {
        this.cuPatenteEspecialidadList = cuPatenteEspecialidadList;
    }

    @XmlTransient
    public List<CuIaEspecialidad> getCuIaEspecialidadList() {
        return cuIaEspecialidadList;
    }

    public void setCuIaEspecialidadList(List<CuIaEspecialidad> cuIaEspecialidadList) {
        this.cuIaEspecialidadList = cuIaEspecialidadList;
    }

    @XmlTransient
    public List<CuEcEspecialidad> getCuEcEspecialidadList() {
        return cuEcEspecialidadList;
    }

    public void setCuEcEspecialidadList(List<CuEcEspecialidad> cuEcEspecialidadList) {
        this.cuEcEspecialidadList = cuEcEspecialidadList;
    }
    
}
