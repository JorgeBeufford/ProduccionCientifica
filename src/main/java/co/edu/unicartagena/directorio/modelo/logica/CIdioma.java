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
@Table(name = "t_idioma")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CIdioma.findAll", query = "SELECT c FROM CIdioma c"),
    @NamedQuery(name = "CIdioma.findByLengua", query = "SELECT c FROM CIdioma c WHERE c.lengua = :lengua"),
    @NamedQuery(name = "CIdioma.findById", query = "SELECT c FROM CIdioma c WHERE c.id = :id")})
public class CIdioma implements Serializable {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Lengua")
    private String lengua;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id")
    private Integer id;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idIdiomaUI")
    private List<CuUsuarioIdioma> cuUsuarioIdiomaList;

    public CIdioma() {
    }

    public CIdioma(Integer id) {
        this.id = id;
    }

    public CIdioma(Integer id, String lengua) {
        this.id = id;
        this.lengua = lengua;
    }

    public String getLengua() {
        return lengua;
    }

    public void setLengua(String lengua) {
        this.lengua = lengua;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @XmlTransient
    public List<CuUsuarioIdioma> getCuUsuarioIdiomaList() {
        return cuUsuarioIdiomaList;
    }

    public void setCuUsuarioIdiomaList(List<CuUsuarioIdioma> cuUsuarioIdiomaList) {
        this.cuUsuarioIdiomaList = cuUsuarioIdiomaList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CIdioma)) {
            return false;
        }
        CIdioma other = (CIdioma) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CIdioma[ id=" + id + " ]";
    }
    
}
