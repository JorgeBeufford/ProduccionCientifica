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
@Table(name = "t_investigacion_animal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CInvestigacionAnimal.findAll", query = "SELECT c FROM CInvestigacionAnimal c"),
    @NamedQuery(name = "CInvestigacionAnimal.findByIdIA", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.idIA = :idIA"),
    @NamedQuery(name = "CInvestigacionAnimal.findByTipoIA", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.tipoIA = :tipoIA"),
    @NamedQuery(name = "CInvestigacionAnimal.findByNombre", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "CInvestigacionAnimal.findByAnio", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.anio = :anio"),
    @NamedQuery(name = "CInvestigacionAnimal.findByTipoCiclo", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.tipoCiclo = :tipoCiclo"),
    @NamedQuery(name = "CInvestigacionAnimal.findByCiudad", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.ciudad = :ciudad"),
    @NamedQuery(name = "CInvestigacionAnimal.findByEstadoSolicitud", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.estadoSolicitud = :estadoSolicitud"),
    @NamedQuery(name = "CInvestigacionAnimal.findByInstitucion", query = "SELECT c FROM CInvestigacionAnimal c WHERE c.institucion = :institucion")})
public class CInvestigacionAnimal implements Serializable {
    @Size(max = 50)
    @Column(name = "Coautores_Ext")
    private String coautoresExt;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_IA")
    private Integer idIA;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "TipoIA")
    private String tipoIA;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 500)
    @Column(name = "Nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Anio")
    @Temporal(TemporalType.DATE)
    private Date anio;
    @Size(max = 10)
    @Column(name = "TipoCiclo")
    private String tipoCiclo;
    @Size(max = 200)
    @Column(name = "Ciudad")
    private String ciudad;
    @Size(max = 50)
    @Column(name = "EstadoSolicitud")
    private String estadoSolicitud;
    @Size(max = 200)
    @Column(name = "Institucion")
    private String institucion;
    @Lob
    @Size(max = 65535)
    @Column(name = "Link")
    private String link;
    @Lob
    @Size(max = 65535)
    @Column(name = "ActoAdministrativo")
    private String actoAdministrativo;
    @Column(name = "Coautores")
    String coautores;
    @Column(name = "Palabras_Clave")
    private String palabrasClave;
    @Column(name = "Resumen")
    private String resumen;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idInvestigacionUIA")
    private List<CuUsuarioIa> cuUsuarioIaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idInvestigacionGIA")
    private List<CuGrupoIa> cuGrupoIaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idInvestigacionIAE")
    private List<CuIaEspecialidad> cuIaEspecialidadList;

    public CInvestigacionAnimal() {
    }

    public CInvestigacionAnimal(Integer idIA, CInvestigacionAnimal cInvestigacionAnimal) {
        this.idIA = idIA;
        this.tipoIA = cInvestigacionAnimal.tipoIA;
        this.nombre = cInvestigacionAnimal.nombre;
        this.anio = cInvestigacionAnimal.anio;
        this.tipoCiclo = cInvestigacionAnimal.tipoCiclo;
        this.actoAdministrativo = cInvestigacionAnimal.actoAdministrativo;
        this.ciudad = cInvestigacionAnimal.ciudad;
        this.coautores = cInvestigacionAnimal.coautores;
        this.estadoSolicitud = cInvestigacionAnimal.estadoSolicitud;
        this.institucion = cInvestigacionAnimal.institucion;
        this.link = cInvestigacionAnimal.link;
        this.palabrasClave = cInvestigacionAnimal.palabrasClave;
        this.resumen = cInvestigacionAnimal.resumen;
        this.coautoresExt = cInvestigacionAnimal.coautoresExt;
    }

    public CInvestigacionAnimal(Integer idIA) {
        this.idIA = idIA;
    }

    public CInvestigacionAnimal(Integer idIA, String tipoIA, String nombre, Date anio) {
        this.idIA = idIA;
        this.tipoIA = tipoIA;
        this.nombre = nombre;
        this.anio = anio;
    }

    public Integer getIdIA() {
        return idIA;
    }

    public void setIdIA(Integer idIA) {
        this.idIA = idIA;
    }

    public String getTipoIA() {
        return tipoIA;
    }

    public void setTipoIA(String tipoIA) {
        this.tipoIA = tipoIA;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getAnio() {
        return anio;
    }

    public void setAnio(Date anio) {
        this.anio = anio;
    }

    public String getTipoCiclo() {
        return tipoCiclo;
    }

    public void setTipoCiclo(String tipoCiclo) {
        this.tipoCiclo = tipoCiclo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getActoAdministrativo() {
        return actoAdministrativo;
    }

    public void setActoAdministrativo(String actoAdministrativo) {
        this.actoAdministrativo = actoAdministrativo;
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
    public List<CuUsuarioIa> getCuUsuarioIaList() {
        return cuUsuarioIaList;
    }

    public void setCuUsuarioIaList(List<CuUsuarioIa> cuUsuarioIaList) {
        this.cuUsuarioIaList = cuUsuarioIaList;
    }

    @XmlTransient
    public List<CuGrupoIa> getCuGrupoIaList() {
        return cuGrupoIaList;
    }

    public void setCuGrupoIaList(List<CuGrupoIa> cuGrupoIaList) {
        this.cuGrupoIaList = cuGrupoIaList;
    }

    @XmlTransient
    public List<CuIaEspecialidad> getCuIaEspecialidadList() {
        return cuIaEspecialidadList;
    }

    public void setCuIaEspecialidadList(List<CuIaEspecialidad> cuIaEspecialidadList) {
        this.cuIaEspecialidadList = cuIaEspecialidadList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idIA != null ? idIA.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CInvestigacionAnimal)) {
            return false;
        }
        CInvestigacionAnimal other = (CInvestigacionAnimal) object;
        if ((this.idIA == null && other.idIA != null) || (this.idIA != null && !this.idIA.equals(other.idIA))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CInvestigacionAnimal[ idIA=" + idIA + " ]";
    }

    public String getCoautoresExt() {
        return coautoresExt;
    }

    public void setCoautoresExt(String coautoresExt) {
        this.coautoresExt = coautoresExt;
    }
    
}
