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
/*     */ public class ALVisualCompass
/*     */   extends ALModule
/*     */ {
/*     */   public ALVisualCompass(Session session) {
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
/*     */   public void enableReferenceRefresh(Boolean refresh) throws CallError, InterruptedException {
/*  57 */     if (this.isAsynchronous) {
/*  58 */       this.service.call("enableReferenceRefresh", new Object[] { refresh });
/*     */     } else {
/*  60 */       this.service.call("enableReferenceRefresh", new Object[] { refresh }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMatchingQuality() throws CallError, InterruptedException {
/*  70 */     return this.service.call("getMatchingQuality", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String paramName, Object value) throws CallError, InterruptedException {
/*  80 */     if (this.isAsynchronous) {
/*  81 */       this.service.call("setParameter", new Object[] { paramName, value });
/*     */     } else {
/*  83 */       this.service.call("setParameter", new Object[] { paramName, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean moveTo(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  94 */     return (Boolean)this.service.call("moveTo", new Object[] { x, y, theta }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean moveStraightTo(Float x) throws CallError, InterruptedException {
/* 103 */     return (Boolean)this.service.call("moveStraightTo", new Object[] { x }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _xOnMoveFailed() throws CallError, InterruptedException {
/* 111 */     if (this.isAsynchronous) {
/* 112 */       this.service.call("_xOnMoveFailed", new Object[0]);
/*     */     } else {
/* 114 */       this.service.call("_xOnMoveFailed", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _xOnFootContactChanged(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 122 */     if (this.isAsynchronous) {
/* 123 */       this.service.call("_xOnFootContactChanged", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 125 */       this.service.call("_xOnFootContactChanged", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopControllers() throws CallError, InterruptedException {
/* 133 */     if (this.isAsynchronous) {
/* 134 */       this.service.call("_stopControllers", new Object[0]);
/*     */     } else {
/* 136 */       this.service.call("_stopControllers", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getFrameRate() throws CallError, InterruptedException {
/* 145 */     return (Integer)this.service.call("getFrameRate", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _resume() throws CallError, InterruptedException {
/* 153 */     if (this.isAsynchronous) {
/* 154 */       this.service.call("_resume", new Object[0]);
/*     */     } else {
/* 156 */       this.service.call("_resume", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setTranslationParameters(Float pCoefficient, Float thetaThreshold, Float param1, Float param2) throws CallError, InterruptedException {
/* 166 */     if (this.isAsynchronous) {
/* 167 */       this.service.call("_setTranslationParameters", new Object[] { pCoefficient, thetaThreshold, param1, param2 });
/*     */     } else {
/* 169 */       this.service.call("_setTranslationParameters", new Object[] { pCoefficient, thetaThreshold, param1, param2 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setRotationParameters(Object pCoefficient, Float maxRotationSpeed, Float thetaThreshold, Float param1, Float param2, Integer param3) throws CallError, InterruptedException {
/* 180 */     if (this.isAsynchronous) {
/* 181 */       this.service.call("_setRotationParameters", new Object[] { pCoefficient, maxRotationSpeed, thetaThreshold, param1, param2, param3 });
/*     */     } else {
/* 183 */       this.service.call("_setRotationParameters", new Object[] { pCoefficient, maxRotationSpeed, thetaThreshold, param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void waitUntilTargetReached() throws CallError, InterruptedException {
/* 191 */     if (this.isAsynchronous) {
/* 192 */       this.service.call("waitUntilTargetReached", new Object[0]);
/*     */     } else {
/* 194 */       this.service.call("waitUntilTargetReached", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setOdometryMode(Boolean param1) throws CallError, InterruptedException {
/* 202 */     if (this.isAsynchronous) {
/* 203 */       this.service.call("_setOdometryMode", new Object[] { param1 });
/*     */     } else {
/* 205 */       this.service.call("_setOdometryMode", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getActiveCamera() throws CallError, InterruptedException {
/* 214 */     return (Integer)this.service.call("getActiveCamera", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isPaused() throws CallError, InterruptedException {
/* 223 */     return (Boolean)this.service.call("isPaused", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setActiveCamera(Integer cameraId) throws CallError, InterruptedException {
/* 233 */     return (Boolean)this.service.call("setActiveCamera", new Object[] { cameraId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcessing() throws CallError, InterruptedException {
/* 242 */     return (Boolean)this.service.call("isProcessing", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Boolean paused) throws CallError, InterruptedException {
/* 251 */     if (this.isAsynchronous) {
/* 252 */       this.service.call("pause", new Object[] { paused });
/*     */     } else {
/* 254 */       this.service.call("pause", new Object[] { paused }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getReferenceImage() throws CallError, InterruptedException {
/* 263 */     return this.service.call("getReferenceImage", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _resumeControllers(Boolean resumeControllers) throws CallError, InterruptedException {
/* 272 */     if (this.isAsynchronous) {
/* 273 */       this.service.call("_resumeControllers", new Object[] { resumeControllers });
/*     */     } else {
/* 275 */       this.service.call("_resumeControllers", new Object[] { resumeControllers }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setCurrentImageAsReference() throws CallError, InterruptedException {
/* 284 */     return (Boolean)this.service.call("setCurrentImageAsReference", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 292 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 300 */     if (this.isAsynchronous) {
/* 301 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 303 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 311 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 319 */     if (this.isAsynchronous) {
/* 320 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 322 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 331 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 340 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 349 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 359 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 368 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 379 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 389 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 398 */     if (this.isAsynchronous) {
/* 399 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 401 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 410 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 420 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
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
/* 431 */     if (this.isAsynchronous) {
/* 432 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 434 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 443 */     if (this.isAsynchronous) {
/* 444 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 446 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 455 */     if (this.isAsynchronous) {
/* 456 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 458 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 468 */     if (this.isAsynchronous) {
/* 469 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 471 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 481 */     if (this.isAsynchronous) {
/* 482 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 484 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 493 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 502 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 512 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 522 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 531 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 540 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 549 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 558 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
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
/* 569 */     return (Boolean)this.service.call("setFrameRate", new Object[] { subscriberName, framerate }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setFrameRate(Integer framerate) throws CallError, InterruptedException {
/* 579 */     return (Boolean)this.service.call("setFrameRate", new Object[] { framerate }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALVisualCompass.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */