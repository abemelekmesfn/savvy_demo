package com.savvy.jsf;

import com.savvy.entity.DepreciationPeriodSpreadRules;
import com.savvy.jsf.util.JsfUtil;
import com.savvy.jsf.util.JsfUtil.PersistAction;
import com.savvy.session.AbstractFacadeQuery;
import com.savvy.session.DepreciationPeriodSpreadRulesFacade;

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

@Named("depreciationPeriodSpreadRulesController")
@SessionScoped
public class DepreciationPeriodSpreadRulesController implements Serializable {

    @EJB
    private com.savvy.session.DepreciationPeriodSpreadRulesFacade ejbFacade;
    @EJB
    private AbstractFacadeQuery ejbFacade1;
    private List<DepreciationPeriodSpreadRules> items = null;
    private List<DepreciationPeriodSpreadRules> multiselectionItems = null;
    private List<DepreciationPeriodSpreadRules> createItems = null;
    private List<DepreciationPeriodSpreadRules> editItems = null;
    private List<DepreciationPeriodSpreadRules> filteredValues = null;
    private DepreciationPeriodSpreadRules selected;
    private DepreciationPeriodSpreadRules selected1;
    private DepreciationPeriodSpreadRules selected2 = new DepreciationPeriodSpreadRules();
    private String dataName = "DepreciationPeriodSpreadRules";
    protected int first;

    public DepreciationPeriodSpreadRulesController() {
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

    public DepreciationPeriodSpreadRules getSelected() {
        return selected;
    }

    public void setSelected(DepreciationPeriodSpreadRules selected) {
        this.selected = selected;
    }

    public DepreciationPeriodSpreadRules getSelected1() {
        return selected1;
    }

    public void setSelected1(DepreciationPeriodSpreadRules selected1) {
        this.selected1 = selected1;
    }

    public DepreciationPeriodSpreadRules getSelected2() {
        return selected2;
    }

    public void setSelected2(DepreciationPeriodSpreadRules selected2) {
        this.selected2 = selected2;
    }

    public void cancelUpdate() {
        selected1 = null;

        editItems = null;
    }

    public void discard() {
        selected = null;
        for (DepreciationPeriodSpreadRules item : getCreateItems()) {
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

    private DepreciationPeriodSpreadRulesFacade getFacade() {
        return ejbFacade;
    }

    public DepreciationPeriodSpreadRules prepareCreate() {
        createItems = new ArrayList<>();

        int tempid = 1;

        selected = new DepreciationPeriodSpreadRules();
        selected.setTempId(tempid);

        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public DepreciationPeriodSpreadRules prepareCopy() {

        if (createItems == null) {
            createItems = new ArrayList<>();
        }
        selected = multiselectionItems.get(0);
        selected.setId(null);
        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public DepreciationPeriodSpreadRules prepareCreateInCreate() {

        selected1 = new DepreciationPeriodSpreadRules();
        createItems = preparingTempId(selected1, createItems);
        initializeEmbeddableKey();
        return selected1;
    }

    public DepreciationPeriodSpreadRules prepareCreate1() {
        selected = new DepreciationPeriodSpreadRules();
        int tempId = 0;
        for (DepreciationPeriodSpreadRules p : createItems) {
            if (p.getTempId() > tempId) {
                tempId = p.getTempId();
            }
        }
        selected.setTempId(tempId + 1);
        createItems.add(selected);
        return selected;
    }

    public DepreciationPeriodSpreadRules prepareCreateInEdit() {

        selected1 = new DepreciationPeriodSpreadRules();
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
        createItems.add(new DepreciationPeriodSpreadRules());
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

        for (DepreciationPeriodSpreadRules item : getCreateItems()) {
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
        for (DepreciationPeriodSpreadRules item : getEditItems()) {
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

        for (DepreciationPeriodSpreadRules item : getEditItems()) {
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

    public void removeInCreate(DepreciationPeriodSpreadRules item) {

        if (item.getId() == null) {
            createItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            createItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeInEdit(DepreciationPeriodSpreadRules item) {

        if (item.getId() == null) {
            editItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            editItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeRecord(DepreciationPeriodSpreadRules item) {

        if (item.getId() != null) {
            getFacade().remove(item);
        }

    }

    public void removeList(List<DepreciationPeriodSpreadRules> aList) {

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

    public List<DepreciationPeriodSpreadRules> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
    }

    public void setItems(List<DepreciationPeriodSpreadRules> items) {
        this.items = items;
    }

    public List<DepreciationPeriodSpreadRules> getMultiselectionItems() {
        return multiselectionItems;
    }

    public void setMultiselectionItems(List<DepreciationPeriodSpreadRules> multiselectionItems) {
        this.multiselectionItems = multiselectionItems;
    }

    public List<DepreciationPeriodSpreadRules> getFilteredValues() {
        return filteredValues;
    }

    public void setFilteredValues(List<DepreciationPeriodSpreadRules> filteredValues) {
        this.filteredValues = filteredValues;
    }

    public List<DepreciationPeriodSpreadRules> getCreateItems() {
        if (createItems == null) {
            createItems = getFacade().findAll();
        }
        return createItems;
    }

    public void setCreateItems(List<DepreciationPeriodSpreadRules> createItems) {
        this.createItems = createItems;
    }

    public List<DepreciationPeriodSpreadRules> getEditItems() {
        if (editItems == null) {
            editItems = getFacade().findAll();
        }
        return editItems;
    }

    public void setEditItems(List<DepreciationPeriodSpreadRules> editItems) {
        this.editItems = editItems;
    }

    private List<DepreciationPeriodSpreadRules> preparingTempId(DepreciationPeriodSpreadRules item, List<DepreciationPeriodSpreadRules> aList) {
        int tempId = 0;
        if (!aList.isEmpty()) {
            for (DepreciationPeriodSpreadRules itm : aList) {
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
            for (DepreciationPeriodSpreadRules item : multiselectionItems) {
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

    public DepreciationPeriodSpreadRules getDepreciationPeriodSpreadRules(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<DepreciationPeriodSpreadRules> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<DepreciationPeriodSpreadRules> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = DepreciationPeriodSpreadRules.class)
    public static class DepreciationPeriodSpreadRulesControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            DepreciationPeriodSpreadRulesController controller = (DepreciationPeriodSpreadRulesController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "depreciationPeriodSpreadRulesController");
            return controller.getDepreciationPeriodSpreadRules(getKey(value));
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
            if (object instanceof DepreciationPeriodSpreadRules) {
                DepreciationPeriodSpreadRules o = (DepreciationPeriodSpreadRules) object;
                return getStringKey(o.getId());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), DepreciationPeriodSpreadRules.class.getName()});
                return null;
            }
        }

    }

}
