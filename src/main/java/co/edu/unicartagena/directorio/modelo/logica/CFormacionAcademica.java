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
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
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
@Table(name = "t_formacion_academica")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CFormacionAcademica.findAll", query = "SELECT c FROM CFormacionAcademica c"),
    @NamedQuery(name = "CFormacionAcademica.findByInstitucion", query = "SELECT c FROM CFormacionAcademica c WHERE c.institucion = :institucion"),
    @NamedQuery(name = "CFormacionAcademica.findByPais", query = "SELECT c FROM CFormacionAcademica c WHERE c.pais = :pais"),
    @NamedQuery(name = "CFormacionAcademica.findByProvincia", query = "SELECT c FROM CFormacionAcademica c WHERE c.provincia = :provincia"),
    @NamedQuery(name = "CFormacionAcademica.findByCiudad", query = "SELECT c FROM CFormacionAcademica c WHERE c.ciudad = :ciudad"),
    @NamedQuery(name = "CFormacionAcademica.findByFechaInicio", query = "SELECT c FROM CFormacionAcademica c WHERE c.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "CFormacionAcademica.findByFechaFinal", query = "SELECT c FROM CFormacionAcademica c WHERE c.fechaFinal = :fechaFinal"),
    @NamedQuery(name = "CFormacionAcademica.findByIdFormacion", query = "SELECT c FROM CFormacionAcademica c WHERE c.idFormacion = :idFormacion")})
public class CFormacionAcademica implements Serializable, Comparable<CFormacionAcademica> {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Titulo_Obtenido")
    private String tituloObtenido;
    @Lob
    @Size(max = 65535)
    @Column(name = "Tipo_Formacion")
    private String tipoFormacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Institucion")
    private String institucion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Pais")
    private String pais;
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
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Final")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    @Lob
    @Size(max = 65535)
    @Column(name = "Tesis")
    private String tesis;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Formacion")
    private Integer idFormacion;
    @JoinColumn(name = "Id_UsuarioFA", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioFA;

    public CFormacionAcademica() {
    }

    public CFormacionAcademica(Integer idFormacion) {
        this.idFormacion = idFormacion;
    }

    public CFormacionAcademica(Integer idFormacion, String tituloObtenido, String institucion, String pais, String provincia, String ciudad, Date fechaInicio, Date fechaFinal) {
        this.idFormacion = idFormacion;
        this.tituloObtenido = tituloObtenido;
        this.institucion = institucion;
        this.pais = pais;
        this.provincia = provincia;
        this.ciudad = ciudad;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
    }

    public String getTituloObtenido() {
        return tituloObtenido;
    }

    public void setTituloObtenido(String tituloObtenido) {
        this.tituloObtenido = tituloObtenido;
    }

    public String getTipoFormacion() {
        return tipoFormacion;
    }

    public void setTipoFormacion(String tipoFormacion) {
        this.tipoFormacion = tipoFormacion;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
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

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getTesis() {
        return tesis;
    }

    public void setTesis(String tesis) {
        this.tesis = tesis;
    }

    public Integer getIdFormacion() {
        return idFormacion;
    }

    public void setIdFormacion(Integer idFormacion) {
        this.idFormacion = idFormacion;
    }

    public CUsuario getIdUsuarioFA() {
        return idUsuarioFA;
    }

    public void setIdUsuarioFA(CUsuario idUsuarioFA) {
        this.idUsuarioFA = idUsuarioFA;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFormacion != null ? idFormacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CFormacionAcademica)) {
            return false;
        }
        CFormacionAcademica other = (CFormacionAcademica) object;
        if ((this.idFormacion == null && other.idFormacion != null) || (this.idFormacion != null && !this.idFormacion.equals(other.idFormacion))) {
            return false;
        }
        return true;
    }

    @Override
    public int compareTo(CFormacionAcademica t) {
        if(t.getFechaFinal().before(fechaFinal)){
            return -1;
        } else if(t.getFechaFinal().before(fechaFinal)){
            return 0;
        } else {
            return 1;
        }
    }    
}
