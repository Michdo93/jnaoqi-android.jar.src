/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALTextToSpeech
/*     */   extends ALModule
/*     */ {
/*     */   public ALTextToSpeech(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadVoicePreference(String pPreferenceName) throws CallError, InterruptedException {
/*  27 */     if (this.isAsynchronous) {
/*  28 */       this.service.call("loadVoicePreference", new Object[] { pPreferenceName });
/*     */     } else {
/*  30 */       this.service.call("loadVoicePreference", new Object[] { pPreferenceName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _naoStoreApplicationInstalled(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  38 */     if (this.isAsynchronous) {
/*  39 */       this.service.call("_naoStoreApplicationInstalled", new Object[] { param1, param2, param3 });
/*     */     } else {
/*  41 */       this.service.call("_naoStoreApplicationInstalled", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getAvailableVoices() throws CallError, InterruptedException {
/*  50 */     return (List<String>)this.service.call("getAvailableVoices", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _pause() throws CallError, InterruptedException {
/*  58 */     if (this.isAsynchronous) {
/*  59 */       this.service.call("_pause", new Object[0]);
/*     */     } else {
/*  61 */       this.service.call("_pause", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _resume() throws CallError, InterruptedException {
/*  69 */     if (this.isAsynchronous) {
/*  70 */       this.service.call("_resume", new Object[0]);
/*     */     } else {
/*  72 */       this.service.call("_resume", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getVolume() throws CallError, InterruptedException {
/*  81 */     return (Float)this.service.call("getVolume", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _diagnosis() throws CallError, InterruptedException {
/*  89 */     if (this.isAsynchronous) {
/*  90 */       this.service.call("_diagnosis", new Object[0]);
/*     */     } else {
/*  92 */       this.service.call("_diagnosis", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _showVoiceSettings() throws CallError, InterruptedException {
/* 100 */     if (this.isAsynchronous) {
/* 101 */       this.service.call("_showVoiceSettings", new Object[0]);
/*     */     } else {
/* 103 */       this.service.call("_showVoiceSettings", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String locale() throws CallError, InterruptedException {
/* 112 */     return (String)this.service.call("locale", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setDefaultLanguage(String Language) throws CallError, InterruptedException {
/* 121 */     if (this.isAsynchronous) {
/* 122 */       this.service.call("_setDefaultLanguage", new Object[] { Language });
/*     */     } else {
/* 124 */       this.service.call("_setDefaultLanguage", new Object[] { Language }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLanguageDefaultVoice(String Language, String Voice) throws CallError, InterruptedException {
/* 134 */     if (this.isAsynchronous) {
/* 135 */       this.service.call("setLanguageDefaultVoice", new Object[] { Language, Voice });
/*     */     } else {
/* 137 */       this.service.call("setLanguageDefaultVoice", new Object[] { Language, Voice }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVolume(Float volume) throws CallError, InterruptedException {
/* 146 */     if (this.isAsynchronous) {
/* 147 */       this.service.call("setVolume", new Object[] { volume });
/*     */     } else {
/* 149 */       this.service.call("setVolume", new Object[] { volume }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableNotifications() throws CallError, InterruptedException {
/* 157 */     if (this.isAsynchronous) {
/* 158 */       this.service.call("enableNotifications", new Object[0]);
/*     */     } else {
/* 160 */       this.service.call("enableNotifications", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disableNotifications() throws CallError, InterruptedException {
/* 168 */     if (this.isAsynchronous) {
/* 169 */       this.service.call("disableNotifications", new Object[0]);
/*     */     } else {
/* 171 */       this.service.call("disableNotifications", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _naoStoreApplicationUninstalled(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 179 */     if (this.isAsynchronous) {
/* 180 */       this.service.call("_naoStoreApplicationUninstalled", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 182 */       this.service.call("_naoStoreApplicationUninstalled", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _enableFilter(Boolean enable) throws CallError, InterruptedException {
/* 191 */     if (this.isAsynchronous) {
/* 192 */       this.service.call("_enableFilter", new Object[] { enable });
/*     */     } else {
/* 194 */       this.service.call("_enableFilter", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 202 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 210 */     if (this.isAsynchronous) {
/* 211 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 213 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 221 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 229 */     if (this.isAsynchronous) {
/* 230 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 232 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 241 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 250 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 259 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 269 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 278 */     return this.service.call("getModuleHelp", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean wait(Integer id, Integer timeoutPeriod) throws CallError, InterruptedException {
/* 289 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 299 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 308 */     if (this.isAsynchronous) {
/* 309 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 311 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 320 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 330 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void say(String stringToSay) throws CallError, InterruptedException {
/* 339 */     if (this.isAsynchronous) {
/* 340 */       this.service.call("say", new Object[] { stringToSay });
/*     */     } else {
/* 342 */       this.service.call("say", new Object[] { stringToSay }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void say(String stringToSay, String language) throws CallError, InterruptedException {
/* 352 */     if (this.isAsynchronous) {
/* 353 */       this.service.call("say", new Object[] { stringToSay, language });
/*     */     } else {
/* 355 */       this.service.call("say", new Object[] { stringToSay, language }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sayToFile(String pStringToSay, String pFileName) throws CallError, InterruptedException {
/* 365 */     if (this.isAsynchronous) {
/* 366 */       this.service.call("sayToFile", new Object[] { pStringToSay, pFileName });
/*     */     } else {
/* 368 */       this.service.call("sayToFile", new Object[] { pStringToSay, pFileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sayToFileAndPlay(String pStringToSay) throws CallError, InterruptedException {
/* 377 */     if (this.isAsynchronous) {
/* 378 */       this.service.call("sayToFileAndPlay", new Object[] { pStringToSay });
/*     */     } else {
/* 380 */       this.service.call("sayToFileAndPlay", new Object[] { pStringToSay }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAll() throws CallError, InterruptedException {
/* 388 */     if (this.isAsynchronous) {
/* 389 */       this.service.call("stopAll", new Object[0]);
/*     */     } else {
/* 391 */       this.service.call("stopAll", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLanguage(String pLanguage) throws CallError, InterruptedException {
/* 400 */     if (this.isAsynchronous) {
/* 401 */       this.service.call("setLanguage", new Object[] { pLanguage });
/*     */     } else {
/* 403 */       this.service.call("setLanguage", new Object[] { pLanguage }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLanguage() throws CallError, InterruptedException {
/* 412 */     return (String)this.service.call("getLanguage", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLanguageEncoding(String pLanguage) throws CallError, InterruptedException {
/* 422 */     return (String)this.service.call("getLanguageEncoding", new Object[] { pLanguage }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getAvailableLanguages() throws CallError, InterruptedException {
/* 431 */     return (List<String>)this.service.call("getAvailableLanguages", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getSupportedLanguages() throws CallError, InterruptedException {
/* 440 */     return (List<String>)this.service.call("getSupportedLanguages", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetSpeed() throws CallError, InterruptedException {
/* 449 */     if (this.isAsynchronous) {
/* 450 */       this.service.call("resetSpeed", new Object[0]);
/*     */     } else {
/* 452 */       this.service.call("resetSpeed", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String pEffectName, Float pEffectValue) throws CallError, InterruptedException {
/* 467 */     if (this.isAsynchronous) {
/* 468 */       this.service.call("setParameter", new Object[] { pEffectName, pEffectValue });
/*     */     } else {
/* 470 */       this.service.call("setParameter", new Object[] { pEffectName, pEffectValue }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getParameter(String pParameterName) throws CallError, InterruptedException {
/* 480 */     return (Float)this.service.call("getParameter", new Object[] { pParameterName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVoice(String pVoiceID) throws CallError, InterruptedException {
/* 489 */     if (this.isAsynchronous) {
/* 490 */       this.service.call("setVoice", new Object[] { pVoiceID });
/*     */     } else {
/* 492 */       this.service.call("setVoice", new Object[] { pVoiceID }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVoice() throws CallError, InterruptedException {
/* 501 */     return (String)this.service.call("getVoice", new Object[0]).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALTextToSpeech.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */