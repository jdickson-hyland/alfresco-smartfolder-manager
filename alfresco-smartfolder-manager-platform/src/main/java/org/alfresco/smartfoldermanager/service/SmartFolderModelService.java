package org.alfresco.smartfoldermanager.service;

import org.alfresco.smartfoldermanager.model.ClassInfo;
import org.alfresco.smartfoldermanager.model.ModelInfo;
import org.alfresco.smartfoldermanager.model.PropertyInfo;

import java.util.List;

public interface SmartFolderModelService {

    List<ModelInfo> getDeployedModels();

    List<ClassInfo> getClassesForModel(String modelPrefix);

    List<PropertyInfo> getProperties(String classQNameString);
}
