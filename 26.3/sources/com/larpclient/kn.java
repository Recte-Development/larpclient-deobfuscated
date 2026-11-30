package com.larpclient;

import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.io.IOException;
import java.util.List;

public interface kn {
   String getActiveProfile();

   List<String> listProfiles();

   boolean loadProfile(String var1);

   void saveCurrentAs(String var1, boolean var2) throws IOException;

   void duplicateProfile(String var1, String var2) throws IOException;

   void renameProfile(String var1, String var2) throws IOException;

   void deleteSavedProfile(String var1) throws IOException;

   void resetActiveProfile() throws IOException;

   JsonObject readSavedProfile(String var1) throws IOException;

   boolean profileExists(String var1);

   void importProfile(String var1, JsonObject var2, boolean var3, List<Module> var4) throws IOException;
}
