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
/*     */ public class ALVisionRecognition
/*     */   extends ALModule
/*     */ {
/*     */   public ALVisionRecognition(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getResolution() throws CallError, InterruptedException {
/*  27 */     return (Integer)this.service.call("getResolution", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _run() throws CallError, InterruptedException {
/*  35 */     if (this.isAsynchronous) {
/*  36 */       this.service.call("_run", new Object[0]);
/*     */     } else {
/*  38 */       this.service.call("_run", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setResolution(Integer resolution) throws CallError, InterruptedException {
/*  48 */     return (Boolean)this.service.call("setResolution", new Object[] { resolution }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearCurrentDatabase() throws CallError, InterruptedException {
/*  56 */     if (this.isAsynchronous) {
/*  57 */       this.service.call("clearCurrentDatabase", new Object[0]);
/*     */     } else {
/*  59 */       this.service.call("clearCurrentDatabase", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParam(String paramName, Object paramValue) throws CallError, InterruptedException {
/*  69 */     if (this.isAsynchronous) {
/*  70 */       this.service.call("setParam", new Object[] { paramName, paramValue });
/*     */     } else {
/*  72 */       this.service.call("setParam", new Object[] { paramName, paramValue }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String paramName, Object value) throws CallError, InterruptedException {
/*  82 */     if (this.isAsynchronous) {
/*  83 */       this.service.call("setParameter", new Object[] { paramName, value });
/*     */     } else {
/*  85 */       this.service.call("setParameter", new Object[] { paramName, value }).get();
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
/*     */   public Boolean learnFromFile(String filename, String name, List<String> tags, Boolean isWholeImage, Boolean forced) throws CallError, InterruptedException {
/*  99 */     return (Boolean)this.service.call("learnFromFile", new Object[] { filename, name, tags, isWholeImage, forced }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxOutObjs(Integer iMaxOutObjs) throws CallError, InterruptedException {
/* 108 */     if (this.isAsynchronous) {
/* 109 */       this.service.call("setMaxOutObjs", new Object[] { iMaxOutObjs });
/*     */     } else {
/* 111 */       this.service.call("setMaxOutObjs", new Object[] { iMaxOutObjs }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMaxOutObjs() throws CallError, InterruptedException {
/* 120 */     return (Integer)this.service.call("getMaxOutObjs", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getSize() throws CallError, InterruptedException {
/* 129 */     return (Integer)this.service.call("getSize", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _removeObject(String hash) throws CallError, InterruptedException {
/* 138 */     if (this.isAsynchronous) {
/* 139 */       this.service.call("_removeObject", new Object[] { hash });
/*     */     } else {
/* 141 */       this.service.call("_removeObject", new Object[] { hash }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getFrameRate() throws CallError, InterruptedException {
/* 150 */     return (Integer)this.service.call("getFrameRate", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getActiveCamera() throws CallError, InterruptedException {
/* 159 */     return (Integer)this.service.call("getActiveCamera", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isPaused() throws CallError, InterruptedException {
/* 168 */     return (Boolean)this.service.call("isPaused", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setActiveCamera(Integer cameraId) throws CallError, InterruptedException {
/* 178 */     return (Boolean)this.service.call("setActiveCamera", new Object[] { cameraId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcessing() throws CallError, InterruptedException {
/* 187 */     return (Boolean)this.service.call("isProcessing", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Boolean paused) throws CallError, InterruptedException {
/* 196 */     if (this.isAsynchronous) {
/* 197 */       this.service.call("pause", new Object[] { paused });
/*     */     } else {
/* 199 */       this.service.call("pause", new Object[] { paused }).get();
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
/*     */   public Boolean changeDatabase(String databasePath, String databaseName) throws CallError, InterruptedException {
/* 211 */     return (Boolean)this.service.call("changeDatabase", new Object[] { databasePath, databaseName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void detectFromFile(String image) throws CallError, InterruptedException {
/* 220 */     if (this.isAsynchronous) {
/* 221 */       this.service.call("detectFromFile", new Object[] { image });
/*     */     } else {
/* 223 */       this.service.call("detectFromFile", new Object[] { image }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getParam(String paramName) throws CallError, InterruptedException {
/* 233 */     return this.service.call("getParam", new Object[] { paramName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 241 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 249 */     if (this.isAsynchronous) {
/* 250 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 252 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 260 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 268 */     if (this.isAsynchronous) {
/* 269 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 271 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 280 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 289 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 298 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 308 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 317 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 328 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 338 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 347 */     if (this.isAsynchronous) {
/* 348 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 350 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 359 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 369 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/* 380 */     if (this.isAsynchronous) {
/* 381 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 383 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 392 */     if (this.isAsynchronous) {
/* 393 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 395 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 404 */     if (this.isAsynchronous) {
/* 405 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 407 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 417 */     if (this.isAsynchronous) {
/* 418 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 420 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 430 */     if (this.isAsynchronous) {
/* 431 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 433 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 442 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 451 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 461 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 471 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 480 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 489 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 498 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 507 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setFrameRate(String subscriberName, Integer framerate) throws CallError, InterruptedException {
/* 518 */     return (Boolean)this.service.call("setFrameRate", new Object[] { subscriberName, framerate }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setFrameRate(Integer framerate) throws CallError, InterruptedException {
/* 528 */     return (Boolean)this.service.call("setFrameRate", new Object[] { framerate }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALVisionRecognition.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */