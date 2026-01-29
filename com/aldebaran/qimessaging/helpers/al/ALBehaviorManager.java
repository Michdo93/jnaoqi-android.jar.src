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
/*     */ public class ALBehaviorManager
/*     */   extends ALModule
/*     */ {
/*     */   public ALBehaviorManager(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getTagList() throws CallError, InterruptedException {
/*  27 */     return (List<String>)this.service.call("getTagList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addDefaultBehavior(String behavior) throws CallError, InterruptedException {
/*  36 */     if (this.isAsynchronous) {
/*  37 */       this.service.call("addDefaultBehavior", new Object[] { behavior });
/*     */     } else {
/*  39 */       this.service.call("addDefaultBehavior", new Object[] { behavior }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isBehaviorRunning(String behavior) throws CallError, InterruptedException {
/*  49 */     return (Boolean)this.service.call("isBehaviorRunning", new Object[] { behavior }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getDefaultBehaviors() throws CallError, InterruptedException {
/*  58 */     return (List<String>)this.service.call("getDefaultBehaviors", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playDefaultProject() throws CallError, InterruptedException {
/*  66 */     if (this.isAsynchronous) {
/*  67 */       this.service.call("playDefaultProject", new Object[0]);
/*     */     } else {
/*  69 */       this.service.call("playDefaultProject", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getRunningBehaviors() throws CallError, InterruptedException {
/*  78 */     return (List<String>)this.service.call("getRunningBehaviors", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getBehaviorFrameManagerId(String name) throws CallError, InterruptedException {
/*  87 */     return (String)this.service.call("_getBehaviorFrameManagerId", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String resolveBehaviorName(String name) throws CallError, InterruptedException {
/*  97 */     return (String)this.service.call("resolveBehaviorName", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getLoadedBehaviors() throws CallError, InterruptedException {
/* 106 */     return (List<String>)this.service.call("getLoadedBehaviors", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getBehaviorTags(String behavior) throws CallError, InterruptedException {
/* 116 */     return (List<String>)this.service.call("getBehaviorTags", new Object[] { behavior }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBehaviorNature(String behavior) throws CallError, InterruptedException {
/* 126 */     return (String)this.service.call("getBehaviorNature", new Object[] { behavior }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isBehaviorLoaded(String behavior) throws CallError, InterruptedException {
/* 136 */     return (Boolean)this.service.call("isBehaviorLoaded", new Object[] { behavior }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getBehaviorRelativePath(String behaviorId) throws CallError, InterruptedException {
/* 146 */     return (String)this.service.call("_getBehaviorRelativePath", new Object[] { behaviorId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getPackageUid(String behaviorId) throws CallError, InterruptedException {
/* 156 */     return (String)this.service.call("_getPackageUid", new Object[] { behaviorId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeDefaultBehavior(String behavior) throws CallError, InterruptedException {
/* 165 */     if (this.isAsynchronous) {
/* 166 */       this.service.call("removeDefaultBehavior", new Object[] { behavior });
/*     */     } else {
/* 168 */       this.service.call("removeDefaultBehavior", new Object[] { behavior }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onDataChanged(String dataName, Object dataValue, String message) throws CallError, InterruptedException {
/* 179 */     if (this.isAsynchronous) {
/* 180 */       this.service.call("_onDataChanged", new Object[] { dataName, dataValue, message });
/*     */     } else {
/* 182 */       this.service.call("_onDataChanged", new Object[] { dataName, dataValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 190 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 198 */     if (this.isAsynchronous) {
/* 199 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 201 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 209 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 217 */     if (this.isAsynchronous) {
/* 218 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 220 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 229 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 238 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 247 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 257 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 266 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 277 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 287 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 296 */     if (this.isAsynchronous) {
/* 297 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 299 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 308 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 318 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/*     */   public Boolean installBehavior(String localPath) throws CallError, InterruptedException {
/* 331 */     return (Boolean)this.service.call("installBehavior", new Object[] { localPath }).get();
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
/*     */   public Boolean installBehavior(String absolutePath, String localPath, Boolean overwrite) throws CallError, InterruptedException {
/* 345 */     return (Boolean)this.service.call("installBehavior", new Object[] { absolutePath, localPath, overwrite }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean preloadBehavior(String behavior) throws CallError, InterruptedException {
/* 355 */     return (Boolean)this.service.call("preloadBehavior", new Object[] { behavior }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startBehavior(String behavior) throws CallError, InterruptedException {
/* 364 */     if (this.isAsynchronous) {
/* 365 */       this.service.call("startBehavior", new Object[] { behavior });
/*     */     } else {
/* 367 */       this.service.call("startBehavior", new Object[] { behavior }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void runBehavior(String behavior) throws CallError, InterruptedException {
/* 376 */     if (this.isAsynchronous) {
/* 377 */       this.service.call("runBehavior", new Object[] { behavior });
/*     */     } else {
/* 379 */       this.service.call("runBehavior", new Object[] { behavior }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopBehavior(String behavior) throws CallError, InterruptedException {
/* 388 */     if (this.isAsynchronous) {
/* 389 */       this.service.call("stopBehavior", new Object[] { behavior });
/*     */     } else {
/* 391 */       this.service.call("stopBehavior", new Object[] { behavior }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAllBehaviors() throws CallError, InterruptedException {
/* 399 */     if (this.isAsynchronous) {
/* 400 */       this.service.call("stopAllBehaviors", new Object[0]);
/*     */     } else {
/* 402 */       this.service.call("stopAllBehaviors", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean removeBehavior(String behavior) throws CallError, InterruptedException {
/* 411 */     return (Boolean)this.service.call("removeBehavior", new Object[] { behavior }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isBehaviorInstalled(String name) throws CallError, InterruptedException {
/* 421 */     return (Boolean)this.service.call("isBehaviorInstalled", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isBehaviorPresent(String prefixedBehavior) throws CallError, InterruptedException {
/* 431 */     return (Boolean)this.service.call("isBehaviorPresent", new Object[] { prefixedBehavior }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getBehaviorNames() throws CallError, InterruptedException {
/* 440 */     return (List<String>)this.service.call("getBehaviorNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getUserBehaviorNames() throws CallError, InterruptedException {
/* 449 */     return (List<String>)this.service.call("getUserBehaviorNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getSystemBehaviorNames() throws CallError, InterruptedException {
/* 458 */     return (List<String>)this.service.call("getSystemBehaviorNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getInstalledBehaviors() throws CallError, InterruptedException {
/* 467 */     return (List<String>)this.service.call("getInstalledBehaviors", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getBehaviorsByTag(String tag) throws CallError, InterruptedException {
/* 477 */     return (List<String>)this.service.call("getBehaviorsByTag", new Object[] { tag }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALBehaviorManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */