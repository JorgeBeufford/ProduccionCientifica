/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "t_evento_cientifico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CEventoCientifico.findAll", query = "SELECT c FROM CEventoCientifico c"),
    @NamedQuery(name = "CEventoCientifico.findByTipo", query = "SELECT c FROM CEventoCientifico c WHERE c.tipo = :tipo"),
    @NamedQuery(name = "CEventoCientifico.findByAmbito", query = "SELECT c FROM CEventoCientifico c WHERE c.ambito = :ambito"),
    @NamedQuery(name = "CEventoCientifico.findByCuidad", query = "SELECT c FROM CEventoCientifico c WHERE c.cuidad = :cuidad"),
    @NamedQuery(name = "CEventoCientifico.findByFechaInicio", query = "SELECT c FROM CEventoCientifico c WHERE c.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "CEventoCientifico.findByFechaFin", query = "SELECT c FROM CEventoCientifico c WHERE c.fechaFin = :fechaFin"),
    @NamedQuery(name = "CEventoCientifico.findByRol", query = "SELECT c FROM CEventoCientifico c WHERE c.rol = :rol"),
    @NamedQuery(name = "CEventoCientifico.findByParticipacionInstitucion", query = "SELECT c FROM CEventoCientifico c WHERE c.participacionInstitucion = :participacionInstitucion"),
    @NamedQuery(name = "CEventoCientifico.findByInstitucion", query = "SELECT c FROM CEventoCientifico c WHERE c.institucion = :institucion"),
    @NamedQuery(name = "CEventoCientifico.findByIdEC", query = "SELECT c FROM CEventoCientifico c WHERE c.idEC = :idEC")})
public class CEventoCientifico implements Serializable, Comparable<CEventoCientifico> {
    @Size(max = 50)
    @Column(name = "Coautores_Ext")
    private String coautoresExt;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEventoECES")
    private List<CuEcEspecialidad> cuEcEspecialidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEventoEC")
    private List<CuUsuarioEc> cuUsuarioEcList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idECEG")
    private List<CuEcGi> cuEcGiList;
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Nombre")
    private String nombre;
    @Size(max = 15)
    @Column(name = "Tipo")
    private String tipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Ambito")
    private String ambito;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Cuidad")
    private String cuidad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Lugar")
    private String lugar;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Rol")
    private String rol;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Participacion_Institucion")
    private String participacionInstitucion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Institucion")
    private String institucion;
    @Lob
    @Size(max = 65535)
    @Column(name = "Descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Palabras_Clave")
    private String palabrasClave;
    @Size(min = 1, max = 65535)
    @Column(name = "Coautores")
    private String coautores;
    @Size(max = 200)
    @Column(name = "Facultad")
    private String facultad;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_EC")
    private Integer idEC;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idECP")
    private List<CProducto> cProductoList;

    public CEventoCientifico() {
    }

    public CEventoCientifico(Integer idEC) {
        this.idEC = idEC;
    }

    public CEventoCientifico(Integer idEC, CEventoCientifico eventoCientifico) {       
        this.idEC = idEC;
        this.nombre = eventoCientifico.nombre;
        this.ambito = eventoCientifico.ambito;
        this.cuidad = eventoCientifico.cuidad;
        this.fechaInicio = eventoCientifico.fechaInicio;
        this.fechaFin = eventoCientifico.fechaFin;
        this.lugar = eventoCientifico.lugar;
        this.rol = eventoCientifico.rol;
        this.participacionInstitucion = eventoCientifico.participacionInstitucion;
        this.institucion = eventoCientifico.institucion;
        this.palabrasClave = eventoCientifico.palabrasClave;
        this.descripcion = eventoCientifico.descripcion;
        this.facultad = eventoCientifico.facultad;
        this.tipo = eventoCientifico.tipo;
        this.coautoresExt = eventoCientifico.coautoresExt;
    }
    
    public CEventoCientifico(Integer idEC, String nombre, String ambito, String cuidad, Date fechaInicio, Date fechaFin, String lugar, String rol, String participacionInstitucion, String institucion, String palabrasClave) {
        this.idEC = idEC;
        this.nombre = nombre;
        this.ambito = ambito;
        this.cuidad = cuidad;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.lugar = lugar;
        this.rol = rol;
        this.participacionInstitucion = participacionInstitucion;
        this.institucion = institucion;
        this.palabrasClave = palabrasClave;
    }

    public String informacion() {
        return "<b>" + this.nombre + "</b><br/>" + this.tipo + this.ambito + "<br/>";
    }

    public String informacionReporte() {
        String informacion = "";
        if (!this.descripcion.equals("")) {
            informacion += "<b>Resumen: </b>" + this.descripcion + "<br/>";
        }
        informacion += "<b>Palabras clave: </b>" + this.palabrasClave + "<br/>";
        return informacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public String getCuidad() {
        return cuidad;
    }

    public void setCuidad(String cuidad) {
        this.cuidad = cuidad;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getParticipacionInstitucion() {
        return participacionInstitucion;
    }

    public void setParticipacionInstitucion(String participacionInstitucion) {
        this.participacionInstitucion = participacionInstitucion;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPalabrasClave() {
        return palabrasClave;
    }

    public void setPalabrasClave(String palabrasClave) {
        this.palabrasClave = palabrasClave;
    }

    public String getCoautores() {
        return coautores;
    }

    public void setCoautores(String coautores) {
        this.coautores = coautores;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    public Integer getIdEC() {
        return idEC;
    }

    public void setIdEC(Integer idEC) {
        this.idEC = idEC;
    }

    @XmlTransient
    public List<CProducto> getCProductoList() {
        return cProductoList;
    }

    public void setCProductoList(List<CProducto> cProductoList) {
        this.cProductoList = cProductoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEC != null ? idEC.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CEventoCientifico)) {
            return false;
        }
        CEventoCientifico other = (CEventoCientifico) object;
        if ((this.idEC == null && other.idEC != null) || (this.idEC != null && !this.idEC.equals(other.idEC))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CEventoCientifico[ idEC=" + idEC + " ]";
    }

    @Override
    public int compareTo(CEventoCientifico t) {
        if (t.getFechaInicio().before(fechaInicio)) {
            return -1;
        } else if (t.getFechaInicio().before(fechaInicio)) {
            return 0;
        } else {
            return 1;
        }
    }

    @XmlTransient
    public List<CuEcEspecialidad> getCuEcEspecialidadList() {
        return cuEcEspecialidadList;
    }

    public void setCuEcEspecialidadList(List<CuEcEspecialidad> cuEcEspecialidadList) {
        this.cuEcEspecialidadList = cuEcEspecialidadList;
    }

    @XmlTransient
    public List<CuUsuarioEc> getCuUsuarioEcList() {
        return cuUsuarioEcList;
    }

    public void setCuUsuarioEcList(List<CuUsuarioEc> cuUsuarioEcList) {
        this.cuUsuarioEcList = cuUsuarioEcList;
    }

    @XmlTransient
    public List<CuEcGi> getCuEcGiList() {
        return cuEcGiList;
    }

    public void setCuEcGiList(List<CuEcGi> cuEcGiList) {
        this.cuEcGiList = cuEcGiList;
    }

    public String getCoautoresExt() {
        return coautoresExt;
    }

    public void setCoautoresExt(String coautoresExt) {
        this.coautoresExt = coautoresExt;
    }

}
