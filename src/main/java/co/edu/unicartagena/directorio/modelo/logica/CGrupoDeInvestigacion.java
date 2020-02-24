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
import javax.persistence.Lob;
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
@Table(name = "t_grupo_de_investigacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CGrupoDeInvestigacion.findAll", query = "SELECT c FROM CGrupoDeInvestigacion c"),
    @NamedQuery(name = "CGrupoDeInvestigacion.findByCodigo", query = "SELECT c FROM CGrupoDeInvestigacion c WHERE c.codigo = :codigo"),
    @NamedQuery(name = "CGrupoDeInvestigacion.findByClasificacion", query = "SELECT c FROM CGrupoDeInvestigacion c WHERE c.clasificacion = :clasificacion"),
    @NamedQuery(name = "CGrupoDeInvestigacion.findByFoto", query = "SELECT c FROM CGrupoDeInvestigacion c WHERE c.foto = :foto"),
    @NamedQuery(name = "CGrupoDeInvestigacion.findByGrupLAC", query = "SELECT c FROM CGrupoDeInvestigacion c WHERE c.grupLAC = :grupLAC")})
public class CGrupoDeInvestigacion implements Serializable, Comparable<CGrupoDeInvestigacion> {
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoEG")
    private List<CuEcGi> cuEcGiList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoTG")
    private List<CuTutoriaGrupo> cuTutoriaGrupoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoGPr")
    private List<CuGrupoProyecto> cuGrupoProyectoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoGC")
    private List<CuGrupoContenido> cuGrupoContenidoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoGIA")
    private List<CuGrupoIa> cuGrupoIaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoGPA")
    private List<CuGrupoPatente> cuGrupoPatenteList;
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Nombre")
    private String nombre;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Codigo")
    private String codigo;
    @Lob
    @Size(max = 65535)
    @Column(name = "Presentacion")
    private String presentacion;
    @Lob
    @Size(max = 65535)
    @Column(name = "Descripcion")
    private String descripcion;
    @Size(max = 20)
    @Column(name = "Clasificacion")
    private String clasificacion;
    @Size(max = 500)
    @Column(name = "Foto")
    private String foto;
    @Size(max = 500)
    @Column(name = "GrupLAC")
    private String grupLAC;
    @JoinColumn(name = "Id_GrupoPrograma", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CPrograma idGrupoPrograma;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoGP")
    private List<CuGrupoPublicacion> cuGrupoPublicacionList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codigoGI")
    private List<CuUsuarioGi> cuUsuarioGiList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codigoGL")
    private List<CuGrupoLinea> cuGrupoLineaList;

    public CGrupoDeInvestigacion() {
    }

    public CGrupoDeInvestigacion(String codigo) {
        this.codigo = codigo;
    }

    public CGrupoDeInvestigacion(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getGrupLAC() {
        return grupLAC;
    }

    public void setGrupLAC(String grupLAC) {
        this.grupLAC = grupLAC;
    }

    public CPrograma getIdGrupoPrograma() {
        return idGrupoPrograma;
    }

    public void setIdGrupoPrograma(CPrograma idGrupoPrograma) {
        this.idGrupoPrograma = idGrupoPrograma;
    }

    @XmlTransient
    public List<CuGrupoPublicacion> getCuGrupoPublicacionList() {
        return cuGrupoPublicacionList;
    }

    public void setCuGrupoPublicacionList(List<CuGrupoPublicacion> cuGrupoPublicacionList) {
        this.cuGrupoPublicacionList = cuGrupoPublicacionList;
    }

    @XmlTransient
    public List<CuUsuarioGi> getCuUsuarioGiList() {
        return cuUsuarioGiList;
    }

    public void setCuUsuarioGiList(List<CuUsuarioGi> cuUsuarioGiList) {
        this.cuUsuarioGiList = cuUsuarioGiList;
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
        hash += (codigo != null ? codigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CGrupoDeInvestigacion)) {
            return false;
        }
        CGrupoDeInvestigacion other = (CGrupoDeInvestigacion) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion[ codigo=" + codigo + " ]";
    }

    @Override
    public int compareTo(CGrupoDeInvestigacion t) {
        if (t.getNombre().compareTo(nombre) > 0) {
            return -1;
        } else if (t.getNombre().compareTo(nombre) > 0) {
            return 0;
        } else {
            return 1;
        }
    }

    @XmlTransient
    public List<CuGrupoIa> getCuGrupoIaList() {
        return cuGrupoIaList;
    }

    public void setCuGrupoIaList(List<CuGrupoIa> cuGrupoIaList) {
        this.cuGrupoIaList = cuGrupoIaList;
    }

    @XmlTransient
    public List<CuGrupoPatente> getCuGrupoPatenteList() {
        return cuGrupoPatenteList;
    }

    public void setCuGrupoPatenteList(List<CuGrupoPatente> cuGrupoPatenteList) {
        this.cuGrupoPatenteList = cuGrupoPatenteList;
    }

    @XmlTransient
    public List<CuGrupoProyecto> getCuGrupoProyectoList() {
        return cuGrupoProyectoList;
    }

    public void setCuGrupoProyectoList(List<CuGrupoProyecto> cuGrupoProyectoList) {
        this.cuGrupoProyectoList = cuGrupoProyectoList;
    }

    @XmlTransient
    public List<CuGrupoContenido> getCuGrupoContenidoList() {
        return cuGrupoContenidoList;
    }

    public void setCuGrupoContenidoList(List<CuGrupoContenido> cuGrupoContenidoList) {
        this.cuGrupoContenidoList = cuGrupoContenidoList;
    }

    @XmlTransient
    public List<CuTutoriaGrupo> getCuTutoriaGrupoList() {
        return cuTutoriaGrupoList;
    }

    public void setCuTutoriaGrupoList(List<CuTutoriaGrupo> cuTutoriaGrupoList) {
        this.cuTutoriaGrupoList = cuTutoriaGrupoList;
    }

    @XmlTransient
    public List<CuEcGi> getCuEcGiList() {
        return cuEcGiList;
    }

    public void setCuEcGiList(List<CuEcGi> cuEcGiList) {
        this.cuEcGiList = cuEcGiList;
    }
    
}
