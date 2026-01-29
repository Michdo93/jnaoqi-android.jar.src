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
/*     */ public class ALResourceManager
/*     */   extends ALModule
/*     */ {
/*     */   public ALResourceManager(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createResourcesList(List<String> resourceGroupName, String resourceName) throws CallError, InterruptedException {
/*  28 */     if (this.isAsynchronous) {
/*  29 */       this.service.call("createResourcesList", new Object[] { resourceGroupName, resourceName });
/*     */     } else {
/*  31 */       this.service.call("createResourcesList", new Object[] { resourceGroupName, resourceName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object ownersGet() throws CallError, InterruptedException {
/*  39 */     return this.service.call("ownersGet", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getResources() throws CallError, InterruptedException {
/*  47 */     return this.service.call("getResources", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  55 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  63 */     if (this.isAsynchronous) {
/*  64 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  66 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  74 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/*  82 */     if (this.isAsynchronous) {
/*  83 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/*  85 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/*  94 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 103 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 112 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 122 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 131 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 142 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 152 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 161 */     if (this.isAsynchronous) {
/* 162 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 164 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 173 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 183 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/*     */   public void waitForResource(String resourceName, String ownerName, String callbackName, Integer timeoutSeconds) throws CallError, InterruptedException {
/* 195 */     if (this.isAsynchronous) {
/* 196 */       this.service.call("waitForResource", new Object[] { resourceName, ownerName, callbackName, timeoutSeconds });
/*     */     } else {
/* 198 */       this.service.call("waitForResource", new Object[] { resourceName, ownerName, callbackName, timeoutSeconds }).get();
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
/*     */   public void acquireResource(String resourceName, String moduleName, String callbackName, Integer timeoutSeconds) throws CallError, InterruptedException {
/* 210 */     if (this.isAsynchronous) {
/* 211 */       this.service.call("acquireResource", new Object[] { resourceName, moduleName, callbackName, timeoutSeconds });
/*     */     } else {
/* 213 */       this.service.call("acquireResource", new Object[] { resourceName, moduleName, callbackName, timeoutSeconds }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> waitForOptionalResourcesTree(List<String> param1, String param2, String param3, Integer param4, List<String> param5) throws CallError, InterruptedException {
/* 221 */     return (List<String>)this.service.call("waitForOptionalResourcesTree", new Object[] { param1, param2, param3, param4, param5 }).get();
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
/*     */   public void waitForResourcesTree(List<String> resourceName, String moduleName, String callbackName, Integer timeoutSeconds) throws CallError, InterruptedException {
/* 233 */     if (this.isAsynchronous) {
/* 234 */       this.service.call("waitForResourcesTree", new Object[] { resourceName, moduleName, callbackName, timeoutSeconds });
/*     */     } else {
/* 236 */       this.service.call("waitForResourcesTree", new Object[] { resourceName, moduleName, callbackName, timeoutSeconds }).get();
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
/*     */   public void acquireResourcesTree(List<String> resourceName, String moduleName, String callbackName, Integer timeoutSeconds) throws CallError, InterruptedException {
/* 248 */     if (this.isAsynchronous) {
/* 249 */       this.service.call("acquireResourcesTree", new Object[] { resourceName, moduleName, callbackName, timeoutSeconds });
/*     */     } else {
/* 251 */       this.service.call("acquireResourcesTree", new Object[] { resourceName, moduleName, callbackName, timeoutSeconds }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean areResourcesOwnedBy(List<String> resourceNameList, String ownerName) throws CallError, InterruptedException {
/* 262 */     return (Boolean)this.service.call("areResourcesOwnedBy", new Object[] { resourceNameList, ownerName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void releaseResource(String resourceName, String ownerName) throws CallError, InterruptedException {
/* 272 */     if (this.isAsynchronous) {
/* 273 */       this.service.call("releaseResource", new Object[] { resourceName, ownerName });
/*     */     } else {
/* 275 */       this.service.call("releaseResource", new Object[] { resourceName, ownerName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void releaseResources(List<String> resourceNames, String ownerName) throws CallError, InterruptedException {
/* 285 */     if (this.isAsynchronous) {
/* 286 */       this.service.call("releaseResources", new Object[] { resourceNames, ownerName });
/*     */     } else {
/* 288 */       this.service.call("releaseResources", new Object[] { resourceNames, ownerName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableStateResource(String resourceName, Boolean enabled) throws CallError, InterruptedException {
/* 298 */     if (this.isAsynchronous) {
/* 299 */       this.service.call("enableStateResource", new Object[] { resourceName, enabled });
/*     */     } else {
/* 301 */       this.service.call("enableStateResource", new Object[] { resourceName, enabled }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkStateResourceFree(List<String> resourceName) throws CallError, InterruptedException {
/* 310 */     return (Boolean)this.service.call("checkStateResourceFree", new Object[] { resourceName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean areResourcesFree(List<String> resourceNames) throws CallError, InterruptedException {
/* 320 */     return (Boolean)this.service.call("areResourcesFree", new Object[] { resourceNames }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isResourceFree(String resourceNames) throws CallError, InterruptedException {
/* 330 */     return (Boolean)this.service.call("isResourceFree", new Object[] { resourceNames }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createResource(String resourceName, String parentResourceName) throws CallError, InterruptedException {
/* 340 */     if (this.isAsynchronous) {
/* 341 */       this.service.call("createResource", new Object[] { resourceName, parentResourceName });
/*     */     } else {
/* 343 */       this.service.call("createResource", new Object[] { resourceName, parentResourceName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteResource(String resourceName, Boolean deleteChildResources) throws CallError, InterruptedException {
/* 353 */     if (this.isAsynchronous) {
/* 354 */       this.service.call("deleteResource", new Object[] { resourceName, deleteChildResources });
/*     */     } else {
/* 356 */       this.service.call("deleteResource", new Object[] { resourceName, deleteChildResources }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isInGroup(String resourceGroupName, String resourceName) throws CallError, InterruptedException {
/* 366 */     return (Boolean)this.service.call("isInGroup", new Object[] { resourceGroupName, resourceName }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALResourceManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */