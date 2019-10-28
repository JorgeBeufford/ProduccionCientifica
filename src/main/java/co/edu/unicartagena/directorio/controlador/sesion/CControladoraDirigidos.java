package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CTutoria;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuTutoriaEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioTutoria;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraDirigidos")
@SessionScoped
public class CControladoraDirigidos extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CTutoriaFacade ejbFacadeTutorias;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioTutoriaFacade ejbFacadeUsuarioTutoria;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuTutoriaEspecialidadFacade ejbFacadeTutoriaEspecialidad;
    
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CuUsuarioTutoria> items = null;
    private List<CTutoria> tutorias = null;
    private CTutoria tutoria;
    private CTutoria selected;
    private List<CUsuario> coautores;
    private boolean renderCreate = true;
    private boolean renderEdit = false;
    
    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.tutoria = new CTutoria();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
    }

    public List<CuUsuarioTutoria> getItems() {
        if (items == null) {
            items = ejbFacadeUsuarioTutoria.tutoriasUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuUsuarioTutoria> items) {
        this.items = items;
    }

    public CTutoria getTutoria() {
        return tutoria;
    }

    public void setTutoria(CTutoria tutoria) {
        this.tutoria = tutoria;
    }

    public CTutoria getSelected() {
        return selected;
    }

    public void setSelected(CTutoria selected) {
        this.selected = selected;
    }

    public List<CTutoria> getTutorias() {
        this.tutorias = new ArrayList<>();
        for (CuUsuarioTutoria item : getItems()) {
            this.tutorias.add(item.getIdTutoriaUT());
        }
        return tutorias;
    }

    public void setTutorias(List<CTutoria> tutorias) {
        this.tutorias = tutorias;
    }

    public List<CUsuario> getCoautores() {
        return coautores;
    }

    public void setCoautores(List<CUsuario> coautores) {
        this.coautores = coautores;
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

    public void crear() {
        this.tutoria.setIdTutoria(ejbFacadeTutorias.maximoValor() + 1);
        List<CuUsuarioTutoria> uniones = new ArrayList<>();
        CuUsuarioTutoria usuarioTutoria = new CuUsuarioTutoria();
        List<CuTutoriaEspecialidad> unionesEspecialidad = new ArrayList<>();
        int j = 0, k = 0;

        usuarioTutoria.setIdUT(ejbFacadeUsuarioTutoria.maximoValor() + 1);
        usuarioTutoria.setIdUsuarioUT(this.usuario);
        usuarioTutoria.setIdTutoriaUT(this.tutoria);
        uniones.add(usuarioTutoria);

        if (coautores != null) {
            for (CUsuario coautore : coautores) {
                uniones.add(new CuUsuarioTutoria(usuarioTutoria.getIdUT() + 1 + j, true, this.tutoria, coautore));

            }
        }

        String Coautores = "";
        for (int i = 0; i < uniones.size(); i++) {
            Coautores = Coautores.concat(uniones.get(i).getIdUsuarioUT().getNombreCitaciones());
            if (i != uniones.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }
        Coautores = Coautores.concat(".");
        tutoria.setCoautores(Coautores);
        
        for (CEspecialidad especiales : especialidades) {
            unionesEspecialidad.add(new CuTutoriaEspecialidad(ejbFacadeTutoriaEspecialidad.maximoValor() + 1 + k, especiales, tutoria));
            k++;
        }
        
        this.ejbFacadeTutorias.create(tutoria);
        
        for (CuTutoriaEspecialidad unionesEspeciales : unionesEspecialidad) {
            this.ejbFacadeTutoriaEspecialidad.create(unionesEspeciales);
        }
        
        for (CuUsuarioTutoria unione : uniones) {
            this.ejbFacadeUsuarioTutoria.create(unione);
        }

        this.tutoria = new CTutoria();
        this.especialidades = new ArrayList<>();
        this.items = null;
        coautores = null;

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "El trabajo dirigido/tutoría fue creado exitosamente", "El trabajo dirigido/tutoría fue creado exitosamente");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() {
        this.ejbFacadeTutorias.edit(this.selected);
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Trabajo dirigido/tutoría actualizado", "Trabajo dirigido/tutoría actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        this.ejbFacadeTutorias.remove(this.selected);
        items = null;
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Trabajo dirigido/tutoría eliminado", "Trabajo dirigido/tutoría eliminado");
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
