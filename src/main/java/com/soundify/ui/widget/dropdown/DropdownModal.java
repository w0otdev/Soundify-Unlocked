package com.soundify.ui.widget.dropdown;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Consumer;

public final class DropdownModal {
   private final List<DropdownModal.Choice> choices;
   private final String selectedValue;
   private final Consumer<DropdownModal.Choice> onSelect;
   private final Set<String> selectedValues;

   public DropdownModal(Collection<String> var1, List<DropdownModal.Choice> var2, Consumer<DropdownModal.Choice> var3) {
      this.selectedValue = "";
      HashSet var5 = new HashSet();
      this.selectedValues = var5;
      if (var1 != null) {
         this.selectedValues.addAll(var1);
      }

      this.choices = List.copyOf(var2);
      this.onSelect = var3;
   }

   public DropdownModal(String var1, List<DropdownModal.Choice> var2, Consumer<DropdownModal.Choice> var3) {
      if (var1 == null) {
         var1 = "";
      }

      this.selectedValue = var1;
      HashSet var5 = new HashSet();
      this.selectedValues = var5;
      if (!this.selectedValue.isBlank()) {
         this.selectedValues.add(this.selectedValue);
      }

      this.choices = List.copyOf(var2);
      this.onSelect = var3;
   }

   public boolean isSelected(String var1) {
      return this.selectedValues.contains(var1);
   }

   public float hoverProgress(String var1, boolean var2, long var3) {
      float var5;
      if (var2) {
         var5 = 1.0F;
      } else {
         var5 = 0.0F;
      }

      return var5;
   }

   public String selectedValue() {
      return this.selectedValue;
   }

   public void toggleSelection(String var1) {
      if (!this.selectedValues.add(var1)) {
         this.selectedValues.remove(var1);
      }
   }

   public List<DropdownModal.Choice> choices() {
      return this.choices;
   }

   public Set<String> selectedValues() {
      return Set.copyOf(this.selectedValues);
   }

   public void select(DropdownModal.Choice var1) {
      this.onSelect.accept(var1);
   }

   public record Choice(String value, String label) {
      static {

      }
   }
}
