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
/*     */ public class ALPeoplePerception
/*     */   extends ALModule
/*     */ {
/*     */   public ALPeoplePerception(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getTimeBeforePersonDisappears() throws CallError, InterruptedException {
/*  27 */     return (Float)this.service.call("getTimeBeforePersonDisappears", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isMovementDetectionEnabled() throws CallError, InterruptedException {
/*  36 */     return (Boolean)this.service.call("isMovementDetectionEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcessing() throws CallError, InterruptedException {
/*  45 */     return (Boolean)this.service.call("isProcessing", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFastModeEnabled(Boolean enable) throws CallError, InterruptedException {
/*  54 */     if (this.isAsynchronous) {
/*  55 */       this.service.call("setFastModeEnabled", new Object[] { enable });
/*     */     } else {
/*  57 */       this.service.call("setFastModeEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setGraphicalDisplayEnabled(Boolean enable) throws CallError, InterruptedException {
/*  66 */     if (this.isAsynchronous) {
/*  67 */       this.service.call("setGraphicalDisplayEnabled", new Object[] { enable });
/*     */     } else {
/*  69 */       this.service.call("setGraphicalDisplayEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMinimumBodyHeight() throws CallError, InterruptedException {
/*  78 */     return (Float)this.service.call("getMinimumBodyHeight", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMinimumBodyHeight(Float height) throws CallError, InterruptedException {
/*  87 */     if (this.isAsynchronous) {
/*  88 */       this.service.call("setMinimumBodyHeight", new Object[] { height });
/*     */     } else {
/*  90 */       this.service.call("setMinimumBodyHeight", new Object[] { height }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaximumBodyHeight(Float height) throws CallError, InterruptedException {
/*  99 */     if (this.isAsynchronous) {
/* 100 */       this.service.call("setMaximumBodyHeight", new Object[] { height });
/*     */     } else {
/* 102 */       this.service.call("setMaximumBodyHeight", new Object[] { height }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMovementDetectionEnabled(Boolean enable) throws CallError, InterruptedException {
/* 111 */     if (this.isAsynchronous) {
/* 112 */       this.service.call("setMovementDetectionEnabled", new Object[] { enable });
/*     */     } else {
/* 114 */       this.service.call("setMovementDetectionEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimeBeforePersonDisappears(Float seconds) throws CallError, InterruptedException {
/* 123 */     if (this.isAsynchronous) {
/* 124 */       this.service.call("setTimeBeforePersonDisappears", new Object[] { seconds });
/*     */     } else {
/* 126 */       this.service.call("setTimeBeforePersonDisappears", new Object[] { seconds }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimeBeforeVisiblePersonDisappears(Float seconds) throws CallError, InterruptedException {
/* 135 */     if (this.isAsynchronous) {
/* 136 */       this.service.call("setTimeBeforeVisiblePersonDisappears", new Object[] { seconds });
/*     */     } else {
/* 138 */       this.service.call("setTimeBeforeVisiblePersonDisappears", new Object[] { seconds }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMaximumBodyHeight() throws CallError, InterruptedException {
/* 147 */     return (Float)this.service.call("getMaximumBodyHeight", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setTimeBeforeMTMPruning(Float seconds) throws CallError, InterruptedException {
/* 156 */     if (this.isAsynchronous) {
/* 157 */       this.service.call("_setTimeBeforeMTMPruning", new Object[] { seconds });
/*     */     } else {
/* 159 */       this.service.call("_setTimeBeforeMTMPruning", new Object[] { seconds }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getDetectionMode() throws CallError, InterruptedException {
/* 168 */     return (String)this.service.call("_getDetectionMode", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFaceDetectionEnabled(Boolean enable) throws CallError, InterruptedException {
/* 177 */     if (this.isAsynchronous) {
/* 178 */       this.service.call("setFaceDetectionEnabled", new Object[] { enable });
/*     */     } else {
/* 180 */       this.service.call("setFaceDetectionEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getTimeBeforeVisiblePersonDisappears() throws CallError, InterruptedException {
/* 189 */     return (Float)this.service.call("getTimeBeforeVisiblePersonDisappears", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isFaceDetectionEnabled() throws CallError, InterruptedException {
/* 198 */     return (Boolean)this.service.call("isFaceDetectionEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMaximumDetectionRange() throws CallError, InterruptedException {
/* 207 */     return (Float)this.service.call("getMaximumDetectionRange", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isFastModeEnabled() throws CallError, InterruptedException {
/* 216 */     return (Boolean)this.service.call("isFastModeEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isGraphicalDisplayEnabled() throws CallError, InterruptedException {
/* 225 */     return (Boolean)this.service.call("isGraphicalDisplayEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetPopulation() throws CallError, InterruptedException {
/* 233 */     if (this.isAsynchronous) {
/* 234 */       this.service.call("resetPopulation", new Object[0]);
/*     */     } else {
/* 236 */       this.service.call("resetPopulation", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float _getTimeBeforeMTMPruning() throws CallError, InterruptedException {
/* 245 */     return (Float)this.service.call("_getTimeBeforeMTMPruning", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaximumDetectionRange(Float range) throws CallError, InterruptedException {
/* 254 */     if (this.isAsynchronous) {
/* 255 */       this.service.call("setMaximumDetectionRange", new Object[] { range });
/*     */     } else {
/* 257 */       this.service.call("setMaximumDetectionRange", new Object[] { range }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 265 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 273 */     if (this.isAsynchronous) {
/* 274 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 276 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 284 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 292 */     if (this.isAsynchronous) {
/* 293 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 295 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 304 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 313 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 322 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 332 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 341 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 352 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 362 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 371 */     if (this.isAsynchronous) {
/* 372 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 374 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 383 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 393 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/* 404 */     if (this.isAsynchronous) {
/* 405 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 407 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 416 */     if (this.isAsynchronous) {
/* 417 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 419 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 428 */     if (this.isAsynchronous) {
/* 429 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 431 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 441 */     if (this.isAsynchronous) {
/* 442 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 444 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 454 */     if (this.isAsynchronous) {
/* 455 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 457 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 466 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 475 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 485 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 495 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 504 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 513 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 522 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 531 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isPaused() throws CallError, InterruptedException {
/* 540 */     return (Boolean)this.service.call("isPaused", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Boolean status) throws CallError, InterruptedException {
/* 549 */     if (this.isAsynchronous) {
/* 550 */       this.service.call("pause", new Object[] { status });
/*     */     } else {
/* 552 */       this.service.call("pause", new Object[] { status }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALPeoplePerception.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */