package com.soundify.ui.config;

import java.util.Map;
import java.util.Random;
import java.util.Set;

record ConfigNavigationState(
   boolean libraryTab,
   boolean profilesTab,
   boolean settingsTab,
   int categoryIndex,
   int rightScroll,
   int sidebarScroll,
   String searchQuery,
   Map<String, String> categoryQueries,
   Map<String, Integer> categoryScrolls,
   Set<String> filters
) {
}
