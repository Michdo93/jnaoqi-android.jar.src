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
/*     */ public class ALLocalization
/*     */   extends ALModule
/*     */ {
/*     */   public ALLocalization(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer goToPosition(List<Float> param1) throws CallError, InterruptedException {
/*  26 */     return (Integer)this.service.call("goToPosition", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getRobotOrientation() throws CallError, InterruptedException {
/*  34 */     return this.service.call("getRobotOrientation", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> _launchLocalization() throws CallError, InterruptedException {
/*  42 */     return (List<Float>)this.service.call("_launchLocalization", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer goToHome() throws CallError, InterruptedException {
/*  50 */     return (Integer)this.service.call("goToHome", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _getSavingDirectories() throws CallError, InterruptedException {
/*  58 */     return (List<String>)this.service.call("_getSavingDirectories", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getLoadedDirectory() throws CallError, InterruptedException {
/*  66 */     return (String)this.service.call("_getLoadedDirectory", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object isInGivenZone(Float param1, Float param2, Float param3, Float param4) throws CallError, InterruptedException {
/*  74 */     return this.service.call("isInGivenZone", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _handlePush() throws CallError, InterruptedException {
/*  82 */     if (this.isAsynchronous) {
/*  83 */       this.service.call("_handlePush", new Object[0]);
/*     */     } else {
/*  85 */       this.service.call("_handlePush", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  93 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 101 */     if (this.isAsynchronous) {
/* 102 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 104 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 112 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 120 */     if (this.isAsynchronous) {
/* 121 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 123 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 132 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 141 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 150 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 160 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 169 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 180 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 190 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 199 */     if (this.isAsynchronous) {
/* 200 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 202 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 211 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 221 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMessageFromErrorCode(Integer param1) throws CallError, InterruptedException {
/* 229 */     return (String)this.service.call("getMessageFromErrorCode", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAll() throws CallError, InterruptedException {
/* 237 */     if (this.isAsynchronous) {
/* 238 */       this.service.call("stopAll", new Object[0]);
/*     */     } else {
/* 240 */       this.service.call("stopAll", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _safetyStop() throws CallError, InterruptedException {
/* 248 */     if (this.isAsynchronous) {
/* 249 */       this.service.call("_safetyStop", new Object[0]);
/*     */     } else {
/* 251 */       this.service.call("_safetyStop", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer learnHome() throws CallError, InterruptedException {
/* 259 */     return (Integer)this.service.call("learnHome", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isInCurrentHome() throws CallError, InterruptedException {
/* 267 */     return (Boolean)this.service.call("isInCurrentHome", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getCurrentPanoramaDescriptor() throws CallError, InterruptedException {
/* 275 */     return this.service.call("getCurrentPanoramaDescriptor", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getFrame(Integer param1, String param2) throws CallError, InterruptedException {
/* 283 */     return this.service.call("getFrame", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer clear(String pDirectory) throws CallError, InterruptedException {
/* 292 */     return (Integer)this.service.call("clear", new Object[] { pDirectory }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer load(String pDirectory) throws CallError, InterruptedException {
/* 301 */     return (Integer)this.service.call("load", new Object[] { pDirectory }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer save(String pDirectory) throws CallError, InterruptedException {
/* 310 */     return (Integer)this.service.call("save", new Object[] { pDirectory }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRelocalizationRequired() throws CallError, InterruptedException {
/* 318 */     return (Boolean)this.service.call("isRelocalizationRequired", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isDataAvailable() throws CallError, InterruptedException {
/* 326 */     return (Boolean)this.service.call("isDataAvailable", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> getRobotPosition() throws CallError, InterruptedException {
/* 334 */     return (List<Float>)this.service.call("getRobotPosition", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> getRobotPosition(Boolean param1) throws CallError, InterruptedException {
/* 342 */     return (List<Float>)this.service.call("getRobotPosition", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getRobotOrientation(Boolean param1) throws CallError, InterruptedException {
/* 350 */     return this.service.call("getRobotOrientation", new Object[] { param1 }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALLocalization.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */