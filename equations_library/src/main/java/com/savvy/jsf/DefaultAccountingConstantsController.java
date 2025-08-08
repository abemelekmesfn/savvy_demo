package com.savvy.jsf;

import com.savvy.entity.DefaultAccountingConstants;
import com.savvy.jsf.util.JsfUtil;
import com.savvy.jsf.util.JsfUtil.PersistAction;
import com.savvy.session.AbstractFacadeQuery;
import com.savvy.session.DefaultAccountingConstantsFacade;

import java.io.Serializable;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.component.UIComponent;
import java.util.ArrayList;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@Named("defaultAccountingConstantsController")
@SessionScoped
public class DefaultAccountingConstantsController implements Serializable {

    @EJB
    private com.savvy.session.DefaultAccountingConstantsFacade ejbFacade;
    @EJB
    private AbstractFacadeQuery ejbFacade1;
    private List<DefaultAccountingConstants> items = null;
    private List<DefaultAccountingConstants> multiselectionItems = null;
    private List<DefaultAccountingConstants> createItems = null;
    private List<DefaultAccountingConstants> editItems = null;
    private List<DefaultAccountingConstants> filteredValues = null;
    private DefaultAccountingConstants selected;
    private DefaultAccountingConstants selected1;
    private DefaultAccountingConstants selected2 = new DefaultAccountingConstants();
    private String dataName = "DefaultAccountingConstants";
    protected int first;

    public DefaultAccountingConstantsController() {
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

    public DefaultAccountingConstants getSelected() {
        return selected;
    }

    public void setSelected(DefaultAccountingConstants selected) {
        this.selected = selected;
    }

    public DefaultAccountingConstants getSelected1() {
        return selected1;
    }

    public void setSelected1(DefaultAccountingConstants selected1) {
        this.selected1 = selected1;
    }

    public DefaultAccountingConstants getSelected2() {
        return selected2;
    }

    public void setSelected2(DefaultAccountingConstants selected2) {
        this.selected2 = selected2;
    }

    public void cancelUpdate() {
        selected1 = null;

        editItems = null;
    }

    public void discard() {
        selected = null;
        for (DefaultAccountingConstants item : getCreateItems()) {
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

    private DefaultAccountingConstantsFacade getFacade() {
        return ejbFacade;
    }

    public DefaultAccountingConstants prepareCreate() {
        createItems = new ArrayList<>();

        int tempid = 1;

        selected = new DefaultAccountingConstants();
        selected.setTempId(tempid);

        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public DefaultAccountingConstants prepareCopy() {

        if (createItems == null) {
            createItems = new ArrayList<>();
        }
        selected = multiselectionItems.get(0);
        selected.setId(null);
        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public DefaultAccountingConstants prepareCreateInCreate() {

        selected1 = new DefaultAccountingConstants();
        createItems = preparingTempId(selected1, createItems);
        initializeEmbeddableKey();
        return selected1;
    }

    public DefaultAccountingConstants prepareCreate1() {
        selected = new DefaultAccountingConstants();
        int tempId = 0;
        for (DefaultAccountingConstants p : createItems) {
            if (p.getTempId() > tempId) {
                tempId = p.getTempId();
            }
        }
        selected.setTempId(tempId + 1);
        createItems.add(selected);
        return selected;
    }

    public DefaultAccountingConstants prepareCreateInEdit() {

        selected1 = new DefaultAccountingConstants();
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
        createItems.add(new DefaultAccountingConstants());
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

        for (DefaultAccountingConstants item : getCreateItems()) {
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
        for (DefaultAccountingConstants item : getEditItems()) {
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

        for (DefaultAccountingConstants item : getEditItems()) {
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

    public void removeInCreate(DefaultAccountingConstants item) {

        if (item.getId() == null) {
            createItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            createItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeInEdit(DefaultAccountingConstants item) {

        if (item.getId() == null) {
            editItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            editItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeRecord(DefaultAccountingConstants item) {

        if (item.getId() != null) {
            getFacade().remove(item);
        }

    }

    public void removeList(List<DefaultAccountingConstants> aList) {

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

    public List<DefaultAccountingConstants> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
    }

    public void setItems(List<DefaultAccountingConstants> items) {
        this.items = items;
    }

    public List<DefaultAccountingConstants> getMultiselectionItems() {
        return multiselectionItems;
    }

    public void setMultiselectionItems(List<DefaultAccountingConstants> multiselectionItems) {
        this.multiselectionItems = multiselectionItems;
    }

    public List<DefaultAccountingConstants> getFilteredValues() {
        return filteredValues;
    }

    public void setFilteredValues(List<DefaultAccountingConstants> filteredValues) {
        this.filteredValues = filteredValues;
    }

    public List<DefaultAccountingConstants> getCreateItems() {
        if (createItems == null) {
            createItems = getFacade().findAll();
        }
        return createItems;
    }

    public void setCreateItems(List<DefaultAccountingConstants> createItems) {
        this.createItems = createItems;
    }

    public List<DefaultAccountingConstants> getEditItems() {
        if (editItems == null) {
            editItems = getFacade().findAll();
        }
        return editItems;
    }

    public void setEditItems(List<DefaultAccountingConstants> editItems) {
        this.editItems = editItems;
    }

    private List<DefaultAccountingConstants> preparingTempId(DefaultAccountingConstants item, List<DefaultAccountingConstants> aList) {
        int tempId = 0;
        if (!aList.isEmpty()) {
            for (DefaultAccountingConstants itm : aList) {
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
            for (DefaultAccountingConstants item : multiselectionItems) {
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

    public DefaultAccountingConstants getDefaultAccountingConstants(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<DefaultAccountingConstants> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<DefaultAccountingConstants> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = DefaultAccountingConstants.class)
    public static class DefaultAccountingConstantsControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            DefaultAccountingConstantsController controller = (DefaultAccountingConstantsController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "defaultAccountingConstantsController");
            return controller.getDefaultAccountingConstants(getKey(value));
        }

        java.lang.Integer getKey(String value) {
            java.lang.Integer key;
            key = Integer.valueOf(value);
            return key;
        }

        String getStringKey(java.lang.Integer value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value);
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof DefaultAccountingConstants) {
                DefaultAccountingConstants o = (DefaultAccountingConstants) object;
                return getStringKey(o.getId());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), DefaultAccountingConstants.class.getName()});
                return null;
            }
        }

    }

}
