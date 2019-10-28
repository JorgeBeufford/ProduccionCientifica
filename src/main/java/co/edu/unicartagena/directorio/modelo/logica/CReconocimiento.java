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
@Table(name = "t_reconocimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CReconocimiento.findAll", query = "SELECT c FROM CReconocimiento c"),
    @NamedQuery(name = "CReconocimiento.findByOtorgadoInstitucion", query = "SELECT c FROM CReconocimiento c WHERE c.otorgadoInstitucion = :otorgadoInstitucion"),
    @NamedQuery(name = "CReconocimiento.findByTipo", query = "SELECT c FROM CReconocimiento c WHERE c.tipo = :tipo"),
    @NamedQuery(name = "CReconocimiento.findByAmbito", query = "SELECT c FROM CReconocimiento c WHERE c.ambito = :ambito"),
    @NamedQuery(name = "CReconocimiento.findByFecha", query = "SELECT c FROM CReconocimiento c WHERE c.fecha = :fecha"),
    @NamedQuery(name = "CReconocimiento.findByIdReconocimiento", query = "SELECT c FROM CReconocimiento c WHERE c.idReconocimiento = :idReconocimiento")})
public class CReconocimiento implements Serializable, Comparable<CReconocimiento> {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Institucion")
    private String institucion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Otorgado_Institucion")
    private int otorgadoInstitucion;
    @Size(max = 70)
    @Column(name = "Tipo")
    private String tipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Ambito")
    private String ambito;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Reconocimiento")
    private Integer idReconocimiento;
    @JoinColumn(name = "Id_UsuarioR", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioR;

    public CReconocimiento() {
    }

    public CReconocimiento(Integer idReconocimiento) {
        this.idReconocimiento = idReconocimiento;
    }

    public CReconocimiento(Integer idReconocimiento, String nombre, String institucion, int otorgadoInstitucion, String ambito, Date fecha) {
        this.idReconocimiento = idReconocimiento;
        this.nombre = nombre;
        this.institucion = institucion;
        this.otorgadoInstitucion = otorgadoInstitucion;
        this.ambito = ambito;
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public int getOtorgadoInstitucion() {
        return otorgadoInstitucion;
    }

    public void setOtorgadoInstitucion(int otorgadoInstitucion) {
        this.otorgadoInstitucion = otorgadoInstitucion;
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

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Integer getIdReconocimiento() {
        return idReconocimiento;
    }

    public void setIdReconocimiento(Integer idReconocimiento) {
        this.idReconocimiento = idReconocimiento;
    }

    public CUsuario getIdUsuarioR() {
        return idUsuarioR;
    }

    public void setIdUsuarioR(CUsuario idUsuarioR) {
        this.idUsuarioR = idUsuarioR;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idReconocimiento != null ? idReconocimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CReconocimiento)) {
            return false;
        }
        CReconocimiento other = (CReconocimiento) object;
        if ((this.idReconocimiento == null && other.idReconocimiento != null) || (this.idReconocimiento != null && !this.idReconocimiento.equals(other.idReconocimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CReconocimiento[ idReconocimiento=" + idReconocimiento + " ]";
    }
    
    @Override
    public int compareTo(CReconocimiento t) {
        if(t.getFecha().before(fecha)){
            return -1;
        } else if(t.getFecha().before(fecha)){
            return 0;
        } else {
            return 1;
        }
    }    

}
