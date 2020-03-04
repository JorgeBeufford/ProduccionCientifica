/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import java.util.Calendar;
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
@Table(name = "t_patente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CPatente.findAll", query = "SELECT c FROM CPatente c"),
    @NamedQuery(name = "CPatente.findByNumPatente", query = "SELECT c FROM CPatente c WHERE c.numPatente = :numPatente"),
    @NamedQuery(name = "CPatente.findByTipoPatente", query = "SELECT c FROM CPatente c WHERE c.tipoPatente = :tipoPatente"),
    @NamedQuery(name = "CPatente.findByPais", query = "SELECT c FROM CPatente c WHERE c.pais = :pais"),
    @NamedQuery(name = "CPatente.findByViaSolicitud", query = "SELECT c FROM CPatente c WHERE c.viaSolicitud = :viaSolicitud"),
    @NamedQuery(name = "CPatente.findByFechaSolicitud", query = "SELECT c FROM CPatente c WHERE c.fechaSolicitud = :fechaSolicitud"),
    @NamedQuery(name = "CPatente.findByFechaExamen", query = "SELECT c FROM CPatente c WHERE c.fechaExamen = :fechaExamen"),
    @NamedQuery(name = "CPatente.findByFechaObtencion", query = "SELECT c FROM CPatente c WHERE c.fechaObtencion = :fechaObtencion")})
public class CPatente implements Serializable {
    @Size(max = 50)
    @Column(name = "Coautores_Ext")
    private String coautoresExt;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPatenteGPA")
    private List<CuGrupoPatente> cuGrupoPatenteList;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "NumPatente")
    private String numPatente;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Titulo")
    private String titulo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "TipoPatente")
    private String tipoPatente;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 70)
    @Column(name = "Pais")
    private String pais;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "ViaSolicitud")
    private String viaSolicitud;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FechaSolicitud")
    @Temporal(TemporalType.DATE)
    private Date fechaSolicitud;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FechaExamen")
    @Temporal(TemporalType.DATE)
    private Date fechaExamen;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FechaObtencion")
    @Temporal(TemporalType.DATE)
    private Date fechaObtencion;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Institucion")
    private String institucion;            
    @Column(name = "Gaceta")
    private String gaceta;
    @Column(name ="Inventores")
    private String inventores;
    @Column(name = "Palabras_Clave")
    private String palabrasClave;
    @Column(name = "Descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPatentePU")
    private List<CuUsuarioPatente> cuUsuarioPatenteList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPatenteEP")
    private List<CuPatenteEspecialidad> cuPatenteEspecialidadList;

    public String APA(){
        Calendar fecha = Calendar.getInstance();
        fecha.setTime(this.fechaSolicitud);
        return this.inventores + "(" + fecha.get(Calendar.YEAR) + "). Patente N°." + this.numPatente + ". " + this.pais 
                + ". " + this.institucion + ".";
    }
    
    public CPatente() {
    }

    public CPatente(String numPatente) {
        this.numPatente = numPatente;
    }

    public CPatente(String numPatente, String titulo, String tipoPatente, String pais, String viaSolicitud, Date fechaSolicitud, Date fechaExamen, Date fechaObtencion, String institucion, String gaceta, String coautorExt) {
        this.numPatente = numPatente;
        this.titulo = titulo;
        this.tipoPatente = tipoPatente;
        this.pais = pais;
        this.viaSolicitud = viaSolicitud;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaExamen = fechaExamen;
        this.fechaObtencion = fechaObtencion;
        this.institucion = institucion;
        this.gaceta = gaceta;
        this.coautoresExt = coautorExt;
    }

    public String getNumPatente() {
        return numPatente;
    }

    public void setNumPatente(String numPatente) {
        this.numPatente = numPatente;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTipoPatente() {
        return tipoPatente;
    }

    public void setTipoPatente(String tipoPatente) {
        this.tipoPatente = tipoPatente;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getViaSolicitud() {
        return viaSolicitud;
    }

    public void setViaSolicitud(String viaSolicitud) {
        this.viaSolicitud = viaSolicitud;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Date getFechaExamen() {
        return fechaExamen;
    }

    public void setFechaExamen(Date fechaExamen) {
        this.fechaExamen = fechaExamen;
    }

    public Date getFechaObtencion() {
        return fechaObtencion;
    }

    public void setFechaObtencion(Date fechaObtencion) {
        this.fechaObtencion = fechaObtencion;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getGaceta() {
        return gaceta;
    }

    public void setGaceta(String gaceta) {
        this.gaceta = gaceta;
    }

    public String getInventores() {
        return inventores;
    }

    public void setInventores(String inventores) {
        this.inventores = inventores;
    }

    public String getPalabrasClave() {
        return palabrasClave;
    }

    public void setPalabrasClave(String palabrasClave) {
        this.palabrasClave = palabrasClave;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public List<CuUsuarioPatente> getCuUsuarioPatenteList() {
        return cuUsuarioPatenteList;
    }

    public void setCuUsuarioPatenteList(List<CuUsuarioPatente> cuUsuarioPatenteList) {
        this.cuUsuarioPatenteList = cuUsuarioPatenteList;
    }

    @XmlTransient
    public List<CuPatenteEspecialidad> getCuPatenteEspecialidadList() {
        return cuPatenteEspecialidadList;
    }

    public void setCuPatenteEspecialidadList(List<CuPatenteEspecialidad> cuPatenteEspecialidadList) {
        this.cuPatenteEspecialidadList = cuPatenteEspecialidadList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPatente != null ? numPatente.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CPatente)) {
            return false;
        }
        CPatente other = (CPatente) object;
        if ((this.numPatente == null && other.numPatente != null) || (this.numPatente != null && !this.numPatente.equals(other.numPatente))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CPatente[ numPatente=" + numPatente + " ]";
    }

    @XmlTransient
    public List<CuGrupoPatente> getCuGrupoPatenteList() {
        return cuGrupoPatenteList;
    }

    public void setCuGrupoPatenteList(List<CuGrupoPatente> cuGrupoPatenteList) {
        this.cuGrupoPatenteList = cuGrupoPatenteList;
    }

    public String getCoautoresExt() {
        return coautoresExt;
    }

    public void setCoautoresExt(String coautoresExt) {
        this.coautoresExt = coautoresExt;
    }
    
}
