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
/*     */ public class ALDarknessDetection
/*     */   extends ALModule
/*     */ {
/*     */   public ALDarknessDetection(Session session) {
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
/*     */   
/*     */   public Integer getDarknessThreshold() throws CallError, InterruptedException {
/*  57 */     return (Integer)this.service.call("getDarknessThreshold", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String paramName, Object value) throws CallError, InterruptedException {
/*  67 */     if (this.isAsynchronous) {
/*  68 */       this.service.call("setParameter", new Object[] { paramName, value });
/*     */     } else {
/*  70 */       this.service.call("setParameter", new Object[] { paramName, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getFrameRate() throws CallError, InterruptedException {
/*  79 */     return (Integer)this.service.call("getFrameRate", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getActiveCamera() throws CallError, InterruptedException {
/*  88 */     return (Integer)this.service.call("getActiveCamera", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isPaused() throws CallError, InterruptedException {
/*  97 */     return (Boolean)this.service.call("isPaused", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setActiveCamera(Integer cameraId) throws CallError, InterruptedException {
/* 107 */     return (Boolean)this.service.call("setActiveCamera", new Object[] { cameraId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcessing() throws CallError, InterruptedException {
/* 116 */     return (Boolean)this.service.call("isProcessing", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Boolean paused) throws CallError, InterruptedException {
/* 125 */     if (this.isAsynchronous) {
/* 126 */       this.service.call("pause", new Object[] { paused });
/*     */     } else {
/* 128 */       this.service.call("pause", new Object[] { paused }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDarknessThreshold(Integer threshold) throws CallError, InterruptedException {
/* 137 */     if (this.isAsynchronous) {
/* 138 */       this.service.call("setDarknessThreshold", new Object[] { threshold });
/*     */     } else {
/* 140 */       this.service.call("setDarknessThreshold", new Object[] { threshold }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 148 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 156 */     if (this.isAsynchronous) {
/* 157 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 159 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 167 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 175 */     if (this.isAsynchronous) {
/* 176 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 178 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 187 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 196 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 205 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 215 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 224 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 235 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 245 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 254 */     if (this.isAsynchronous) {
/* 255 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 257 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 266 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 276 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/* 287 */     if (this.isAsynchronous) {
/* 288 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 290 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 299 */     if (this.isAsynchronous) {
/* 300 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 302 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 311 */     if (this.isAsynchronous) {
/* 312 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 314 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 324 */     if (this.isAsynchronous) {
/* 325 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 327 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 337 */     if (this.isAsynchronous) {
/* 338 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 340 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 349 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 358 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 368 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 378 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 387 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 396 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 405 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 414 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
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
/* 425 */     return (Boolean)this.service.call("setFrameRate", new Object[] { subscriberName, framerate }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setFrameRate(Integer framerate) throws CallError, InterruptedException {
/* 435 */     return (Boolean)this.service.call("setFrameRate", new Object[] { framerate }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALDarknessDetection.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */