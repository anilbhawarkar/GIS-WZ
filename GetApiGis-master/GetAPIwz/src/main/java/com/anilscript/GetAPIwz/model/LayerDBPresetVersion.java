package com.anilscript.GetAPIwz.model;

import java.util.List;

public class LayerDBPresetVersion {
  public String table_structure_updated_on;
  List<JobLayerDBPreset> LayerDBPresetList;

  public String getTable_structure_updated_on() {
    return table_structure_updated_on;
  }

  public void setTable_structure_updated_on(String table_structure_updated_on) {
    this.table_structure_updated_on = table_structure_updated_on;
  }

  public List<JobLayerDBPreset> getLayerDBPresetList() {
    return LayerDBPresetList;
  }

  public void setLayerDBPresetList(List<JobLayerDBPreset> layerDBPresetList) {
    LayerDBPresetList = layerDBPresetList;
  }
}
