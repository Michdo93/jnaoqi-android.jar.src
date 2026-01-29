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
/*     */ public class ALSegmentation3D
/*     */   extends ALModule
/*     */ {
/*     */   public ALSegmentation3D(Session session) {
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
/*     */   
/*     */   public Boolean isBlobTrackingEnabled() throws CallError, InterruptedException {
/*  36 */     return (Boolean)this.service.call("isBlobTrackingEnabled", new Object[0]).get();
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
/*     */   public Float getBlobTrackingDistance() throws CallError, InterruptedException {
/*  53 */     return (Float)this.service.call("getBlobTrackingDistance", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVerticalOffset(Float value) throws CallError, InterruptedException {
/*  62 */     if (this.isAsynchronous) {
/*  63 */       this.service.call("setVerticalOffset", new Object[] { value });
/*     */     } else {
/*  65 */       this.service.call("setVerticalOffset", new Object[] { value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getFrameRate() throws CallError, InterruptedException {
/*  74 */     return (Integer)this.service.call("getFrameRate", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDeltaDepthThreshold(Float value) throws CallError, InterruptedException {
/*  83 */     if (this.isAsynchronous) {
/*  84 */       this.service.call("setDeltaDepthThreshold", new Object[] { value });
/*     */     } else {
/*  86 */       this.service.call("setDeltaDepthThreshold", new Object[] { value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getDeltaDepthThreshold() throws CallError, InterruptedException {
/*  95 */     return (Float)this.service.call("getDeltaDepthThreshold", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setResolution(Integer resolution) throws CallError, InterruptedException {
/* 105 */     return (Boolean)this.service.call("setResolution", new Object[] { resolution }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setActiveCamera(Integer cameraId) throws CallError, InterruptedException {
/* 115 */     return (Boolean)this.service.call("setActiveCamera", new Object[] { cameraId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getActiveCamera() throws CallError, InterruptedException {
/* 124 */     return (Integer)this.service.call("getActiveCamera", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setFrameRate(Integer value) throws CallError, InterruptedException {
/* 134 */     return (Boolean)this.service.call("setFrameRate", new Object[] { value }).get();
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
/*     */   public Object getTopOfBlob(Float distance, Integer frame, Boolean applyVerticalOffset) throws CallError, InterruptedException {
/* 146 */     return this.service.call("getTopOfBlob", new Object[] { distance, frame, applyVerticalOffset }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlobTrackingEnabled(Boolean status) throws CallError, InterruptedException {
/* 155 */     if (this.isAsynchronous) {
/* 156 */       this.service.call("setBlobTrackingEnabled", new Object[] { status });
/*     */     } else {
/* 158 */       this.service.call("setBlobTrackingEnabled", new Object[] { status }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlobTrackingDistance(Float distance) throws CallError, InterruptedException {
/* 167 */     if (this.isAsynchronous) {
/* 168 */       this.service.call("setBlobTrackingDistance", new Object[] { distance });
/*     */     } else {
/* 170 */       this.service.call("setBlobTrackingDistance", new Object[] { distance }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getVerticalOffset() throws CallError, InterruptedException {
/* 179 */     return (Float)this.service.call("getVerticalOffset", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 187 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 195 */     if (this.isAsynchronous) {
/* 196 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 198 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 206 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 214 */     if (this.isAsynchronous) {
/* 215 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 217 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 226 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 235 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 244 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 254 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 263 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 274 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 284 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 293 */     if (this.isAsynchronous) {
/* 294 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 296 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 305 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 315 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/* 326 */     if (this.isAsynchronous) {
/* 327 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 329 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 338 */     if (this.isAsynchronous) {
/* 339 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 341 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 350 */     if (this.isAsynchronous) {
/* 351 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 353 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 363 */     if (this.isAsynchronous) {
/* 364 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 366 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 376 */     if (this.isAsynchronous) {
/* 377 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 379 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 388 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 397 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 407 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 417 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 426 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 435 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 444 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 453 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isPaused() throws CallError, InterruptedException {
/* 462 */     return (Boolean)this.service.call("isPaused", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Boolean status) throws CallError, InterruptedException {
/* 471 */     if (this.isAsynchronous) {
/* 472 */       this.service.call("pause", new Object[] { status });
/*     */     } else {
/* 474 */       this.service.call("pause", new Object[] { status }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALSegmentation3D.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */