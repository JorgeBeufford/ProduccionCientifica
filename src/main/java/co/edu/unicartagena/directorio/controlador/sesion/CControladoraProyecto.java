package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuProyectoEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuProyectoEspecialidadFacade ejbFacadeProyectoEspecialidad;

    private List<CuUsuarioProyecto> items = null;
    private List<CProyecto> proyectos = null;
    private CProyecto selected;
    private CProyecto proyecto;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CUsuario> coautores;
    private List<CEspecialidad> especialidad;
    private boolean renderCreate = true;
    private boolean renderEdit = false;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.proyecto = new CProyecto();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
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

    public CProyecto getSelected() {
        return selected;
    }

    public void setSelected(CProyecto selected) {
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

    public boolean isRenderCreate() {
        return renderCreate;
    }

    public void setRenderCreate(boolean renderCreate) {
        this.renderCreate = renderCreate;
    }

    public boolean isRenderEdit() {
        return renderEdit;
    }

    public void setRenderEdit(boolean renderEdit) {
        this.renderEdit = renderEdit;
        if (this.renderEdit) {
            setRenderCreate(false);
        } else {
            setRenderCreate(true);
        }
    }

    public void crear() throws ELException {
        this.proyecto.setIdProyecto(ejbFacadeProyecto.maximoValor() + 1);
        List<CuUsuarioProyecto> uniones = new ArrayList<>();
        CuUsuarioProyecto usuarioProyecto = new CuUsuarioProyecto();
        List<CuProyectoEspecialidad> unionesEspecialidad = new ArrayList<>();    
        int j = 0, k = 0;

        usuarioProyecto.setIdUP(ejbFacadeUsuarioProyecto.maximoValor() + 1);
        usuarioProyecto.setIdUsuarioUPr(this.usuario);
        usuarioProyecto.setIdProyectoUPr(this.proyecto);
        uniones.add(usuarioProyecto);

        if (coautores != null) {
            for (CUsuario coautore : coautores) {
                uniones.add(new CuUsuarioProyecto(usuarioProyecto.getIdUP() + 1 + j, true, proyecto, coautore));
                j++;
            }
        }

        String Coautores = "";
        for (int i = 0; i < uniones.size(); i++) {
            Coautores = Coautores.concat(uniones.get(i).getIdUsuarioUPr().getNombreCitaciones());
            if (i != uniones.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }
        Coautores = Coautores.concat(".");
        proyecto.setCoautores(Coautores);
        
        for (CEspecialidad especiales : especialidades) {
            unionesEspecialidad.add(new CuProyectoEspecialidad(ejbFacadeProyectoEspecialidad.maximoValor() + 1 + k, proyecto, especiales));
            k++;
        }
        
        this.ejbFacadeProyecto.create(proyecto);
        
        for (CuProyectoEspecialidad unionesEspeciales : unionesEspecialidad) {
            this.ejbFacadeProyectoEspecialidad.create(unionesEspeciales);
        }
        
        for (CuUsuarioProyecto unione : uniones) {
            this.ejbFacadeUsuarioProyecto.create(unione);
        }
        this.proyecto = new CProyecto();
        this.especialidades = new ArrayList<>();
        this.items = null;
        coautores = null;

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "El proyecto fue creado exitosamente", "El proyecto fue creado exitosamente");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() throws ELException {
        this.ejbFacadeProyecto.edit(this.selected);
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Proyecto actualizado", "Proyecto actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() throws ELException {
        this.ejbFacadeProyecto.remove(this.selected);
        items = null;
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Proyecto eliminado", "Proyecto eliminado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public List<CUsuario> completeCoautor(String query) {
        List<CUsuario> allCoautores = this.ejbFacadeUsuario.findAll();
        allCoautores.remove(this.usuario);
        Map<String, CUsuario> map = new HashMap<>();

        for (CUsuario allCoautore : allCoautores) {
            map.put(allCoautore.getNombres(), allCoautore);
        }
        map.remove("Vicerrectoría de investigación");

        List<CUsuario> filteredCoautores = new ArrayList<>();

        for (CUsuario skin : map.values()) {
            if (skin.nombreCompleto().toUpperCase().contains(query.toUpperCase())) {
                filteredCoautores.add(skin);
            }
        }
        return filteredCoautores;
    }
}
