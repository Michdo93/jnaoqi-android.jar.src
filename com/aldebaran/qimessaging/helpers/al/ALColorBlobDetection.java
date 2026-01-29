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
/*     */ public class ALColorBlobDetection
/*     */   extends ALModule
/*     */ {
/*     */   public ALColorBlobDetection(Session session) {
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
/*     */   
/*     */   public void setObjectProperties(Integer minSize, Float span) throws CallError, InterruptedException {
/*  58 */     if (this.isAsynchronous) {
/*  59 */       this.service.call("setObjectProperties", new Object[] { minSize, span });
/*     */     } else {
/*  61 */       this.service.call("setObjectProperties", new Object[] { minSize, span }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObjectProperties(Integer minSize, Float span, String shape) throws CallError, InterruptedException {
/*  72 */     if (this.isAsynchronous) {
/*  73 */       this.service.call("setObjectProperties", new Object[] { minSize, span, shape });
/*     */     } else {
/*  75 */       this.service.call("setObjectProperties", new Object[] { minSize, span, shape }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String paramName, Object value) throws CallError, InterruptedException {
/*  85 */     if (this.isAsynchronous) {
/*  86 */       this.service.call("setParameter", new Object[] { paramName, value });
/*     */     } else {
/*  88 */       this.service.call("setParameter", new Object[] { paramName, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getAutoExposure() throws CallError, InterruptedException {
/*  97 */     return (Boolean)this.service.call("getAutoExposure", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAutoExposure(Boolean mode) throws CallError, InterruptedException {
/* 106 */     if (this.isAsynchronous) {
/* 107 */       this.service.call("setAutoExposure", new Object[] { mode });
/*     */     } else {
/* 109 */       this.service.call("setAutoExposure", new Object[] { mode }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getFrameRate() throws CallError, InterruptedException {
/* 118 */     return (Integer)this.service.call("getFrameRate", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getActiveCamera() throws CallError, InterruptedException {
/* 127 */     return (Integer)this.service.call("getActiveCamera", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isPaused() throws CallError, InterruptedException {
/* 136 */     return (Boolean)this.service.call("isPaused", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setActiveCamera(Integer cameraId) throws CallError, InterruptedException {
/* 146 */     return (Boolean)this.service.call("setActiveCamera", new Object[] { cameraId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcessing() throws CallError, InterruptedException {
/* 155 */     return (Boolean)this.service.call("isProcessing", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Boolean paused) throws CallError, InterruptedException {
/* 164 */     if (this.isAsynchronous) {
/* 165 */       this.service.call("pause", new Object[] { paused });
/*     */     } else {
/* 167 */       this.service.call("pause", new Object[] { paused }).get();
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
/*     */   public void setColor(Integer r, Integer g, Integer b, Integer colorThres) throws CallError, InterruptedException {
/* 179 */     if (this.isAsynchronous) {
/* 180 */       this.service.call("setColor", new Object[] { r, g, b, colorThres });
/*     */     } else {
/* 182 */       this.service.call("setColor", new Object[] { r, g, b, colorThres }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getCircle() throws CallError, InterruptedException {
/* 191 */     return this.service.call("getCircle", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 199 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 207 */     if (this.isAsynchronous) {
/* 208 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 210 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 218 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 226 */     if (this.isAsynchronous) {
/* 227 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 229 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 238 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 247 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 256 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 266 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 275 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 286 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 296 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 305 */     if (this.isAsynchronous) {
/* 306 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 308 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 317 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 327 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/* 338 */     if (this.isAsynchronous) {
/* 339 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 341 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 350 */     if (this.isAsynchronous) {
/* 351 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 353 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 362 */     if (this.isAsynchronous) {
/* 363 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 365 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 375 */     if (this.isAsynchronous) {
/* 376 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 378 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 388 */     if (this.isAsynchronous) {
/* 389 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 391 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 400 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 409 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 419 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 429 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 438 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 447 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 456 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 465 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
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
/* 476 */     return (Boolean)this.service.call("setFrameRate", new Object[] { subscriberName, framerate }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setFrameRate(Integer framerate) throws CallError, InterruptedException {
/* 486 */     return (Boolean)this.service.call("setFrameRate", new Object[] { framerate }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALColorBlobDetection.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */