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
import javax.persistence.Lob;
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
@Table(name = "t_publicacion_bibliografica")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CPublicacionBibliografica.findAll", query = "SELECT c FROM CPublicacionBibliografica c"),
    @NamedQuery(name = "CPublicacionBibliografica.findByTipo", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.tipo = :tipo"),
    @NamedQuery(name = "CPublicacionBibliografica.findByTitulo", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.titulo = :titulo"),
    @NamedQuery(name = "CPublicacionBibliografica.findByPublicacionTipo", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.publicacionTipo = :publicacionTipo"),
    @NamedQuery(name = "CPublicacionBibliografica.findByPaginaInicial", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.paginaInicial = :paginaInicial"),
    @NamedQuery(name = "CPublicacionBibliografica.findByPaginalFinal", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.paginalFinal = :paginalFinal"),
    @NamedQuery(name = "CPublicacionBibliografica.findByIdioma", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.idioma = :idioma"),
    @NamedQuery(name = "CPublicacionBibliografica.findByAnio", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.anio = :anio"),
    @NamedQuery(name = "CPublicacionBibliografica.findByMedioDivulgacion", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.medioDivulgacion = :medioDivulgacion"),
    @NamedQuery(name = "CPublicacionBibliografica.findByMedioPublicacion", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.medioPublicacion = :medioPublicacion"),
    @NamedQuery(name = "CPublicacionBibliografica.findByNombreDivulgador", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.nombreDivulgador = :nombreDivulgador"),
    @NamedQuery(name = "CPublicacionBibliografica.findByCodigoDivulgador", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.codigoDivulgador = :codigoDivulgador"),
    @NamedQuery(name = "CPublicacionBibliografica.findByPais", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.pais = :pais"),
    @NamedQuery(name = "CPublicacionBibliografica.findByVolumen", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.volumen = :volumen"),
    @NamedQuery(name = "CPublicacionBibliografica.findBySerie", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.serie = :serie"),
    @NamedQuery(name = "CPublicacionBibliografica.findByEdicion", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.edicion = :edicion"),
    @NamedQuery(name = "CPublicacionBibliografica.findByLink", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.link = :link"),
    @NamedQuery(name = "CPublicacionBibliografica.findByDoi", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.doi = :doi"),
    @NamedQuery(name = "CPublicacionBibliografica.findByFacultad", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.facultad = :facultad"),
    @NamedQuery(name = "CPublicacionBibliografica.findByIdPublicacion", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.idPublicacion = :idPublicacion"),
    @NamedQuery(name = "CPublicacionBibliografica.findByLibroPerteneciente", query = "SELECT c FROM CPublicacionBibliografica c WHERE c.libroPerteneciente = :libroPerteneciente")})
public class CPublicacionBibliografica implements Serializable, Comparable<CPublicacionBibliografica> {

    private static final long serialVersionUID = 1L;
    @Size(max = 20)
    @Column(name = "Tipo")
    private String tipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Titulo")
    private String titulo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "PublicacionTipo")
    private String publicacionTipo;
    @Column(name = "Pagina_Inicial")
    private Integer paginaInicial;
    @Column(name = "Paginal_Final")
    private Integer paginalFinal;
    @Size(max = 30)
    @Column(name = "Idioma")
    private String idioma;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Anio")
    private Integer anio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "Medio_Divulgacion")
    private String medioDivulgacion;
    @Size(max = 100)
    @Column(name = "Medio_Publicacion")
    private String medioPublicacion;
    @Size(max = 300)
    @Column(name = "Nombre_Divulgador")
    private String nombreDivulgador;
    @Size(max = 200)
    @Column(name = "Codigo_Divulgador")
    private String codigoDivulgador;
    @Size(max = 50)
    @Column(name = "Pais")
    private String pais;
    @Column(name = "Volumen")
    private Integer volumen;
    @Size(max = 50)
    @Column(name = "Serie")
    private String serie;
    @Size(max = 50)
    @Column(name = "Edicion")
    private String edicion;
    @Size(max = 300)
    @Column(name = "Link")
    private String link;
    @Lob
    @Size(max = 65535)
    @Column(name = "Resumen")
    private String resumen;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Palabras_Clave")
    private String palabrasClave;
    @Size(max = 70)
    @Column(name = "DOI")
    private String doi;
    @Lob
    @Size(max = 65535)
    @Column(name = "Coautores")
    private String coautores;
    @Size(max = 200)
    @Column(name = "Facultad")
    private String facultad;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Publicacion")
    private Integer idPublicacion;
    @Size(max = 500)
    @Column(name = "Libro_Perteneciente")
    private String libroPerteneciente;
    @Size(max = 50)
    @Column(name = "Coautores_Ext")
    private String coautoresExt;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPublicacionPE")
    private List<CuPublicacionEspecialidad> cuPublicacionEspecialidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPublicacionGP")
    private List<CuGrupoPublicacion> cuGrupoPublicacionList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPublicacionTU")
    private List<CuUsuarioPublicacion> cuUsuarioPublicacionList;

    public CPublicacionBibliografica() {
    }

    public CPublicacionBibliografica(Integer idPublicacion) {
        this.idPublicacion = idPublicacion;
    }

    public CPublicacionBibliografica(Integer idPublicacion, String titulo, String publicacionTipo, Integer anio, String medioDivulgacion, String palabrasClave) {
        this.idPublicacion = idPublicacion;
        this.titulo = titulo;
        this.publicacionTipo = publicacionTipo;
        this.anio = anio;
        this.medioDivulgacion = medioDivulgacion;
        this.palabrasClave = palabrasClave;
    }

    public CPublicacionBibliografica(int idPublicacion, CPublicacionBibliografica publicacion) {
        this.idPublicacion = idPublicacion;
        this.tipo = publicacion.tipo;
        this.titulo = publicacion.titulo;
        this.publicacionTipo = publicacion.publicacionTipo;
        this.paginaInicial = publicacion.paginaInicial;
        this.paginalFinal = publicacion.paginalFinal;
        this.idioma = publicacion.idioma;
        this.anio = publicacion.anio;
        this.medioDivulgacion = publicacion.medioDivulgacion;
        this.medioPublicacion = publicacion.medioPublicacion;
        this.nombreDivulgador = publicacion.nombreDivulgador;
        this.codigoDivulgador = publicacion.codigoDivulgador;
        this.pais = publicacion.pais;
        this.volumen = publicacion.volumen;
        this.serie = publicacion.serie;
        this.edicion = publicacion.edicion;
        this.link = publicacion.link;
        this.resumen = publicacion.resumen;
        this.palabrasClave = publicacion.palabrasClave;
        this.doi = publicacion.doi;
        this.coautores = publicacion.coautores;
        this.facultad = publicacion.facultad;
        this.libroPerteneciente = publicacion.libroPerteneciente;
        this.coautoresExt = publicacion.coautoresExt;
    }

    public String informeArticulos() {
        return this.titulo + " (ISSN " + this.codigoDivulgador + "; " + this.nombreDivulgador + ")";
    }

    public String APAArticulo() {
        String apa = this.coautores + " (" + this.anio + "). " + this.titulo + ". " + this.nombreDivulgador;
        if (this.volumen != null) {
            apa += ", " + this.volumen;
        }
        if ((this.serie != null) && (!this.serie.equals(""))) {
            apa += "(" + this.serie + ")";
        }
        apa += ", " + this.paginaInicial + "-" + this.paginalFinal;

        return apa + ".";
    }

    public String APAArticulo2() {
        String apa = this.coautores + " (" + this.anio + "). " + "<b><i>" + this.titulo + ".</i></b> " + this.nombreDivulgador;
        if (this.volumen != null) {
            apa += ", " + this.volumen;
        }
        if ((this.serie != null) && (!this.serie.equals(""))) {
            apa += "(" + this.serie + ")";
        }
        apa += ", " + this.paginaInicial + "-" + this.paginalFinal;

        return apa + ".";
    }

    public String APALibros() {
        String apa = this.coautores + " (" + this.anio + "). " + this.titulo;
        if (this.volumen != null) {
            apa += " (Vol. " + this.volumen + ")";
        }
        apa += ". " + this.pais + ": " + this.nombreDivulgador;

        return apa + ".";
    }

    public String APALibros2() {
        String apa = this.coautores + " (" + this.anio + "). <b><i>" + this.titulo + "</i></b>";
        if (this.volumen != null) {
            apa += " (Vol. " + this.volumen + ")";
        }
        apa += ". " + this.pais + ": " + this.nombreDivulgador;

        return apa + ".";
    }

    public String APACapitulosLibros() {
        String apa = this.coautores + " (" + this.anio + "). " + this.titulo + ". " + this.libroPerteneciente + " (";
        if (this.volumen != null) {
            apa += "Vol. " + this.volumen + ", ";
        }
        apa += "págs. " + this.paginaInicial + "-" + this.paginalFinal + "). " + this.pais + ": " + this.edicion;
        return apa + ".";
    }

    public String APACapitulosLibros2() {
        String apa = this.coautores + " (" + this.anio + "). " + "<b>" + this.titulo + ".</b> <i>" + this.libroPerteneciente + "</i> (";
        if (this.volumen != null) {
            apa += "Vol. " + this.volumen + ", ";
        }
        apa += "págs. " + this.paginaInicial + "-" + this.paginalFinal + "). " + this.pais + ": " + this.edicion;
        return apa + ".";
    }

    public String APA() {
        switch (this.publicacionTipo) {
            case "Articulo":
                return APAArticulo();
            case "Libro":
                return APALibros();
            default:
                return APACapitulosLibros();
        }
    }

    public String informacionCualitativa() {
        String informacion;
        switch (this.publicacionTipo) {
            case "Articulo":
                informacion = "Revista: " + this.nombreDivulgador + ". <i>ISSN: </i>" + this.codigoDivulgador + ". ";
                if (!this.edicion.equals("")) {
                    informacion += "Ed: " + this.edicion + ". ";
                }
                informacion += this.pais + ".";
                break;
            case "Libro":
                informacion = "Editorial: " + this.nombreDivulgador + ". <i>ISBN: </i>" + this.codigoDivulgador + ". " + this.pais + ".";
                break;
            default:
                informacion = "Libro: " + this.libroPerteneciente + ". <i>ISBN: </i>" + this.codigoDivulgador + ". " + this.pais + ".";
        }
        return informacion;
    }

    public String informacionCuantitativa() {
        String informacion = "";
        switch (this.publicacionTipo) {
            case "Articulo":
                if (this.volumen != null) {
                    informacion = "Vol " + this.volumen + ". ";
                }
                if ((this.serie != null) && (!this.serie.equals(""))) {
                    informacion += "N° " + this.serie + ". ";
                }
                if (this.paginaInicial != null) {
                    informacion += "Pag " + this.paginaInicial + " - ";
                }
                if (this.paginalFinal != null) {
                    informacion += this.paginalFinal + ".";
                }
                break;
            case "Libro":
                informacion = "";
                break;
            default:
                if (this.volumen != null) {
                    informacion = "Vol " + this.volumen + ". ";
                }
                if (this.paginaInicial != null) {
                    informacion += "Pag " + this.paginaInicial + " - ";
                }
                if (this.paginalFinal != null) {
                    informacion += this.paginalFinal + ".";
                }
        }
        return informacion;
    }

    public String informacionReporte() {
        String informacion = "";
        if (!this.resumen.equals("")) {
            informacion += "<b>Resumen: </b>" + this.resumen + "<br/>";
        }

        informacion += "<b>Palabras clave: </b>" + this.palabrasClave + "<br/>";

        if (!this.cuPublicacionEspecialidadList.isEmpty()) {
            informacion += "<b>Áreas de conocimiento: </b></br>";
            for (CuPublicacionEspecialidad cuPublicacionEspecialidadList1 : this.cuPublicacionEspecialidadList) {
                informacion += "<li>" + cuPublicacionEspecialidadList1.getIdEspecialidadPE().getIdArea().getIdGranArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadPE().getIdArea().getNombre() + " - ";
                informacion += cuPublicacionEspecialidadList1.getIdEspecialidadPE().getNombre() + "</li>";
            }
        }
        return informacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPublicacionTipo() {
        return publicacionTipo;
    }

    public void setPublicacionTipo(String publicacionTipo) {
        this.publicacionTipo = publicacionTipo;
    }

    public Integer getPaginaInicial() {
        return paginaInicial;
    }

    public void setPaginaInicial(Integer paginaInicial) {
        this.paginaInicial = paginaInicial;
    }

    public Integer getPaginalFinal() {
        return paginalFinal;
    }

    public void setPaginalFinal(Integer paginalFinal) {
        this.paginalFinal = paginalFinal;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getMedioDivulgacion() {
        return medioDivulgacion;
    }

    public void setMedioDivulgacion(String medioDivulgacion) {
        this.medioDivulgacion = medioDivulgacion;
    }

    public String getMedioPublicacion() {
        return medioPublicacion;
    }

    public void setMedioPublicacion(String medioPublicacion) {
        this.medioPublicacion = medioPublicacion;
    }

    public String getNombreDivulgador() {
        return nombreDivulgador;
    }

    public void setNombreDivulgador(String nombreDivulgador) {
        this.nombreDivulgador = nombreDivulgador;
    }

    public String getCodigoDivulgador() {
        return codigoDivulgador;
    }

    public void setCodigoDivulgador(String codigoDivulgador) {
        this.codigoDivulgador = codigoDivulgador;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Integer getVolumen() {
        return volumen;
    }

    public void setVolumen(Integer volumen) {
        this.volumen = volumen;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public String getPalabrasClave() {
        return palabrasClave;
    }

    public void setPalabrasClave(String palabrasClave) {
        this.palabrasClave = palabrasClave;
    }

    public String getDoi() {
        return doi;
    }

    public void setDoi(String doi) {
        this.doi = doi;
    }

    public String getCoautores() {
        return coautores;
    }

    public void setCoautores(String coautores) {
        this.coautores = coautores;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    public Integer getIdPublicacion() {
        return idPublicacion;
    }

    public void setIdPublicacion(Integer idPublicacion) {
        this.idPublicacion = idPublicacion;
    }

    public String getLibroPerteneciente() {
        return libroPerteneciente;
    }

    public void setLibroPerteneciente(String libroPerteneciente) {
        this.libroPerteneciente = libroPerteneciente;
    }

    public String getCoautoresExt() {
        return coautoresExt;
    }

    public void setCoautoresExt(String coautoresExt) {
        this.coautoresExt = coautoresExt;
    }

    @XmlTransient
    public List<CuPublicacionEspecialidad> getCuPublicacionEspecialidadList() {
        return cuPublicacionEspecialidadList;
    }

    public void setCuPublicacionEspecialidadList(List<CuPublicacionEspecialidad> cuPublicacionEspecialidadList) {
        this.cuPublicacionEspecialidadList = cuPublicacionEspecialidadList;
    }

    @XmlTransient
    public List<CuGrupoPublicacion> getCuGrupoPublicacionList() {
        return cuGrupoPublicacionList;
    }

    public void setCuGrupoPublicacionList(List<CuGrupoPublicacion> cuGrupoPublicacionList) {
        this.cuGrupoPublicacionList = cuGrupoPublicacionList;
    }

    @XmlTransient
    public List<CuUsuarioPublicacion> getCuUsuarioPublicacionList() {
        return cuUsuarioPublicacionList;
    }

    public void setCuUsuarioPublicacionList(List<CuUsuarioPublicacion> cuUsuarioPublicacionList) {
        this.cuUsuarioPublicacionList = cuUsuarioPublicacionList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPublicacion != null ? idPublicacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CPublicacionBibliografica)) {
            return false;
        }
        CPublicacionBibliografica other = (CPublicacionBibliografica) object;
        if ((this.idPublicacion == null && other.idPublicacion != null) || (this.idPublicacion != null && !this.idPublicacion.equals(other.idPublicacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica[ idPublicacion=" + idPublicacion + " ]";
    }

    @Override
    public int compareTo(CPublicacionBibliografica t) {
        if (t.getAnio() < anio) {
            return -1;
        } else if (t.getAnio() < anio) {
            return 0;
        } else {
            return 1;
        }
    }

}
