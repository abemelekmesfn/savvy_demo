package com.savvy.jsf;

import com.savvy.entity.GeneralAuditLog;
import com.savvy.jsf.util.JsfUtil;
import com.savvy.jsf.util.JsfUtil.PersistAction;
import com.savvy.session.GeneralAuditLogFacade;
import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named("generalAuditLogController")
@SessionScoped
public class GeneralAuditLogController implements Serializable {

    @EJB
    private com.savvy.session.GeneralAuditLogFacade ejbFacade;
    @EJB
    private com.savvy.session.AbstractFacadeQuery ejbFacade1;
    private List<GeneralAuditLog> items = null;
    private List<GeneralAuditLog> multiselectionItems = null;
    private List<GeneralAuditLog> createItems = null;
    private List<GeneralAuditLog> editItems = null;
    private List<GeneralAuditLog> filteredValues = null;
    private GeneralAuditLog selected;
    private GeneralAuditLog selected1;
    private GeneralAuditLog selected2 = new GeneralAuditLog();
    private String dataName = "GeneralAuditLog";
    protected int first;

    public GeneralAuditLogController() {
    }

    public int getFirst() {
        return first;
    }

    public void setFirst(int first) {
        this.first = first;
    }

    public String getDataName() {
        return this.dataName;
    }

    public void setDataName(final String dataName) {
        this.dataName = dataName;
    }

    public GeneralAuditLog getSelected() {
        return selected;
    }

    public void setSelected(GeneralAuditLog selected) {
        this.selected = selected;
    }

    public GeneralAuditLog getSelected1() {
        return selected1;
    }

    public void setSelected1(GeneralAuditLog selected1) {
        this.selected1 = selected1;
    }

    public GeneralAuditLog getSelected2() {
        return selected2;
    }

    public void setSelected2(GeneralAuditLog selected2) {
        this.selected2 = selected2;
    }

    public void cancelUpdate() {
        selected1 = null;

        editItems = null;
    }

    public void discard() {
        selected = null;
        for (GeneralAuditLog item : getCreateItems()) {
            if (item.getId() != null) {
                getFacade().remove(item);
            }

        }
        createItems = null;
        items = null;
        if (!JsfUtil.isValidationFailed()) {
            // Invalidate list of items to trigger re-query.
            JsfUtil.addSuccessMessage("All records are removed");
        }
    }

    public void cancelCreate() {
        selected = null;
        createItems = null;
        items = null;
    }

    public void refreshList() {
        items = null;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private GeneralAuditLogFacade getFacade() {
        return ejbFacade;
    }

    public GeneralAuditLog prepareCreate() {
        createItems = new ArrayList<>();

        int tempid = 1;

        selected = new GeneralAuditLog();
        selected.setTempId(tempid);

        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public GeneralAuditLog prepareCopy() {

        if (createItems == null) {
            createItems = new ArrayList<>();
        }
        selected = multiselectionItems.get(0);
        selected.setId(null);
        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public GeneralAuditLog prepareCreateInCreate() {

        selected1 = new GeneralAuditLog();
        createItems = preparingTempId(selected1, createItems);
        initializeEmbeddableKey();
        return selected1;
    }

    public GeneralAuditLog prepareCreate1() {
        selected = new GeneralAuditLog();
        int tempId = 0;
        for (GeneralAuditLog p : createItems) {
            if (p.getTempId() > tempId) {
                tempId = p.getTempId();
            }
        }
        selected.setTempId(tempId + 1);
        createItems.add(selected);
        return selected;
    }

    public GeneralAuditLog prepareCreateInEdit() {

        selected1 = new GeneralAuditLog();
        editItems = preparingTempId(selected1, editItems);
        initializeEmbeddableKey();
        return selected1;
    }

    public void prepareEdit() {
        editItems = new ArrayList<>();
        selected = multiselectionItems.get(0);
        editItems.add(selected);
    }

    public String saveAndClose(String linkName) {
        cancelUpdate();
        cancelCreate();
        linkName += ".xhtml?faces-redirect=true";
        return linkName;
    }

    public String saveAndAddNew(String linkName) {
        createItems = new ArrayList<>();
        createItems.add(new GeneralAuditLog());
        linkName += ".xhtml?faces-redirect=true";
        return linkName;
    }

    public String saveAndAddContinue(String linkName) {
        createItems = new ArrayList<>();
        createItems.add(selected);
        linkName += ".xhtml?faces-redirect=true";
        return linkName;
    }

    public void save() {

        for (GeneralAuditLog item : getCreateItems()) {
            if (item.getId() == null) {
                getFacade().create(item);
            } else {
                getFacade().edit(item);
            }
        }
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
            JsfUtil.addSuccessMessage("Saved");
        }
    }

    public void saveRow() {
        for (GeneralAuditLog item : getEditItems()) {
            if (item.getId() == null) {
                getFacade().create(item);
            } else {
                getFacade().edit(item);
            }

        }
        if (!JsfUtil.isValidationFailed()) {
            // Invalidate list of items to trigger re-query.
            JsfUtil.addSuccessMessage("Saved");
        }
    }

    public void saveInEdit() {

        for (GeneralAuditLog item : getEditItems()) {
            if (item.getId() == null) {
                getFacade().create(item);
            } else {
                getFacade().edit(item);
            }
        }
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
            JsfUtil.addSuccessMessage("Saved");
        }
    }

    public void createInEdit() {
        getFacade().create(selected1);
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE);
    }

    public void removeInCreate(GeneralAuditLog item) {

        if (item.getId() == null) {
            createItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            createItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeInEdit(GeneralAuditLog item) {

        if (item.getId() == null) {
            editItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            editItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeRecord(GeneralAuditLog item) {

        if (item.getId() != null) {
            getFacade().remove(item);
        }

    }

    public void removeList(List<GeneralAuditLog> aList) {

        if (aList != null && !aList.isEmpty()) {
            getFacade().removeCollection(aList);
        }

    }

    public void destroy() {
        persist(PersistAction.DELETE);
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
            multiselectionItems = null;
        }
    }

    public List<GeneralAuditLog> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
    }

    public void setItems(List<GeneralAuditLog> items) {
        this.items = items;
    }

    public List<GeneralAuditLog> getMultiselectionItems() {
        return multiselectionItems;
    }

    public void setMultiselectionItems(List<GeneralAuditLog> multiselectionItems) {
        this.multiselectionItems = multiselectionItems;
    }

    public List<GeneralAuditLog> getFilteredValues() {
        return filteredValues;
    }

    public void setFilteredValues(List<GeneralAuditLog> filteredValues) {
        this.filteredValues = filteredValues;
    }

    public List<GeneralAuditLog> getCreateItems() {
        if (createItems == null) {
            createItems = getFacade().findAll();
        }
        return createItems;
    }

    public void setCreateItems(List<GeneralAuditLog> createItems) {
        this.createItems = createItems;
    }

    public List<GeneralAuditLog> getEditItems() {
        if (editItems == null) {
            editItems = getFacade().findAll();
        }
        return editItems;
    }

    public void setEditItems(List<GeneralAuditLog> editItems) {
        this.editItems = editItems;
    }

    private List<GeneralAuditLog> preparingTempId(GeneralAuditLog item, List<GeneralAuditLog> aList) {
        int tempId = 0;
        if (!aList.isEmpty()) {
            for (GeneralAuditLog itm : aList) {
                if (itm.getTempId() != null && itm.getTempId() > tempId) {
                    tempId = itm.getTempId();
                }
            }
        }
        tempId += 1;
        item.setTempId(tempId);
        aList.add(item);
        return aList;
    }

    private void persist(PersistAction persistAction) {
        if (!multiselectionItems.isEmpty()) {
            for (GeneralAuditLog item : multiselectionItems) {
                setEmbeddableKeys();
                try {
                    if (persistAction != PersistAction.DELETE) {
                        getFacade().edit(item);
                    } else {
                        getFacade().remove(item);
                    }

                } catch (EJBException ex) {
                    String msg = "";
                    Throwable cause = ex.getCause();
                    if (cause != null) {
                        msg = cause.getLocalizedMessage();
                    }
                    if (msg.length() > 0) {
                        JsfUtil.addErrorMessage(msg);
                    } else {
                        JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
                    }
                } catch (Exception ex) {
                    Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                    JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
                }
            }
        }
    }

    public GeneralAuditLog getGeneralAuditLog(Integer id) {
        return getFacade().find(id);
    }

    public List<GeneralAuditLog> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<GeneralAuditLog> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = GeneralAuditLog.class)
    public static class GeneralAuditLogControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            GeneralAuditLogController controller = (GeneralAuditLogController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "generalAuditLogController");
            return controller.getGeneralAuditLog(getKey(value));
        }

        Integer getKey(String value) {
            Integer key;
            key = Integer.valueOf(value);
            return key;
        }

        String getStringKey(Integer value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value);
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof GeneralAuditLog) {
                GeneralAuditLog o = (GeneralAuditLog) object;
                return getStringKey(o.getId());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), GeneralAuditLog.class.getName()});
                return null;
            }
        }

    }

}
