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
import javax.persistence.Lob;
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
@Table(name = "t_tutoria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CTutoria.findAll", query = "SELECT c FROM CTutoria c"),
    @NamedQuery(name = "CTutoria.findByIdTutoria", query = "SELECT c FROM CTutoria c WHERE c.idTutoria = :idTutoria"),
    @NamedQuery(name = "CTutoria.findByTipoProducto", query = "SELECT c FROM CTutoria c WHERE c.tipoProducto = :tipoProducto"),
    @NamedQuery(name = "CTutoria.findByFechaInicio", query = "SELECT c FROM CTutoria c WHERE c.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "CTutoria.findByFechaFinalizacion", query = "SELECT c FROM CTutoria c WHERE c.fechaFinalizacion = :fechaFinalizacion"),
    @NamedQuery(name = "CTutoria.findByTipoOrientacion", query = "SELECT c FROM CTutoria c WHERE c.tipoOrientacion = :tipoOrientacion"),
    @NamedQuery(name = "CTutoria.findByNumpag", query = "SELECT c FROM CTutoria c WHERE c.numpag = :numpag"),
    @NamedQuery(name = "CTutoria.findByEstado", query = "SELECT c FROM CTutoria c WHERE c.estado = :estado")})
public class CTutoria implements Serializable {
    @Size(max = 50)
    @Column(name = "Coautores_Ext")
    private String coautoresExt;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTutoriaTG")
    private List<CuTutoriaGrupo> cuTutoriaGrupoList;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Tutoria")
    private Integer idTutoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Tipo_Producto")
    private String tipoProducto;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Finalizacion")
    @Temporal(TemporalType.DATE)
    private Date fechaFinalizacion;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Nombre_Estudiante")
    private String nombreEstudiante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Tipo_Orientacion")
    private String tipoOrientacion;
    @Column(name = "Num_pag")
    private Integer numpag;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Institucion")
    private String institucion;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Programa")
    private String programa;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Estado")
    private String estado;
    @Lob
    @Size(max = 65535)
    @Column(name = "Coautores")
    private String coautores;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Palabras_Clave")
    private String palabrasClave;
    @Lob
    @Size(max = 65535)
    @Column(name = "Resumen")
    private String resumen;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTutoriaUT")
    private List<CuUsuarioTutoria> cuUsuarioTutoriaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTutoriaTE")
    private List<CuTutoriaEspecialidad> cuTutoriaEspecialidadList;

    public CTutoria() {
    }

    public CTutoria(Integer idTutoria) {
        this.idTutoria = idTutoria;
    }

    public CTutoria(Integer idTutoria, CTutoria tutoria) {
        this.idTutoria = idTutoria;
        this.tipoProducto = tutoria.tipoProducto;
        this.nombre = tutoria.nombre;
        this.fechaInicio = tutoria.fechaInicio;
        this.fechaFinalizacion = tutoria.fechaFinalizacion;
        this.nombreEstudiante = tutoria.nombreEstudiante;
        this.tipoOrientacion = tutoria.tipoOrientacion;
        this.institucion = tutoria.institucion;
        this.programa = tutoria.programa;
        this.estado = tutoria.estado;
        this.palabrasClave = tutoria.palabrasClave;
        this.coautores = tutoria.coautores;
        this.resumen = tutoria.resumen;
        this.coautoresExt = tutoria.coautoresExt;
    }
    
    public CTutoria(Integer idTutoria, String tipoProducto, String nombre, Date fechaInicio, Date fechaFinalizacion, String nombreEstudiante, String tipoOrientacion, String institucion, String programa, String estado, String palabrasClave) {
        this.idTutoria = idTutoria;
        this.tipoProducto = tipoProducto;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFinalizacion = fechaFinalizacion;
        this.nombreEstudiante = nombreEstudiante;
        this.tipoOrientacion = tipoOrientacion;
        this.institucion = institucion;
        this.programa = programa;
        this.estado = estado;
        this.palabrasClave = palabrasClave;
    }

    public String informacionReporte() {
        String informacion = "";
        if (!this.resumen.equals("")) {
            informacion += "<b>Resumen: </b>" + this.resumen + "<br/>";
        }

        informacion += "<b>Palabras clave: </b>" + this.palabrasClave + "<br/>";

        if (!this.cuTutoriaEspecialidadList.isEmpty()) {
            informacion += "<b>Áreas de conocimiento: </b></br>";
            for (CuTutoriaEspecialidad cuPublicacionEspecialidadList1 : this.cuTutoriaEspecialidadList) {
                informacion += "<li>" + cuPublicacionEspecialidadList1.getIdEspecialidadTE().getIdArea().getIdGranArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadTE().getIdArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadTE().getNombre() + "</li>";
            }
        }
        return informacion;
    }
    
    public Integer getIdTutoria() {
        return idTutoria;
    }

    public void setIdTutoria(Integer idTutoria) {
        this.idTutoria = idTutoria;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(Date fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getTipoOrientacion() {
        return tipoOrientacion;
    }

    public void setTipoOrientacion(String tipoOrientacion) {
        this.tipoOrientacion = tipoOrientacion;
    }

    public Integer getNumpag() {
        return numpag;
    }

    public void setNumpag(Integer numpag) {
        this.numpag = numpag;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCoautores() {
        return coautores;
    }

    public void setCoautores(String coautores) {
        this.coautores = coautores;
    }

    public String getPalabrasClave() {
        return palabrasClave;
    }

    public void setPalabrasClave(String palabrasClave) {
        this.palabrasClave = palabrasClave;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    @XmlTransient
    public List<CuUsuarioTutoria> getCuUsuarioTutoriaList() {
        return cuUsuarioTutoriaList;
    }

    public void setCuUsuarioTutoriaList(List<CuUsuarioTutoria> cuUsuarioTutoriaList) {
        this.cuUsuarioTutoriaList = cuUsuarioTutoriaList;
    }

    @XmlTransient
    public List<CuTutoriaEspecialidad> getCuTutoriaEspecialidadList() {
        return cuTutoriaEspecialidadList;
    }

    public void setCuTutoriaEspecialidadList(List<CuTutoriaEspecialidad> cuTutoriaEspecialidadList) {
        this.cuTutoriaEspecialidadList = cuTutoriaEspecialidadList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTutoria != null ? idTutoria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CTutoria)) {
            return false;
        }
        CTutoria other = (CTutoria) object;
        if ((this.idTutoria == null && other.idTutoria != null) || (this.idTutoria != null && !this.idTutoria.equals(other.idTutoria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CTutoria[ idTutoria=" + idTutoria + " ]";
    }

    @XmlTransient
    public List<CuTutoriaGrupo> getCuTutoriaGrupoList() {
        return cuTutoriaGrupoList;
    }

    public void setCuTutoriaGrupoList(List<CuTutoriaGrupo> cuTutoriaGrupoList) {
        this.cuTutoriaGrupoList = cuTutoriaGrupoList;
    }

    public String getCoautoresExt() {
        return coautoresExt;
    }

    public void setCoautoresExt(String coautoresExt) {
        this.coautoresExt = coautoresExt;
    }
    
}
