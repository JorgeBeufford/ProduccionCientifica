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
@Table(name = "t_producto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CProducto.findAll", query = "SELECT c FROM CProducto c"),
    @NamedQuery(name = "CProducto.findByProducto", query = "SELECT c FROM CProducto c WHERE c.producto = :producto"),
    @NamedQuery(name = "CProducto.findByTitulo", query = "SELECT c FROM CProducto c WHERE c.titulo = :titulo"),
    @NamedQuery(name = "CProducto.findByTipo", query = "SELECT c FROM CProducto c WHERE c.tipo = :tipo"),
    @NamedQuery(name = "CProducto.findByFecha", query = "SELECT c FROM CProducto c WHERE c.fecha = :fecha"),
    @NamedQuery(name = "CProducto.findByIdioma", query = "SELECT c FROM CProducto c WHERE c.idioma = :idioma"),
    @NamedQuery(name = "CProducto.findByPais", query = "SELECT c FROM CProducto c WHERE c.pais = :pais"),
    @NamedQuery(name = "CProducto.findByLibro", query = "SELECT c FROM CProducto c WHERE c.libro = :libro"),
    @NamedQuery(name = "CProducto.findByIdProducto", query = "SELECT c FROM CProducto c WHERE c.idProducto = :idProducto")})
public class CProducto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Producto")
    private String producto;     
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Titulo")
    private String titulo;    
    @Size(min = 1, max = 100)
    @Column(name = "Tipo")
    private String tipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Size(max = 20)
    @Column(name = "Idioma")
    private String idioma;
    @Size(max = 50)
    @Column(name = "Pais")
    private String pais;
    @Size(max = 100)
    @Column(name = "Libro")
    private String libro;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Producto")
    private Integer idProducto;
    @JoinColumn(name = "Id_ECP", referencedColumnName = "Id_EC")
    @ManyToOne(optional = false)
    private CEventoCientifico idECP;

    public CProducto() {
    }

    public CProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public CProducto(Integer idProducto, CEventoCientifico idECP, CProducto producto) {
        this.idProducto = idProducto;
        this.producto = producto.producto;
        this.titulo = producto.titulo;
        this.tipo = producto.tipo;
        this.fecha = producto.fecha;
        this.libro = producto.libro;
        this.idECP = idECP;
        this.idioma = producto.idioma;
    }
    
    public CProducto(Integer idProducto, String producto, String titulo, String tipo, Date fecha) {
        this.idProducto = idProducto;
        this.producto = producto;
        this.titulo = titulo;
        this.tipo = tipo;
        this.fecha = fecha;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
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

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getLibro() {
        return libro;
    }

    public void setLibro(String libro) {
        this.libro = libro;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public CEventoCientifico getIdECP() {
        return idECP;
    }

    public void setIdECP(CEventoCientifico idECP) {
        this.idECP = idECP;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProducto != null ? idProducto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CProducto)) {
            return false;
        }
        CProducto other = (CProducto) object;
        if ((this.idProducto == null && other.idProducto != null) || (this.idProducto != null && !this.idProducto.equals(other.idProducto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CProducto[ idProducto=" + idProducto + " ]";
    }
    
}
