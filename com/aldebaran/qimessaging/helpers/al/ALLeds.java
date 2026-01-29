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
/*     */ public class ALLeds
/*     */   extends ALModule
/*     */ {
/*     */   public ALLeds(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIntensity(String name, Float intensity) throws CallError, InterruptedException {
/*  28 */     if (this.isAsynchronous) {
/*  29 */       this.service.call("setIntensity", new Object[] { name, intensity });
/*     */     } else {
/*  31 */       this.service.call("setIntensity", new Object[] { name, intensity }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _startPassiveBlinking(Integer eyeShadow) throws CallError, InterruptedException {
/*  40 */     if (this.isAsynchronous) {
/*  41 */       this.service.call("_startPassiveBlinking", new Object[] { eyeShadow });
/*     */     } else {
/*  43 */       this.service.call("_startPassiveBlinking", new Object[] { eyeShadow }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void on(String name) throws CallError, InterruptedException {
/*  52 */     if (this.isAsynchronous) {
/*  53 */       this.service.call("on", new Object[] { name });
/*     */     } else {
/*  55 */       this.service.call("on", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setTimeBetweenTwoBlinks(Float min, Float max) throws CallError, InterruptedException {
/*  65 */     if (this.isAsynchronous) {
/*  66 */       this.service.call("_setTimeBetweenTwoBlinks", new Object[] { min, max });
/*     */     } else {
/*  68 */       this.service.call("_setTimeBetweenTwoBlinks", new Object[] { min, max }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateEyes(Integer rgb, Float timeForRotation, Float totalDuration) throws CallError, InterruptedException {
/*  79 */     if (this.isAsynchronous) {
/*  80 */       this.service.call("rotateEyes", new Object[] { rgb, timeForRotation, totalDuration });
/*     */     } else {
/*  82 */       this.service.call("rotateEyes", new Object[] { rgb, timeForRotation, totalDuration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void randomEyes(Float duration) throws CallError, InterruptedException {
/*  91 */     if (this.isAsynchronous) {
/*  92 */       this.service.call("randomEyes", new Object[] { duration });
/*     */     } else {
/*  94 */       this.service.call("randomEyes", new Object[] { duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _blink() throws CallError, InterruptedException {
/* 102 */     if (this.isAsynchronous) {
/* 103 */       this.service.call("_blink", new Object[0]);
/*     */     } else {
/* 105 */       this.service.call("_blink", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _blink(Integer param1) throws CallError, InterruptedException {
/* 113 */     if (this.isAsynchronous) {
/* 114 */       this.service.call("_blink", new Object[] { param1 });
/*     */     } else {
/* 116 */       this.service.call("_blink", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rasta(Float duration) throws CallError, InterruptedException {
/* 125 */     if (this.isAsynchronous) {
/* 126 */       this.service.call("rasta", new Object[] { duration });
/*     */     } else {
/* 128 */       this.service.call("rasta", new Object[] { duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setAnyLedIntensity(String name, Float intensity) throws CallError, InterruptedException {
/* 138 */     if (this.isAsynchronous) {
/* 139 */       this.service.call("_setAnyLedIntensity", new Object[] { name, intensity });
/*     */     } else {
/* 141 */       this.service.call("_setAnyLedIntensity", new Object[] { name, intensity }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _startPassiveBlinking() throws CallError, InterruptedException {
/* 149 */     if (this.isAsynchronous) {
/* 150 */       this.service.call("_startPassiveBlinking", new Object[0]);
/*     */     } else {
/* 152 */       this.service.call("_startPassiveBlinking", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopPassiveBlinking() throws CallError, InterruptedException {
/* 160 */     if (this.isAsynchronous) {
/* 161 */       this.service.call("_stopPassiveBlinking", new Object[0]);
/*     */     } else {
/* 163 */       this.service.call("_stopPassiveBlinking", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 171 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 179 */     if (this.isAsynchronous) {
/* 180 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 182 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 190 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 198 */     if (this.isAsynchronous) {
/* 199 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 201 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 210 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 219 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 228 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 238 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 247 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 258 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 268 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 277 */     if (this.isAsynchronous) {
/* 278 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 280 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 289 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 299 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createGroup(String groupName, List<String> ledNames) throws CallError, InterruptedException {
/* 309 */     if (this.isAsynchronous) {
/* 310 */       this.service.call("createGroup", new Object[] { groupName, ledNames });
/*     */     } else {
/* 312 */       this.service.call("createGroup", new Object[] { groupName, ledNames }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void earLedsSetAngle(Integer degrees, Float duration, Boolean leaveOnAtEnd) throws CallError, InterruptedException {
/* 323 */     if (this.isAsynchronous) {
/* 324 */       this.service.call("earLedsSetAngle", new Object[] { degrees, duration, leaveOnAtEnd });
/*     */     } else {
/* 326 */       this.service.call("earLedsSetAngle", new Object[] { degrees, duration, leaveOnAtEnd }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fade(String name, Float intensity, Float duration) throws CallError, InterruptedException {
/* 337 */     if (this.isAsynchronous) {
/* 338 */       this.service.call("fade", new Object[] { name, intensity, duration });
/*     */     } else {
/* 340 */       this.service.call("fade", new Object[] { name, intensity, duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fadeListRGB(String name, Object rgbList, Object timeList) throws CallError, InterruptedException {
/* 351 */     if (this.isAsynchronous) {
/* 352 */       this.service.call("fadeListRGB", new Object[] { name, rgbList, timeList });
/*     */     } else {
/* 354 */       this.service.call("fadeListRGB", new Object[] { name, rgbList, timeList }).get();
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
/*     */   public void fadeRGB(String name, Float red, Float green, Float blue, Float duration) throws CallError, InterruptedException {
/* 367 */     if (this.isAsynchronous) {
/* 368 */       this.service.call("fadeRGB", new Object[] { name, red, green, blue, duration });
/*     */     } else {
/* 370 */       this.service.call("fadeRGB", new Object[] { name, red, green, blue, duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fadeRGB(String name, String colorName, Float duration) throws CallError, InterruptedException {
/* 381 */     if (this.isAsynchronous) {
/* 382 */       this.service.call("fadeRGB", new Object[] { name, colorName, duration });
/*     */     } else {
/* 384 */       this.service.call("fadeRGB", new Object[] { name, colorName, duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fadeRGB(String name, Integer rgb, Float duration) throws CallError, InterruptedException {
/* 395 */     if (this.isAsynchronous) {
/* 396 */       this.service.call("fadeRGB", new Object[] { name, rgb, duration });
/*     */     } else {
/* 398 */       this.service.call("fadeRGB", new Object[] { name, rgb, duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset(String name) throws CallError, InterruptedException {
/* 407 */     if (this.isAsynchronous) {
/* 408 */       this.service.call("reset", new Object[] { name });
/*     */     } else {
/* 410 */       this.service.call("reset", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setIntensityRatio(String name, Float intensity) throws CallError, InterruptedException {
/* 420 */     if (this.isAsynchronous) {
/* 421 */       this.service.call("_setIntensityRatio", new Object[] { name, intensity });
/*     */     } else {
/* 423 */       this.service.call("_setIntensityRatio", new Object[] { name, intensity }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getIntensity(String name) throws CallError, InterruptedException {
/* 433 */     return this.service.call("getIntensity", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> listLEDs() throws CallError, InterruptedException {
/* 442 */     return (List<String>)this.service.call("listLEDs", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> listLED(String name) throws CallError, InterruptedException {
/* 452 */     return (List<String>)this.service.call("listLED", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> listGroup(String groupName) throws CallError, InterruptedException {
/* 462 */     return (List<String>)this.service.call("listGroup", new Object[] { groupName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> listGroups() throws CallError, InterruptedException {
/* 471 */     return (List<String>)this.service.call("listGroups", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void off(String name) throws CallError, InterruptedException {
/* 480 */     if (this.isAsynchronous) {
/* 481 */       this.service.call("off", new Object[] { name });
/*     */     } else {
/* 483 */       this.service.call("off", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALLeds.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */