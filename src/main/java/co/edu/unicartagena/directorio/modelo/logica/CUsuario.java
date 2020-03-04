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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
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
@Table(name = "t_usuario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CUsuario.findAll", query = "SELECT c FROM CUsuario c"),
    @NamedQuery(name = "CUsuario.findByNombres", query = "SELECT c FROM CUsuario c WHERE c.nombres = :nombres"),
    @NamedQuery(name = "CUsuario.findByApellidos", query = "SELECT c FROM CUsuario c WHERE c.apellidos = :apellidos"),
    @NamedQuery(name = "CUsuario.findByCodigo", query = "SELECT c FROM CUsuario c WHERE c.codigo = :codigo"),
    @NamedQuery(name = "CUsuario.findByFoto", query = "SELECT c FROM CUsuario c WHERE c.foto = :foto"),
    @NamedQuery(name = "CUsuario.findByCorreoInstitucional", query = "SELECT c FROM CUsuario c WHERE c.correoInstitucional = :correoInstitucional"),
    @NamedQuery(name = "CUsuario.findByNombreCitaciones", query = "SELECT c FROM CUsuario c WHERE c.nombreCitaciones = :nombreCitaciones"),
    @NamedQuery(name = "CUsuario.findByTipoDocumento", query = "SELECT c FROM CUsuario c WHERE c.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "CUsuario.findByPaisNacimiento", query = "SELECT c FROM CUsuario c WHERE c.paisNacimiento = :paisNacimiento"),
    @NamedQuery(name = "CUsuario.findByProvinciaNacimiento", query = "SELECT c FROM CUsuario c WHERE c.provinciaNacimiento = :provinciaNacimiento"),
    @NamedQuery(name = "CUsuario.findByCiudadNacimiento", query = "SELECT c FROM CUsuario c WHERE c.ciudadNacimiento = :ciudadNacimiento"),
    @NamedQuery(name = "CUsuario.findByFechaNacimiento", query = "SELECT c FROM CUsuario c WHERE c.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "CUsuario.findBySexo", query = "SELECT c FROM CUsuario c WHERE c.sexo = :sexo"),
    @NamedQuery(name = "CUsuario.findByCvLAC", query = "SELECT c FROM CUsuario c WHERE c.cvLAC = :cvLAC"),
    @NamedQuery(name = "CUsuario.findByAuthorIDSCOPUS", query = "SELECT c FROM CUsuario c WHERE c.authorIDSCOPUS = :authorIDSCOPUS"),
    @NamedQuery(name = "CUsuario.findByCodigoORCID", query = "SELECT c FROM CUsuario c WHERE c.codigoORCID = :codigoORCID"),
    @NamedQuery(name = "CUsuario.findByAdministra", query = "SELECT c FROM CUsuario c WHERE c.administra = :administra"),
    @NamedQuery(name = "CUsuario.findByPrograma", query = "SELECT c FROM CUsuario c WHERE c.programa = :programa")})
public class CUsuario implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "Activo")
    private boolean activo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUEC")
    private List<CuUsuarioEc> cuUsuarioEcList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUC")
    private List<CuUsuarioContenido> cuUsuarioContenidoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUIA")
    private List<CuUsuarioIa> cuUsuarioIaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioPU")
    private List<CuUsuarioPatente> cuUsuarioPatenteList;
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Nombres")
    private String nombres;
    @Size(max = 30)
    @Column(name = "Apellidos")
    private String apellidos;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Codigo")
    private String codigo;
    @Size(max = 500)
    @Column(name = "Foto")
    private String foto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Correo_Institucional")
    private String correoInstitucional;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Nombre_Citaciones")
    private String nombreCitaciones;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Tipo_Documento")
    private String tipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Pais_Nacimiento")
    private String paisNacimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Provincia_Nacimiento")
    private String provinciaNacimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "Ciudad_Nacimiento")
    private String ciudadNacimiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Nacimiento")
    @Size(max = 200)
    private String fechaNacimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "Sexo")
    private String sexo;
    @Size(max = 300)
    @Column(name = "CvLAC")
    private String cvLAC;
    @Size(max = 300)
    @Column(name = "Author_ID_SCOPUS")
    private String authorIDSCOPUS;
    @Size(max = 300)
    @Column(name = "Codigo_ORCID")
    private String codigoORCID;
    @Column(name = "Administra")
    private Integer administra;
    @Size(max = 70)
    @Column(name = "Programa")
    private String programa;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUL")
    private List<CuUsuarioLinea> cuUsuarioLineaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUT")
    private List<CuUsuarioTutoria> cuUsuarioTutoriaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioFA")
    private List<CFormacionAcademica> cFormacionAcademicaList;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "cUsuario")
    private CSesion cSesion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioEx")
    private List<CExperienciaProfesional> cExperienciaProfesionalList;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUI")
    private List<CuUsuarioIdioma> cuUsuarioIdiomaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUE")
    private List<CuUsuarioEspecialidad> cuUsuarioEspecialidadList;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "cUsuario")
    private CDireccionProfesional cDireccionProfesional;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioUPr")
    private List<CuUsuarioProyecto> cuUsuarioProyectoList;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioTU")
    private List<CuUsuarioPublicacion> cuUsuarioPublicacionList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codigoUsuario")
    private List<CuUsuarioGi> cuUsuarioGiList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuarioR")
    private List<CReconocimiento> cReconocimientoList;

    public CUsuario() {
    }

    public CUsuario(String codigo) {
        this.codigo = codigo;
    }

    public CUsuario(String codigo, String nombres, String correoInstitucional, String nombreCitaciones, String tipoDocumento, String paisNacimiento, String provinciaNacimiento, String ciudadNacimiento, String fechaNacimiento, String sexo) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.correoInstitucional = correoInstitucional;
        this.nombreCitaciones = nombreCitaciones;
        this.tipoDocumento = tipoDocumento;
        this.paisNacimiento = paisNacimiento;
        this.provinciaNacimiento = provinciaNacimiento;
        this.ciudadNacimiento = ciudadNacimiento;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
    }

    public String nombreCompleto(){
        return this.nombres.toUpperCase() + " " + this.apellidos.toUpperCase();
    }
    
    public String displayName(){
        return this.nombres+" "+this.apellidos;
    }
    
    public String grupos(){
        String resultado = "";
        for(int i=0; i<this.getCuUsuarioGiList().size(); i++){
            resultado = resultado.concat(this.getCuUsuarioGiList().get(i).getCodigoGI().getNombre());
            if(i!=this.getCuUsuarioGiList().size()-1){
                resultado = resultado.concat(", ");
            }
        }
        return resultado;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getCorreoInstitucional() {
        return correoInstitucional;
    }

    public void setCorreoInstitucional(String correoInstitucional) {
        this.correoInstitucional = correoInstitucional;
    }

    public String getNombreCitaciones() {
        return nombreCitaciones;
    }

    public void setNombreCitaciones(String nombreCitaciones) {
        this.nombreCitaciones = nombreCitaciones;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getPaisNacimiento() {
        return paisNacimiento;
    }

    public void setPaisNacimiento(String paisNacimiento) {
        this.paisNacimiento = paisNacimiento;
    }

    public String getProvinciaNacimiento() {
        return provinciaNacimiento;
    }

    public void setProvinciaNacimiento(String provinciaNacimiento) {
        this.provinciaNacimiento = provinciaNacimiento;
    }

    public String getCiudadNacimiento() {
        return ciudadNacimiento;
    }

    public void setCiudadNacimiento(String ciudadNacimiento) {
        this.ciudadNacimiento = ciudadNacimiento;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getCvLAC() {
        return cvLAC;
    }

    public void setCvLAC(String cvLAC) {
        this.cvLAC = cvLAC;
    }

    public String getAuthorIDSCOPUS() {
        return authorIDSCOPUS;
    }

    public void setAuthorIDSCOPUS(String authorIDSCOPUS) {
        this.authorIDSCOPUS = authorIDSCOPUS;
    }

    public String getCodigoORCID() {
        return codigoORCID;
    }

    public void setCodigoORCID(String codigoORCID) {
        this.codigoORCID = codigoORCID;
    }

    public Integer getAdministra() {
        return administra;
    }

    public void setAdministra(Integer administra) {
        this.administra = administra;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    @XmlTransient
    public List<CuUsuarioLinea> getCuUsuarioLineaList() {
        return cuUsuarioLineaList;
    }

    public void setCuUsuarioLineaList(List<CuUsuarioLinea> cuUsuarioLineaList) {
        this.cuUsuarioLineaList = cuUsuarioLineaList;
    }

    @XmlTransient
    public List<CuUsuarioTutoria> getCuUsuarioTutoriaList() {
        return cuUsuarioTutoriaList;
    }

    public void setCuUsuarioTutoriaList(List<CuUsuarioTutoria> cuUsuarioTutoriaList) {
        this.cuUsuarioTutoriaList = cuUsuarioTutoriaList;
    }

    @XmlTransient
    public List<CFormacionAcademica> getCFormacionAcademicaList() {
        return cFormacionAcademicaList;
    }

    public void setCFormacionAcademicaList(List<CFormacionAcademica> cFormacionAcademicaList) {
        this.cFormacionAcademicaList = cFormacionAcademicaList;
    }

    public CSesion getCSesion() {
        return cSesion;
    }

    public void setCSesion(CSesion cSesion) {
        this.cSesion = cSesion;
    }

    @XmlTransient
    public List<CExperienciaProfesional> getCExperienciaProfesionalList() {
        return cExperienciaProfesionalList;
    }

    public void setCExperienciaProfesionalList(List<CExperienciaProfesional> cExperienciaProfesionalList) {
        this.cExperienciaProfesionalList = cExperienciaProfesionalList;
    }

    @XmlTransient
    public List<CuUsuarioIdioma> getCuUsuarioIdiomaList() {
        return cuUsuarioIdiomaList;
    }

    public void setCuUsuarioIdiomaList(List<CuUsuarioIdioma> cuUsuarioIdiomaList) {
        this.cuUsuarioIdiomaList = cuUsuarioIdiomaList;
    }

    @XmlTransient
    public List<CuUsuarioEspecialidad> getCuUsuarioEspecialidadList() {
        return cuUsuarioEspecialidadList;
    }

    public void setCuUsuarioEspecialidadList(List<CuUsuarioEspecialidad> cuUsuarioEspecialidadList) {
        this.cuUsuarioEspecialidadList = cuUsuarioEspecialidadList;
    }

    public CDireccionProfesional getCDireccionProfesional() {
        return cDireccionProfesional;
    }

    public void setCDireccionProfesional(CDireccionProfesional cDireccionProfesional) {
        this.cDireccionProfesional = cDireccionProfesional;
    }

    @XmlTransient
    public List<CuUsuarioProyecto> getCuUsuarioProyectoList() {
        return cuUsuarioProyectoList;
    }

    public void setCuUsuarioProyectoList(List<CuUsuarioProyecto> cuUsuarioProyectoList) {
        this.cuUsuarioProyectoList = cuUsuarioProyectoList;
    }

    @XmlTransient
    public List<CuUsuarioPublicacion> getCuUsuarioPublicacionList() {
        return cuUsuarioPublicacionList;
    }

    public void setCuUsuarioPublicacionList(List<CuUsuarioPublicacion> cuUsuarioPublicacionList) {
        this.cuUsuarioPublicacionList = cuUsuarioPublicacionList;
    }

    @XmlTransient
    public List<CuUsuarioGi> getCuUsuarioGiList() {
        return cuUsuarioGiList;
    }

    public void setCuUsuarioGiList(List<CuUsuarioGi> cuUsuarioGiList) {
        this.cuUsuarioGiList = cuUsuarioGiList;
    }

    @XmlTransient
    public List<CReconocimiento> getCReconocimientoList() {
        return cReconocimientoList;
    }

    public void setCReconocimientoList(List<CReconocimiento> cReconocimientoList) {
        this.cReconocimientoList = cReconocimientoList;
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
        if (!(object instanceof CUsuario)) {
            return false;
        }
        CUsuario other = (CUsuario) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CUsuario[ codigo=" + codigo + " ]";
    }

    @XmlTransient
    public List<CuUsuarioPatente> getCuUsuarioPatenteList() {
        return cuUsuarioPatenteList;
    }

    public void setCuUsuarioPatenteList(List<CuUsuarioPatente> cuUsuarioPatenteList) {
        this.cuUsuarioPatenteList = cuUsuarioPatenteList;
    }

    @XmlTransient
    public List<CuUsuarioIa> getCuUsuarioIaList() {
        return cuUsuarioIaList;
    }

    public void setCuUsuarioIaList(List<CuUsuarioIa> cuUsuarioIaList) {
        this.cuUsuarioIaList = cuUsuarioIaList;
    }

    @XmlTransient
    public List<CuUsuarioContenido> getCuUsuarioContenidoList() {
        return cuUsuarioContenidoList;
    }

    public void setCuUsuarioContenidoList(List<CuUsuarioContenido> cuUsuarioContenidoList) {
        this.cuUsuarioContenidoList = cuUsuarioContenidoList;
    }

    @XmlTransient
    public List<CuUsuarioEc> getCuUsuarioEcList() {
        return cuUsuarioEcList;
    }

    public void setCuUsuarioEcList(List<CuUsuarioEc> cuUsuarioEcList) {
        this.cuUsuarioEcList = cuUsuarioEcList;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
}
