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
@Table(name = "t_programa")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CPrograma.findAll", query = "SELECT c FROM CPrograma c"),
    @NamedQuery(name = "CPrograma.findByNombre", query = "SELECT c FROM CPrograma c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "CPrograma.findByCodigo", query = "SELECT c FROM CPrograma c WHERE c.codigo = :codigo")})
public class CPrograma implements Serializable, Comparable<CPrograma> {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Nombre")
    private String nombre;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Codigo")
    private String codigo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupoPrograma")
    private List<CGrupoDeInvestigacion> cGrupoDeInvestigacionList;
    @JoinColumn(name = "Cod_FacultadP", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CFacultad codFacultadP;

    public CPrograma() {
    }

    public CPrograma(String codigo) {
        this.codigo = codigo;
    }

    public CPrograma(String codigo, String nombre) {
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

    @XmlTransient
    public List<CGrupoDeInvestigacion> getCGrupoDeInvestigacionList() {
        return cGrupoDeInvestigacionList;
    }

    public void setCGrupoDeInvestigacionList(List<CGrupoDeInvestigacion> cGrupoDeInvestigacionList) {
        this.cGrupoDeInvestigacionList = cGrupoDeInvestigacionList;
    }

    public CFacultad getCodFacultadP() {
        return codFacultadP;
    }

    public void setCodFacultadP(CFacultad codFacultadP) {
        this.codFacultadP = codFacultadP;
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
        if (!(object instanceof CPrograma)) {
            return false;
        }
        CPrograma other = (CPrograma) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CPrograma[ codigo=" + codigo + " ]";
    }
    
    @Override
    public int compareTo(CPrograma t) {
        if (t.getNombre().compareTo(nombre) > 0) {
            return -1;
        } else if (t.getNombre().compareTo(nombre) > 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
