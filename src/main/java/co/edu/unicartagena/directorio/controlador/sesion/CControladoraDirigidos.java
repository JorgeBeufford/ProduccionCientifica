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
import java.util.List;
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
    private co.edu.unicartagena.directorio.modelo.persistencia.CuTutoriaEspecialidadFacade ejbFacadeTutoriaEspecialidad;

    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CuUsuarioTutoria> items = null;
    private List<CTutoria> tutorias = null;
    private CTutoria tutoria;
    private CuUsuarioTutoria selected;
    private List<CUsuario> coautores;
    private boolean renderCreate = true;
    private boolean renderEdit = false;
    private String coautoresExternos;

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

    public CuUsuarioTutoria getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioTutoria selected) {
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

    public String getCoautoresExternos() {
        return coautoresExternos;
    }

    public void setCoautoresExternos(String coautoresExternos) {
        this.coautoresExternos = coautoresExternos;
    }

    @Override
    public boolean isRenderCreate() {
        return renderCreate;
    }

    @Override
    public void setRenderCreate(boolean renderCreate) {
        this.renderCreate = renderCreate;
    }

    @Override
    public boolean isRenderEdit() {
        return renderEdit;
    }

    @Override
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
        
        if (this.coautoresExternos != null) {
            Coautores += this.coautoresExternos;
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
        this.coautores = null;
        this.coautoresExternos = null;

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto registrado", "Producto Registrado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() {
        this.ejbFacadeTutorias.edit(this.selected.getIdTutoriaUT());
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Trabajo dirigido/tutorÃ­a actualizado", "Trabajo dirigido/tutorÃ­a actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        try {
            this.ejbFacadeUsuarioTutoria.remove(selected);

            CTutoria producto = this.ejbFacadeTutorias.find(this.selected.getIdTutoriaUT().getIdTutoria());

            List<CuUsuarioTutoria> usuarioTutorias = this.ejbFacadeUsuarioTutoria.usuariosTutoria(producto.getIdTutoria());
            if (!usuarioTutorias.isEmpty()) {
                String NuevosCoautores = "";
                for (int i = 0; i < usuarioTutorias.size(); i++) {
                    NuevosCoautores += usuarioTutorias.get(i).getIdUsuarioUT().getNombreCitaciones();
                    if (i != usuarioTutorias.size() - 1) {
                        NuevosCoautores += ", ";
                    }
                }
                producto.setCoautores(NuevosCoautores);
                this.ejbFacadeTutorias.edit(producto);
            } else {
                for (CuTutoriaEspecialidad cuTutoriaEspecialidadList : this.ejbFacadeTutoriaEspecialidad.especialidadesTutoria(producto.getIdTutoria())) {
                    this.ejbFacadeTutoriaEspecialidad.remove(cuTutoriaEspecialidadList);
                }

                this.ejbFacadeTutorias.remove(producto);
            }
            this.selected = null;
            items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Trabajo dirigido/tutoría eliminado", "Trabajo dirigido/tutoría eliminado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
            
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible eliminar trabajo dirigido/tutoría", "No es posible eliminar trabajo dirigido/tutoría");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
}
