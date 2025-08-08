package com.savvy.jsf;

import com.savvy.entity.AssetAccountBalancesFile;
import com.savvy.jsf.util.JsfUtil;
import com.savvy.jsf.util.JsfUtil.PersistAction;
import com.savvy.session.AbstractFacadeQuery;
import com.savvy.session.AssetAccountBalancesFileFacade;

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

@Named("assetAccountBalancesFileController")
@SessionScoped
public class AssetAccountBalancesFileController implements Serializable {

    @EJB
    private com.savvy.session.AssetAccountBalancesFileFacade ejbFacade;
    @EJB
    private AbstractFacadeQuery ejbFacade1;
    private List<AssetAccountBalancesFile> items = null;
    private List<AssetAccountBalancesFile> multiselectionItems = null;
    private List<AssetAccountBalancesFile> createItems = null;
    private List<AssetAccountBalancesFile> editItems = null;
    private List<AssetAccountBalancesFile> filteredValues = null;
    private AssetAccountBalancesFile selected;
    private AssetAccountBalancesFile selected1;
    private AssetAccountBalancesFile selected2 = new AssetAccountBalancesFile();
    private String dataName = "AssetAccountBalancesFile";
    protected int first;

    public AssetAccountBalancesFileController() {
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

    public AssetAccountBalancesFile getSelected() {
        return selected;
    }

    public void setSelected(AssetAccountBalancesFile selected) {
        this.selected = selected;
    }

    public AssetAccountBalancesFile getSelected1() {
        return selected1;
    }

    public void setSelected1(AssetAccountBalancesFile selected1) {
        this.selected1 = selected1;
    }

    public AssetAccountBalancesFile getSelected2() {
        return selected2;
    }

    public void setSelected2(AssetAccountBalancesFile selected2) {
        this.selected2 = selected2;
    }

    public void cancelUpdate() {
        selected1 = null;

        editItems = null;
    }

    public void discard() {
        selected = null;
        for (AssetAccountBalancesFile item : getCreateItems()) {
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

    private AssetAccountBalancesFileFacade getFacade() {
        return ejbFacade;
    }

    public AssetAccountBalancesFile prepareCreate() {
        createItems = new ArrayList<>();

        int tempid = 1;

        selected = new AssetAccountBalancesFile();
        selected.setTempId(tempid);

        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public AssetAccountBalancesFile prepareCopy() {

        if (createItems == null) {
            createItems = new ArrayList<>();
        }
        selected = multiselectionItems.get(0);
        selected.setId(null);
        createItems.add(selected);
        initializeEmbeddableKey();
        return selected;
    }

    public AssetAccountBalancesFile prepareCreateInCreate() {

        selected1 = new AssetAccountBalancesFile();
        createItems = preparingTempId(selected1, createItems);
        initializeEmbeddableKey();
        return selected1;
    }

    public AssetAccountBalancesFile prepareCreate1() {
        selected = new AssetAccountBalancesFile();
        int tempId = 0;
        for (AssetAccountBalancesFile p : createItems) {
            if (p.getTempId() > tempId) {
                tempId = p.getTempId();
            }
        }
        selected.setTempId(tempId + 1);
        createItems.add(selected);
        return selected;
    }

    public AssetAccountBalancesFile prepareCreateInEdit() {

        selected1 = new AssetAccountBalancesFile();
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
        createItems.add(new AssetAccountBalancesFile());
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

        for (AssetAccountBalancesFile item : getCreateItems()) {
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
        for (AssetAccountBalancesFile item : getEditItems()) {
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

        for (AssetAccountBalancesFile item : getEditItems()) {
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

    public void removeInCreate(AssetAccountBalancesFile item) {

        if (item.getId() == null) {
            createItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            createItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeInEdit(AssetAccountBalancesFile item) {

        if (item.getId() == null) {
            editItems.removeIf(eachElement -> eachElement.getTempId().equals(item.getTempId()));
        } else {
            editItems.removeIf(eachElement -> eachElement.getId().equals(item.getId()));
            getFacade().remove(item);
        }

    }

    public void removeRecord(AssetAccountBalancesFile item) {

        if (item.getId() != null) {
            getFacade().remove(item);
        }

    }

    public void removeList(List<AssetAccountBalancesFile> aList) {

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

    public List<AssetAccountBalancesFile> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
    }

    public void setItems(List<AssetAccountBalancesFile> items) {
        this.items = items;
    }

    public List<AssetAccountBalancesFile> getMultiselectionItems() {
        return multiselectionItems;
    }

    public void setMultiselectionItems(List<AssetAccountBalancesFile> multiselectionItems) {
        this.multiselectionItems = multiselectionItems;
    }

    public List<AssetAccountBalancesFile> getFilteredValues() {
        return filteredValues;
    }

    public void setFilteredValues(List<AssetAccountBalancesFile> filteredValues) {
        this.filteredValues = filteredValues;
    }

    public List<AssetAccountBalancesFile> getCreateItems() {
        if (createItems == null) {
            createItems = getFacade().findAll();
        }
        return createItems;
    }

    public void setCreateItems(List<AssetAccountBalancesFile> createItems) {
        this.createItems = createItems;
    }

    public List<AssetAccountBalancesFile> getEditItems() {
        if (editItems == null) {
            editItems = getFacade().findAll();
        }
        return editItems;
    }

    public void setEditItems(List<AssetAccountBalancesFile> editItems) {
        this.editItems = editItems;
    }

    private List<AssetAccountBalancesFile> preparingTempId(AssetAccountBalancesFile item, List<AssetAccountBalancesFile> aList) {
        int tempId = 0;
        if (!aList.isEmpty()) {
            for (AssetAccountBalancesFile itm : aList) {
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
            for (AssetAccountBalancesFile item : multiselectionItems) {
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

    public AssetAccountBalancesFile getAssetAccountBalancesFile(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<AssetAccountBalancesFile> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<AssetAccountBalancesFile> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = AssetAccountBalancesFile.class)
    public static class AssetAccountBalancesFileControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            AssetAccountBalancesFileController controller = (AssetAccountBalancesFileController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "assetAccountBalancesFileController");
            return controller.getAssetAccountBalancesFile(getKey(value));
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
            if (object instanceof AssetAccountBalancesFile) {
                AssetAccountBalancesFile o = (AssetAccountBalancesFile) object;
                return getStringKey(o.getId());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), AssetAccountBalancesFile.class.getName()});
                return null;
            }
        }

    }

}
