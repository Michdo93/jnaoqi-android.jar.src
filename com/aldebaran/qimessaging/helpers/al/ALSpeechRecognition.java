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
/*     */ public class ALSpeechRecognition
/*     */   extends ALModule
/*     */ {
/*     */   public ALSpeechRecognition(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLanguage() throws CallError, InterruptedException {
/*  27 */     return (String)this.service.call("getLanguage", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWordListAsVocabulary(List<String> vocabulary) throws CallError, InterruptedException {
/*  36 */     if (this.isAsynchronous) {
/*  37 */       this.service.call("setWordListAsVocabulary", new Object[] { vocabulary });
/*     */     } else {
/*  39 */       this.service.call("setWordListAsVocabulary", new Object[] { vocabulary }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAudioExpression(Boolean setOrNot) throws CallError, InterruptedException {
/*  48 */     if (this.isAsynchronous) {
/*  49 */       this.service.call("setAudioExpression", new Object[] { setOrNot });
/*     */     } else {
/*  51 */       this.service.call("setAudioExpression", new Object[] { setOrNot }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Boolean pause) throws CallError, InterruptedException {
/*  60 */     if (this.isAsynchronous) {
/*  61 */       this.service.call("pause", new Object[] { pause });
/*     */     } else {
/*  63 */       this.service.call("pause", new Object[] { pause }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void compile(String param1, String param2, String param3) throws CallError, InterruptedException {
/*  71 */     if (this.isAsynchronous) {
/*  72 */       this.service.call("compile", new Object[] { param1, param2, param3 });
/*     */     } else {
/*  74 */       this.service.call("compile", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLanguage(String languageName) throws CallError, InterruptedException {
/*  83 */     if (this.isAsynchronous) {
/*  84 */       this.service.call("setLanguage", new Object[] { languageName });
/*     */     } else {
/*  86 */       this.service.call("setLanguage", new Object[] { languageName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeContext(String contextName) throws CallError, InterruptedException {
/*  95 */     if (this.isAsynchronous) {
/*  96 */       this.service.call("removeContext", new Object[] { contextName });
/*     */     } else {
/*  98 */       this.service.call("removeContext", new Object[] { contextName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAllContext() throws CallError, InterruptedException {
/* 106 */     if (this.isAsynchronous) {
/* 107 */       this.service.call("removeAllContext", new Object[0]);
/*     */     } else {
/* 109 */       this.service.call("removeAllContext", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pushContexts() throws CallError, InterruptedException {
/* 117 */     if (this.isAsynchronous) {
/* 118 */       this.service.call("pushContexts", new Object[0]);
/*     */     } else {
/* 120 */       this.service.call("pushContexts", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void popContexts() throws CallError, InterruptedException {
/* 128 */     if (this.isAsynchronous) {
/* 129 */       this.service.call("popContexts", new Object[0]);
/*     */     } else {
/* 131 */       this.service.call("popContexts", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean saveContextSet(String saveName) throws CallError, InterruptedException {
/* 140 */     return (Boolean)this.service.call("saveContextSet", new Object[] { saveName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setDefaultLanguage(String pLanguage) throws CallError, InterruptedException {
/* 149 */     if (this.isAsynchronous) {
/* 150 */       this.service.call("_setDefaultLanguage", new Object[] { pLanguage });
/*     */     } else {
/* 152 */       this.service.call("_setDefaultLanguage", new Object[] { pLanguage }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void eraseContextSet(String saveName) throws CallError, InterruptedException {
/* 161 */     if (this.isAsynchronous) {
/* 162 */       this.service.call("eraseContextSet", new Object[] { saveName });
/*     */     } else {
/* 164 */       this.service.call("eraseContextSet", new Object[] { saveName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void activateRule(String contextName, String ruleName) throws CallError, InterruptedException {
/* 174 */     if (this.isAsynchronous) {
/* 175 */       this.service.call("activateRule", new Object[] { contextName, ruleName });
/*     */     } else {
/* 177 */       this.service.call("activateRule", new Object[] { contextName, ruleName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deactivateRule(String contextName, String ruleName) throws CallError, InterruptedException {
/* 187 */     if (this.isAsynchronous) {
/* 188 */       this.service.call("deactivateRule", new Object[] { contextName, ruleName });
/*     */     } else {
/* 190 */       this.service.call("deactivateRule", new Object[] { contextName, ruleName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void activateAllRules(String contextName) throws CallError, InterruptedException {
/* 199 */     if (this.isAsynchronous) {
/* 200 */       this.service.call("activateAllRules", new Object[] { contextName });
/*     */     } else {
/* 202 */       this.service.call("activateAllRules", new Object[] { contextName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deactivateAllRules(String contextName) throws CallError, InterruptedException {
/* 211 */     if (this.isAsynchronous) {
/* 212 */       this.service.call("deactivateAllRules", new Object[] { contextName });
/*     */     } else {
/* 214 */       this.service.call("deactivateAllRules", new Object[] { contextName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setContextParam(String contextName, String paramName, Float value) throws CallError, InterruptedException {
/* 225 */     if (this.isAsynchronous) {
/* 226 */       this.service.call("setContextParam", new Object[] { contextName, paramName, value });
/*     */     } else {
/* 228 */       this.service.call("setContextParam", new Object[] { contextName, paramName, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getContextParam(String contextName, String paramName) throws CallError, InterruptedException {
/* 239 */     return (Float)this.service.call("getContextParam", new Object[] { contextName, paramName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addWordListToSlot(String contextName, String slotName, List<String> wordList) throws CallError, InterruptedException {
/* 250 */     if (this.isAsynchronous) {
/* 251 */       this.service.call("addWordListToSlot", new Object[] { contextName, slotName, wordList });
/*     */     } else {
/* 253 */       this.service.call("addWordListToSlot", new Object[] { contextName, slotName, wordList }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeWordListFromSlot(String contextName, String slotName) throws CallError, InterruptedException {
/* 263 */     if (this.isAsynchronous) {
/* 264 */       this.service.call("removeWordListFromSlot", new Object[] { contextName, slotName });
/*     */     } else {
/* 266 */       this.service.call("removeWordListFromSlot", new Object[] { contextName, slotName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getRules(String contextName, String typeName) throws CallError, InterruptedException {
/* 276 */     return (List<String>)this.service.call("getRules", new Object[] { contextName, typeName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isFreeSpeechToTextAvailable() throws CallError, InterruptedException {
/* 285 */     return (Boolean)this.service.call("_isFreeSpeechToTextAvailable", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getAvailableLanguages() throws CallError, InterruptedException {
/* 294 */     return (List<String>)this.service.call("getAvailableLanguages", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _disableFreeSpeechToText() throws CallError, InterruptedException {
/* 302 */     if (this.isAsynchronous) {
/* 303 */       this.service.call("_disableFreeSpeechToText", new Object[0]);
/*     */     } else {
/* 305 */       this.service.call("_disableFreeSpeechToText", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _remoteConsumptionOk() throws CallError, InterruptedException {
/* 314 */     return (Integer)this.service.call("_remoteConsumptionOk", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadVocabulary(String vocabularyFile) throws CallError, InterruptedException {
/* 323 */     if (this.isAsynchronous) {
/* 324 */       this.service.call("loadVocabulary", new Object[] { vocabularyFile });
/*     */     } else {
/* 326 */       this.service.call("loadVocabulary", new Object[] { vocabularyFile }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _naoStoreApplicationInstalled(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 334 */     if (this.isAsynchronous) {
/* 335 */       this.service.call("_naoStoreApplicationInstalled", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 337 */       this.service.call("_naoStoreApplicationInstalled", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _naoStoreApplicationUninstalled(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 345 */     if (this.isAsynchronous) {
/* 346 */       this.service.call("_naoStoreApplicationUninstalled", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 348 */       this.service.call("_naoStoreApplicationUninstalled", new Object[] { param1, param2, param3 }).get();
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
/*     */   public void setParameter(String paramName, Float paramValue) throws CallError, InterruptedException {
/* 363 */     if (this.isAsynchronous) {
/* 364 */       this.service.call("setParameter", new Object[] { paramName, paramValue });
/*     */     } else {
/* 366 */       this.service.call("setParameter", new Object[] { paramName, paramValue }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _enableRealTimeThread(Boolean isRealTime) throws CallError, InterruptedException {
/* 375 */     if (this.isAsynchronous) {
/* 376 */       this.service.call("_enableRealTimeThread", new Object[] { isRealTime });
/*     */     } else {
/* 378 */       this.service.call("_enableRealTimeThread", new Object[] { isRealTime }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _silentNextBipOn() throws CallError, InterruptedException {
/* 386 */     if (this.isAsynchronous) {
/* 387 */       this.service.call("_silentNextBipOn", new Object[0]);
/*     */     } else {
/* 389 */       this.service.call("_silentNextBipOn", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getAudioExpression() throws CallError, InterruptedException {
/* 397 */     return (Boolean)this.service.call("getAudioExpression", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _enableAudioLogging(String path) throws CallError, InterruptedException {
/* 406 */     if (this.isAsynchronous) {
/* 407 */       this.service.call("_enableAudioLogging", new Object[] { path });
/*     */     } else {
/* 409 */       this.service.call("_enableAudioLogging", new Object[] { path }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getVersion() throws CallError, InterruptedException {
/* 418 */     return (String)this.service.call("_getVersion", new Object[0]).get();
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
/*     */   
/*     */   public void setParameter(String paramName, Boolean paramValue) throws CallError, InterruptedException {
/* 433 */     if (this.isAsynchronous) {
/* 434 */       this.service.call("setParameter", new Object[] { paramName, paramValue });
/*     */     } else {
/* 436 */       this.service.call("setParameter", new Object[] { paramName, paramValue }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getParameter(String paramName) throws CallError, InterruptedException {
/* 446 */     return (Float)this.service.call("getParameter", new Object[] { paramName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _enableFreeSpeechToText() throws CallError, InterruptedException {
/* 454 */     if (this.isAsynchronous) {
/* 455 */       this.service.call("_enableFreeSpeechToText", new Object[0]);
/*     */     } else {
/* 457 */       this.service.call("_enableFreeSpeechToText", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVocabulary(List<String> vocabulary, Boolean enabledWordSpotting) throws CallError, InterruptedException {
/* 467 */     if (this.isAsynchronous) {
/* 468 */       this.service.call("setVocabulary", new Object[] { vocabulary, enabledWordSpotting });
/*     */     } else {
/* 470 */       this.service.call("setVocabulary", new Object[] { vocabulary, enabledWordSpotting }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadContextSet(String saveName) throws CallError, InterruptedException {
/* 479 */     if (this.isAsynchronous) {
/* 480 */       this.service.call("loadContextSet", new Object[] { saveName });
/*     */     } else {
/* 482 */       this.service.call("loadContextSet", new Object[] { saveName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _silentNextBipOff() throws CallError, InterruptedException {
/* 490 */     if (this.isAsynchronous) {
/* 491 */       this.service.call("_silentNextBipOff", new Object[0]);
/*     */     } else {
/* 493 */       this.service.call("_silentNextBipOff", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addContext(String pathToLCFFile, String contextName) throws CallError, InterruptedException {
/* 503 */     if (this.isAsynchronous) {
/* 504 */       this.service.call("addContext", new Object[] { pathToLCFFile, contextName });
/*     */     } else {
/* 506 */       this.service.call("addContext", new Object[] { pathToLCFFile, contextName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 514 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 522 */     if (this.isAsynchronous) {
/* 523 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 525 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 533 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _systemSoundSetChanged() throws CallError, InterruptedException {
/* 541 */     if (this.isAsynchronous) {
/* 542 */       this.service.call("_systemSoundSetChanged", new Object[0]);
/*     */     } else {
/* 544 */       this.service.call("_systemSoundSetChanged", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 552 */     if (this.isAsynchronous) {
/* 553 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 555 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 564 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 573 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 582 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 592 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 601 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 612 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 622 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 631 */     if (this.isAsynchronous) {
/* 632 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 634 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 643 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 653 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name, Integer period, Float precision) throws CallError, InterruptedException {
/* 664 */     if (this.isAsynchronous) {
/* 665 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 667 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 676 */     if (this.isAsynchronous) {
/* 677 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 679 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 688 */     if (this.isAsynchronous) {
/* 689 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 691 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 701 */     if (this.isAsynchronous) {
/* 702 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 704 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 714 */     if (this.isAsynchronous) {
/* 715 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 717 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 726 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 735 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 745 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 755 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 764 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 773 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 782 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 791 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisualExpression(Boolean setOrNot) throws CallError, InterruptedException {
/* 800 */     if (this.isAsynchronous) {
/* 801 */       this.service.call("setVisualExpression", new Object[] { setOrNot });
/*     */     } else {
/* 803 */       this.service.call("setVisualExpression", new Object[] { setOrNot }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisualExpressionMode(Integer mode) throws CallError, InterruptedException {
/* 812 */     if (this.isAsynchronous) {
/* 813 */       this.service.call("setVisualExpressionMode", new Object[] { mode });
/*     */     } else {
/* 815 */       this.service.call("setVisualExpressionMode", new Object[] { mode }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALSpeechRecognition.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */