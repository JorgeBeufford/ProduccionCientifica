package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuProyectoEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.el.ELException;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraProyecto")
@SessionScoped
public class CControladoraProyecto extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioProyectoFacade ejbFacadeUsuarioProyecto;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CProyectoFacade ejbFacadeProyecto;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuProyectoEspecialidadFacade ejbFacadeProyectoEspecialidad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoProyectoFacade ejbFacadeGrupoProyecto;

    private List<CuUsuarioProyecto> items = null;
    private List<CProyecto> proyectos = null;
    private CuUsuarioProyecto selected;
    private CProyecto proyecto;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CUsuario> coautores;
    private List<CEspecialidad> especialidad;
    private String coautoresExternos;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.proyecto = new CProyecto();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.coautores = new ArrayList<>();
    }

    public List<CuUsuarioProyecto> getItems() {
        if (items == null) {
            items = ejbFacadeUsuarioProyecto.proyectosUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public List<CProyecto> getProyectos() {
        this.proyectos = new ArrayList<>();
        for (CuUsuarioProyecto uProyecto : getItems()) {
            this.proyectos.add(uProyecto.getIdProyectoUPr());
        }
        return proyectos;
    }

    public void setProyectos(List<CProyecto> proyectos) {
        this.proyectos = proyectos;
    }

    public void setItems(List<CuUsuarioProyecto> items) {
        this.items = items;
    }

    public CuUsuarioProyecto getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioProyecto selected) {
        this.selected = selected;
    }

    public CProyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(CProyecto proyecto) {
        this.proyecto = proyecto;
    }

    public List<CUsuario> getCoautores() {
        return coautores;
    }

    public void setCoautores(List<CUsuario> coautores) {
        this.coautores = coautores;
    }

    public List<CEspecialidad> getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(List<CEspecialidad> especialidad) {
        this.especialidad = especialidad;
    }

    public void crear() throws ELException {
        try {
            int idProyecto;

            if (coautores == null) {
                coautores = new ArrayList<>();
            }

            coautores.add(this.usuario);

            String Coautores = "";
            for (int i = 0; i < coautores.size(); i++) {
                Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
                if (i != coautores.size() - 1) {
                    Coautores = Coautores.concat(", ");
                }
            }

            if ((this.proyecto.getCoautoresExt() != null) && (!this.proyecto.getCoautoresExt().equals(""))) {
                Coautores += ", " + proyecto.getCoautoresExt();
            }

            this.proyecto.setCoautores(Coautores);
            
            if (!proyecto.getFinanciado()) {
                proyecto.setFuenteFinanciacion(null);
            }

            this.ejbFacadeProyecto.create(new CProyecto(idProyecto = this.ejbFacadeProyecto.maximoValor() + 1, proyecto));
            this.proyecto.setIdProyecto(idProyecto);

            for (CUsuario coautore : coautores) {
                this.ejbFacadeUsuarioProyecto.create(new CuUsuarioProyecto(this.ejbFacadeUsuarioProyecto.maximoValor() + 1, coautore, proyecto));
            }

            for (CEspecialidad especial : especialidades) {
                this.ejbFacadeProyectoEspecialidad.create(new CuProyectoEspecialidad(this.ejbFacadeProyectoEspecialidad.maximoValor() + 1, proyecto, especial));
            }

            for (CGrupoDeInvestigacion grupo : grupos) {
                this.ejbFacadeGrupoProyecto.create(new CuGrupoProyecto(this.ejbFacadeGrupoProyecto.maximoValor() + 1, grupo, proyecto));
            }

            this.proyecto = new CProyecto();
            this.especialidades = new ArrayList<>();
            this.grupos = new ArrayList<>();
            this.items = null;
            this.coautores = null;
            this.coautoresExternos = null;

            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Proyecto registrado", "Proyecto registrado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible registrar proyecto", "No es posible registrar proyecto");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public void editar() throws ELException {
        try {
            if (!this.selected.getIdProyectoUPr().getFinanciado()) {
                this.selected.getIdProyectoUPr().setFuenteFinanciacion(null);
            }
            this.ejbFacadeProyecto.edit(this.selected.getIdProyectoUPr());
            this.setRenderEdit(false);
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Proyecto actualizado", "Proyecto actualizado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos", "No es posible editar proyecto");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        }
    }

    public void eliminar() throws ELException {
        try {
            this.ejbFacadeUsuarioProyecto.remove(this.selected);

            CProyecto producto = this.ejbFacadeProyecto.find(this.selected.getIdProyectoUPr().getIdProyecto());

            List<CuUsuarioProyecto> usuarioPublicaciones = this.ejbFacadeUsuarioProyecto.usuariosProyecto(producto.getIdProyecto());
            if (!usuarioPublicaciones.isEmpty()) {
                String NuevosCoautores = "";
                for (int i = 0; i < usuarioPublicaciones.size(); i++) {
                    NuevosCoautores += usuarioPublicaciones.get(i).getIdUsuarioUPr().getNombreCitaciones();
                    if (i != usuarioPublicaciones.size() - 1) {
                        NuevosCoautores += ", ";
                    }
                }
                producto.setCoautores(NuevosCoautores);
                this.ejbFacadeProyecto.edit(producto);
            } else {

                for (CuProyectoEspecialidad cuProyectoEspecialidadList : this.ejbFacadeProyectoEspecialidad.especialidadesProyecto(producto.getIdProyecto())) {
                    this.ejbFacadeProyectoEspecialidad.remove(cuProyectoEspecialidadList);
                }

                for (CuGrupoProyecto cuGrupoProyectoList : this.ejbFacadeGrupoProyecto.gruposProyecto(producto.getIdProyecto())) {
                    this.ejbFacadeGrupoProyecto.remove(cuGrupoProyectoList);
                }
                this.ejbFacadeProyecto.remove(producto);
            }

            this.selected = null;
            items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Proyecto eliminado", "Proyecto eliminado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible eliminar producto", "No es posible eliminar producto");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public String getCoautoresExternos() {
        return coautoresExternos;
    }

    public void setCoautoresExternos(String coautoresExternos) {
        this.coautoresExternos = coautoresExternos;
    }
}
