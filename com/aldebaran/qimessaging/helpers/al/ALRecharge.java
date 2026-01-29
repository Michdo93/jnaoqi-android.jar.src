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
/*     */ public class ALRecharge
/*     */   extends ALModule
/*     */ {
/*     */   public ALRecharge(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _eventBatteryChargingCallback(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  26 */     if (this.isAsynchronous) {
/*  27 */       this.service.call("_eventBatteryChargingCallback", new Object[] { param1, param2, param3 });
/*     */     } else {
/*  29 */       this.service.call("_eventBatteryChargingCallback", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _eventTrackerTargetLostCallback() throws CallError, InterruptedException {
/*  37 */     if (this.isAsynchronous) {
/*  38 */       this.service.call("_eventTrackerTargetLostCallback", new Object[0]);
/*     */     } else {
/*  40 */       this.service.call("_eventTrackerTargetLostCallback", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _eventMoveFailedCallback() throws CallError, InterruptedException {
/*  48 */     if (this.isAsynchronous) {
/*  49 */       this.service.call("_eventMoveFailedCallback", new Object[0]);
/*     */     } else {
/*  51 */       this.service.call("_eventMoveFailedCallback", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _eventBatteryConnectedToChargingStationCallback(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  59 */     if (this.isAsynchronous) {
/*  60 */       this.service.call("_eventBatteryConnectedToChargingStationCallback", new Object[] { param1, param2, param3 });
/*     */     } else {
/*  62 */       this.service.call("_eventBatteryConnectedToChargingStationCallback", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _eventTrackerActiveTargetChangedCallback(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  70 */     if (this.isAsynchronous) {
/*  71 */       this.service.call("_eventTrackerActiveTargetChangedCallback", new Object[] { param1, param2, param3 });
/*     */     } else {
/*  73 */       this.service.call("_eventTrackerActiveTargetChangedCallback", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  81 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  89 */     if (this.isAsynchronous) {
/*  90 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  92 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 100 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 108 */     if (this.isAsynchronous) {
/* 109 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 111 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 120 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 129 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 138 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 148 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 157 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 168 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 178 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 187 */     if (this.isAsynchronous) {
/* 188 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 190 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 199 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 209 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void goToStation() throws CallError, InterruptedException {
/* 217 */     if (this.isAsynchronous) {
/* 218 */       this.service.call("goToStation", new Object[0]);
/*     */     } else {
/* 220 */       this.service.call("goToStation", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void leaveStation() throws CallError, InterruptedException {
/* 228 */     if (this.isAsynchronous) {
/* 229 */       this.service.call("leaveStation", new Object[0]);
/*     */     } else {
/* 231 */       this.service.call("leaveStation", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> getStationPosition() throws CallError, InterruptedException {
/* 239 */     return (List<Float>)this.service.call("getStationPosition", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAll() throws CallError, InterruptedException {
/* 247 */     if (this.isAsynchronous) {
/* 248 */       this.service.call("stopAll", new Object[0]);
/*     */     } else {
/* 250 */       this.service.call("stopAll", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe() throws CallError, InterruptedException {
/* 258 */     if (this.isAsynchronous) {
/* 259 */       this.service.call("subscribe", new Object[0]);
/*     */     } else {
/* 261 */       this.service.call("subscribe", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe() throws CallError, InterruptedException {
/* 269 */     if (this.isAsynchronous) {
/* 270 */       this.service.call("unsubscribe", new Object[0]);
/*     */     } else {
/* 272 */       this.service.call("unsubscribe", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getStatus() throws CallError, InterruptedException {
/* 280 */     return (Integer)this.service.call("getStatus", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object lookForStation() throws CallError, InterruptedException {
/* 288 */     return this.service.call("lookForStation", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean moveInFrontOfStation() throws CallError, InterruptedException {
/* 296 */     return (Boolean)this.service.call("moveInFrontOfStation", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean dockOnStation() throws CallError, InterruptedException {
/* 304 */     return (Boolean)this.service.call("dockOnStation", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float _getConfidenceIndex() throws CallError, InterruptedException {
/* 312 */     return (Float)this.service.call("_getConfidenceIndex", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setUseMoveALTracker(Boolean param1) throws CallError, InterruptedException {
/* 320 */     if (this.isAsynchronous) {
/* 321 */       this.service.call("_setUseMoveALTracker", new Object[] { param1 });
/*     */     } else {
/* 323 */       this.service.call("_setUseMoveALTracker", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _updateStationDetection(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 331 */     if (this.isAsynchronous) {
/* 332 */       this.service.call("_updateStationDetection", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 334 */       this.service.call("_updateStationDetection", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _eventTrackerSearcherLoopCallback() throws CallError, InterruptedException {
/* 342 */     if (this.isAsynchronous) {
/* 343 */       this.service.call("_eventTrackerSearcherLoopCallback", new Object[0]);
/*     */     } else {
/* 345 */       this.service.call("_eventTrackerSearcherLoopCallback", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _eventTrackerTargetReachedCallback() throws CallError, InterruptedException {
/* 353 */     if (this.isAsynchronous) {
/* 354 */       this.service.call("_eventTrackerTargetReachedCallback", new Object[0]);
/*     */     } else {
/* 356 */       this.service.call("_eventTrackerTargetReachedCallback", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALRecharge.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */