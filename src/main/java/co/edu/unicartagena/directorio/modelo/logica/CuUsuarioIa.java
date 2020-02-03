/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "tu_usuario_ia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuUsuarioIa.findAll", query = "SELECT c FROM CuUsuarioIa c"),
    @NamedQuery(name = "CuUsuarioIa.findByIdUIA", query = "SELECT c FROM CuUsuarioIa c WHERE c.idUIA = :idUIA")})
public class CuUsuarioIa implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_UIA")
    private Integer idUIA;
    @JoinColumn(name = "Id_UsuarioUIA", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioUIA;
    @JoinColumn(name = "Id_InvestigacionUIA", referencedColumnName = "Id_IA")
    @ManyToOne(optional = false)
    private CInvestigacionAnimal idInvestigacionUIA;

    public CuUsuarioIa() {
    }

    public CuUsuarioIa(Integer idUIA, CUsuario idUsuarioUIA, CInvestigacionAnimal idInvestigacionUIA) {
        this.idUIA = idUIA;
        this.idUsuarioUIA = idUsuarioUIA;
        this.idInvestigacionUIA = idInvestigacionUIA;
    }

    public CuUsuarioIa(Integer idUIA) {
        this.idUIA = idUIA;
    }

    public Integer getIdUIA() {
        return idUIA;
    }

    public void setIdUIA(Integer idUIA) {
        this.idUIA = idUIA;
    }

    public CUsuario getIdUsuarioUIA() {
        return idUsuarioUIA;
    }

    public void setIdUsuarioUIA(CUsuario idUsuarioUIA) {
        this.idUsuarioUIA = idUsuarioUIA;
    }

    public CInvestigacionAnimal getIdInvestigacionUIA() {
        return idInvestigacionUIA;
    }

    public void setIdInvestigacionUIA(CInvestigacionAnimal idInvestigacionUIA) {
        this.idInvestigacionUIA = idInvestigacionUIA;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUIA != null ? idUIA.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuUsuarioIa)) {
            return false;
        }
        CuUsuarioIa other = (CuUsuarioIa) object;
        if ((this.idUIA == null && other.idUIA != null) || (this.idUIA != null && !this.idUIA.equals(other.idUIA))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuUsuarioIa[ idUIA=" + idUIA + " ]";
    }
    
}
