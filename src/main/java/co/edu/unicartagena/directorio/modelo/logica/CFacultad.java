/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import java.util.Collections;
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
@Table(name = "t_facultad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CFacultad.findAll", query = "SELECT c FROM CFacultad c"),
    @NamedQuery(name = "CFacultad.findByNombre", query = "SELECT c FROM CFacultad c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "CFacultad.findByCodigo", query = "SELECT c FROM CFacultad c WHERE c.codigo = :codigo")})
public class CFacultad implements Serializable, Comparable<CFacultad> {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 70)
    @Column(name = "Nombre")
    private String nombre;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Codigo")
    private String codigo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codFacultadP")
    private List<CPrograma> cProgramaList;

    public CFacultad() {
    }

    public CFacultad(String codigo) {
        this.codigo = codigo;
    }

    public CFacultad(String codigo, String nombre) {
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
    public List<CPrograma> getCProgramaList() {
        Collections.sort(cProgramaList);
        return cProgramaList;
    }

    public void setCProgramaList(List<CPrograma> cProgramaList) {
        this.cProgramaList = cProgramaList;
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
        if (!(object instanceof CFacultad)) {
            return false;
        }
        CFacultad other = (CFacultad) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CFacultad[ codigo=" + codigo + " ]";
    }

    @Override
    public int compareTo(CFacultad t) {
        if (t.getNombre().compareTo(nombre) > 0) {
            return -1;
        } else if (t.getNombre().compareTo(nombre) > 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
