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
@Table(name = "t_contenido")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CContenido.findAll", query = "SELECT c FROM CContenido c"),
    @NamedQuery(name = "CContenido.findByTipoContenido", query = "SELECT c FROM CContenido c WHERE c.tipoContenido = :tipoContenido"),
    @NamedQuery(name = "CContenido.findByTipoProducto", query = "SELECT c FROM CContenido c WHERE c.tipoProducto = :tipoProducto"),
    @NamedQuery(name = "CContenido.findByNombre", query = "SELECT c FROM CContenido c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "CContenido.findByAmbito", query = "SELECT c FROM CContenido c WHERE c.ambito = :ambito"),
    @NamedQuery(name = "CContenido.findByFecha", query = "SELECT c FROM CContenido c WHERE c.fecha = :fecha"),
    @NamedQuery(name = "CContenido.findByMedio", query = "SELECT c FROM CContenido c WHERE c.medio = :medio"),
    @NamedQuery(name = "CContenido.findByInstitucion", query = "SELECT c FROM CContenido c WHERE c.institucion = :institucion"),
    @NamedQuery(name = "CContenido.findByLugar", query = "SELECT c FROM CContenido c WHERE c.lugar = :lugar"),
    @NamedQuery(name = "CContenido.findByLink", query = "SELECT c FROM CContenido c WHERE c.link = :link"),
    @NamedQuery(name = "CContenido.findByDuracion", query = "SELECT c FROM CContenido c WHERE c.duracion = :duracion"),
    @NamedQuery(name = "CContenido.findByEntidadEmisora", query = "SELECT c FROM CContenido c WHERE c.entidadEmisora = :entidadEmisora"),
    @NamedQuery(name = "CContenido.findByDoiId", query = "SELECT c FROM CContenido c WHERE c.doiId = :doiId"),
    @NamedQuery(name = "CContenido.findByIdContenido", query = "SELECT c FROM CContenido c WHERE c.idContenido = :idContenido")})
public class CContenido implements Serializable, Comparable<CContenido> {
    @Size(max = 50)
    @Column(name = "Coautores_Ext")
    private String coautoresExt;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idContenidoEC")
    private List<CuUsuarioContenido> cuUsuarioContenidoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idContenidoGC")
    private List<CuGrupoContenido> cuGrupoContenidoList;
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "Tipo_Contenido")
    private String tipoContenido;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Tipo_Producto")
    private String tipoProducto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Ambito")
    private String ambito;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Medio")
    private String medio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Institucion")
    private String institucion;
    @Size(max = 300)
    @Column(name = "Lugar")
    private String lugar;
    @Size(max = 500)
    @Column(name = "Link")
    private String link;
    @Column(name = "Duracion")
    private Integer duracion;
    @Size(max = 200)
    @Column(name = "Entidad_Emisora")
    private String entidadEmisora;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Palabras_Clave")
    private String palabrasClave;
    @Size(max = 20)
    @Column(name = "DOI_ID")
    private String doiId;
    @Lob
    @Size(max = 65535)
    @Column(name = "Coautores")
    private String coautores;
    @Column(name = "Resumen")
    private String resumen;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Contenido")
    private Integer idContenido;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idContenidoCE")
    private List<CuContenidoEspecialidad> cuContenidoEspecialidadList;

    public CContenido() {
    }

    public CContenido(Integer idContenido, CContenido contenido){
        this.idContenido = idContenido;
        this.tipoContenido = contenido.getTipoContenido();
        this.tipoProducto = contenido.getTipoProducto();
        this.nombre = contenido.getNombre();
        this.ambito = contenido.getAmbito();
        this.fecha = contenido.getFecha();
        this.medio = contenido.getMedio();
        this.institucion = contenido.getInstitucion();
        this.lugar = contenido.getLugar();
        this.link = contenido.getLink();
        this.duracion = contenido.getDuracion();
        this.entidadEmisora = contenido.getEntidadEmisora();
        this.doiId = contenido.getDoiId();
        this.palabrasClave = contenido.getPalabrasClave();
        this.resumen = contenido.getResumen();
        this.coautoresExt = contenido.coautoresExt;
    }
    
    public CContenido(Integer idContenido) {
        this.idContenido = idContenido;
    }

    public CContenido(Integer idContenido, String tipoContenido, String tipoProducto, String nombre, String ambito, Date fecha, String medio, String institucion, String palabrasClave) {
        this.idContenido = idContenido;
        this.tipoContenido = tipoContenido;
        this.tipoProducto = tipoProducto;
        this.nombre = nombre;
        this.ambito = ambito;
        this.fecha = fecha;
        this.medio = medio;
        this.institucion = institucion;
        this.palabrasClave = palabrasClave;
    }

    public String informacionReporte() {
        String informacion = "";
        if (!this.resumen.equals("")) {
            informacion += "<b>Resumen: </b>" + this.resumen + "<br/>";
        }

        informacion += "<b>Palabras clave: </b>" + this.palabrasClave + "<br/>";

        if (!this.cuContenidoEspecialidadList.isEmpty()) {
            informacion += "<b>Áreas de conocimiento: </b></br>";
            for (CuContenidoEspecialidad cuPublicacionEspecialidadList1 : this.cuContenidoEspecialidadList) {
                informacion += "<li>" + cuPublicacionEspecialidadList1.getIdEspecialidadCE().getIdArea().getIdGranArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadCE().getIdArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadCE().getNombre() + "</li>";
            }
        }
        return informacion;
    }
    
    public String getTipoContenido() {
        return tipoContenido;
    }

    public void setTipoContenido(String tipoContenido) {
        this.tipoContenido = tipoContenido;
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

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getMedio() {
        return medio;
    }

    public void setMedio(String medio) {
        this.medio = medio;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public String getEntidadEmisora() {
        return entidadEmisora;
    }

    public void setEntidadEmisora(String entidadEmisora) {
        this.entidadEmisora = entidadEmisora;
    }

    public String getPalabrasClave() {
        return palabrasClave;
    }

    public void setPalabrasClave(String palabrasClave) {
        this.palabrasClave = palabrasClave;
    }

    public String getDoiId() {
        return doiId;
    }

    public void setDoiId(String doiId) {
        this.doiId = doiId;
    }

    public String getCoautores() {
        return coautores;
    }

    public void setCoautores(String coautores) {
        this.coautores = coautores;
    }

    public Integer getIdContenido() {
        return idContenido;
    }

    public void setIdContenido(Integer idContenido) {
        this.idContenido = idContenido;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    @XmlTransient
    public List<CuContenidoEspecialidad> getCuContenidoEspecialidadList() {
        return cuContenidoEspecialidadList;
    }

    public void setCuContenidoEspecialidadList(List<CuContenidoEspecialidad> cuContenidoEspecialidadList) {
        this.cuContenidoEspecialidadList = cuContenidoEspecialidadList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContenido != null ? idContenido.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CContenido)) {
            return false;
        }
        CContenido other = (CContenido) object;
        if ((this.idContenido == null && other.idContenido != null) || (this.idContenido != null && !this.idContenido.equals(other.idContenido))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CContenido[ idContenido=" + idContenido + " ]";
    }
    
    @Override
    public int compareTo(CContenido t) {
        if(t.getFecha().before(fecha)){
            return -1;
        } else if(t.getFecha().before(fecha)){
            return 0;
        } else {
            return 1;
        }
    }

    @XmlTransient
    public List<CuUsuarioContenido> getCuUsuarioContenidoList() {
        return cuUsuarioContenidoList;
    }

    public void setCuUsuarioContenidoList(List<CuUsuarioContenido> cuUsuarioContenidoList) {
        this.cuUsuarioContenidoList = cuUsuarioContenidoList;
    }

    @XmlTransient
    public List<CuGrupoContenido> getCuGrupoContenidoList() {
        return cuGrupoContenidoList;
    }

    public void setCuGrupoContenidoList(List<CuGrupoContenido> cuGrupoContenidoList) {
        this.cuGrupoContenidoList = cuGrupoContenidoList;
    }

    public String getCoautoresExt() {
        return coautoresExt;
    }

    public void setCoautoresExt(String coautoresExt) {
        this.coautoresExt = coautoresExt;
    }

}
