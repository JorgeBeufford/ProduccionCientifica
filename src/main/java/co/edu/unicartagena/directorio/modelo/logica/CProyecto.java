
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
@Table(name = "t_proyecto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CProyecto.findAll", query = "SELECT c FROM CProyecto c"),
    @NamedQuery(name = "CProyecto.findByTitulo", query = "SELECT c FROM CProyecto c WHERE c.titulo = :titulo"),
    @NamedQuery(name = "CProyecto.findByTipo", query = "SELECT c FROM CProyecto c WHERE c.tipo = :tipo"),
    @NamedQuery(name = "CProyecto.findByFechaInicio", query = "SELECT c FROM CProyecto c WHERE c.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "CProyecto.findByFechaFinal", query = "SELECT c FROM CProyecto c WHERE c.fechaFinal = :fechaFinal"),
    @NamedQuery(name = "CProyecto.findByParticipacion", query = "SELECT c FROM CProyecto c WHERE c.participacion = :participacion"),
    @NamedQuery(name = "CProyecto.findByFinanciado", query = "SELECT c FROM CProyecto c WHERE c.financiado = :financiado"),
    @NamedQuery(name = "CProyecto.findByFuenteFinanciacion", query = "SELECT c FROM CProyecto c WHERE c.fuenteFinanciacion = :fuenteFinanciacion"),
    @NamedQuery(name = "CProyecto.findByParticipacionInstitucion", query = "SELECT c FROM CProyecto c WHERE c.participacionInstitucion = :participacionInstitucion"),
    @NamedQuery(name = "CProyecto.findByInstitucion", query = "SELECT c FROM CProyecto c WHERE c.institucion = :institucion"),
    @NamedQuery(name = "CProyecto.findByNumeroCC", query = "SELECT c FROM CProyecto c WHERE c.numeroCC = :numeroCC"),
    @NamedQuery(name = "CProyecto.findByIdProyecto", query = "SELECT c FROM CProyecto c WHERE c.idProyecto = :idProyecto")})
public class CProyecto implements Serializable, Comparable<CProyecto> {
    @Size(max = 50)
    @Column(name = "Coautores_Ext")
    private String coautoresExt;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProyectoGPr")
    private List<CuGrupoProyecto> cuGrupoProyectoList;
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Titulo")
    private String titulo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Tipo")
    private String tipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "Fecha_Final")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Participacion")
    private String participacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Financiado")
    private boolean financiado;
    @Size(min = 1, max = 50)
    @Column(name = "Fuente_Financiacion")
    private String fuenteFinanciacion;
    @Size(max = 15)
    @Column(name = "Participacion_Institucion")
    private String participacionInstitucion;
    @Size(max = 200)
    @Column(name = "Institucion")
    private String institucion;
    @Size(max = 50)
    @Column(name = "Numero_CC")
    private String numeroCC;
    @Lob
    @Size(max = 65535)
    @Column(name = "OtraInstitucion")
    private String otraInstitucion;
    @Lob
    @Size(max = 65535)
    @Column(name = "Resumen")
    private String resumen;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Palabras_Clave")
    private String palabrasClave;
    @Lob
    @Size(max = 65535)
    @Column(name = "Coautores")
    private String coautores;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Proyecto")
    private Integer idProyecto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProyectoUPr")
    private List<CuUsuarioProyecto> cuUsuarioProyectoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProyectoPrE")
    private List<CuProyectoEspecialidad> cuProyectoEspecialidadList;

    public CProyecto() {
    }

    public CProyecto(Integer idProyecto) {
        this.idProyecto = idProyecto;
    }

    public CProyecto(Integer idProyecto, CProyecto proyecto) {
        this.idProyecto = idProyecto;
        this.titulo = proyecto.titulo;
        this.tipo = proyecto.tipo;
        this.fechaInicio = proyecto.fechaInicio;
        this.fechaFinal = proyecto.fechaFinal;
        this.participacion = proyecto.participacion;
        this.financiado = proyecto.financiado;
        this.fuenteFinanciacion = proyecto.fuenteFinanciacion;
        this.participacionInstitucion = proyecto.participacionInstitucion;
        this.institucion = proyecto.institucion;
        this.numeroCC = proyecto.numeroCC;
        this.otraInstitucion = proyecto.otraInstitucion;
        this.resumen = proyecto.resumen;
        this.palabrasClave = proyecto.palabrasClave;
        this.coautores = proyecto.coautores;
        this.coautoresExt = proyecto.coautoresExt;
    }    
    
    public CProyecto(Integer idProyecto, String titulo, String tipo, Date fechaInicio, String participacion, boolean financiado, String palabrasClave) {
        this.idProyecto = idProyecto;
        this.titulo = titulo;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.participacion = participacion;
        this.financiado = financiado;
        this.palabrasClave = palabrasClave;
    }

    public String informacionReporte() {
        String informacion = "";
        if (!this.resumen.equals("")) {
            informacion += "<b>Resumen: </b>" + this.resumen + "<br/>";
        }

        informacion += "<b>Palabras clave: </b>" + this.palabrasClave + "<br/>";

        if (!this.cuProyectoEspecialidadList.isEmpty()) {
            informacion += "<b>Áreas de conocimiento: </b></br>";
            for (CuProyectoEspecialidad cuPublicacionEspecialidadList1 : this.cuProyectoEspecialidadList) {
                informacion += "<li>" + cuPublicacionEspecialidadList1.getIdEspecialidadPrE().getIdArea().getIdGranArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadPrE().getIdArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadPrE().getNombre() + "</li>";
            }
        }
        return informacion;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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

    public String getParticipacion() {
        return participacion;
    }

    public void setParticipacion(String participacion) {
        this.participacion = participacion;
    }

    public boolean getFinanciado() {
        return financiado;
    }

    public void setFinanciado(boolean financiado) {
        this.financiado = financiado;
    }

    public String getFuenteFinanciacion() {
        return fuenteFinanciacion;
    }

    public void setFuenteFinanciacion(String fuenteFinanciacion) {
        this.fuenteFinanciacion = fuenteFinanciacion;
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

    public String getNumeroCC() {
        return numeroCC;
    }

    public void setNumeroCC(String numeroCC) {
        this.numeroCC = numeroCC;
    }

    public String getOtraInstitucion() {
        return otraInstitucion;
    }

    public void setOtraInstitucion(String otraInstitucion) {
        this.otraInstitucion = otraInstitucion;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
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

    public Integer getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(Integer idProyecto) {
        this.idProyecto = idProyecto;
    }

    @XmlTransient
    public List<CuUsuarioProyecto> getCuUsuarioProyectoList() {
        return cuUsuarioProyectoList;
    }

    public void setCuUsuarioProyectoList(List<CuUsuarioProyecto> cuUsuarioProyectoList) {
        this.cuUsuarioProyectoList = cuUsuarioProyectoList;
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
        hash += (idProyecto != null ? idProyecto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CProyecto)) {
            return false;
        }
        CProyecto other = (CProyecto) object;
        if ((this.idProyecto == null && other.idProyecto != null) || (this.idProyecto != null && !this.idProyecto.equals(other.idProyecto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CProyecto[ idProyecto=" + idProyecto + " ]";
    }

    @XmlTransient
    public List<CuGrupoProyecto> getCuGrupoProyectoList() {
        return cuGrupoProyectoList;
    }

    public void setCuGrupoProyectoList(List<CuGrupoProyecto> cuGrupoProyectoList) {
        this.cuGrupoProyectoList = cuGrupoProyectoList;
    }

    @Override
    public int compareTo(CProyecto t) {
         if (t.getFechaInicio().before(fechaInicio)) {
            return -1;
        } else if (t.getFechaInicio().before(fechaInicio)) {
            return 0;
        } else {
            return 1;
        }
    }

    public String getCoautoresExt() {
        return coautoresExt;
    }

    public void setCoautoresExt(String coautoresExt) {
        this.coautoresExt = coautoresExt;
    }
    
}
