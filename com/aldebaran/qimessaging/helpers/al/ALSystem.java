/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.Tuple3;
/*     */ import com.aldebaran.qimessaging.Tuple4;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALSystem
/*     */   extends ALModule
/*     */ {
/*     */   public ALSystem(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setStatusLed(Integer state) throws CallError, InterruptedException {
/*  27 */     if (this.isAsynchronous) {
/*  28 */       this.service.call("_setStatusLed", new Object[] { state });
/*     */     } else {
/*  30 */       this.service.call("_setStatusLed", new Object[] { state }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _boardFirmwareUpdateError() throws CallError, InterruptedException {
/*  39 */     return (List<String>)this.service.call("_boardFirmwareUpdateError", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _prepareNaoqiStop() throws CallError, InterruptedException {
/*  47 */     if (this.isAsynchronous) {
/*  48 */       this.service.call("_prepareNaoqiStop", new Object[0]);
/*     */     } else {
/*  50 */       this.service.call("_prepareNaoqiStop", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _initializeSystemNotification() throws CallError, InterruptedException {
/*  58 */     if (this.isAsynchronous) {
/*  59 */       this.service.call("_initializeSystemNotification", new Object[0]);
/*     */     } else {
/*  61 */       this.service.call("_initializeSystemNotification", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  69 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  77 */     if (this.isAsynchronous) {
/*  78 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  80 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  88 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/*  96 */     if (this.isAsynchronous) {
/*  97 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/*  99 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 108 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 117 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 126 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 136 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 145 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 156 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 166 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 175 */     if (this.isAsynchronous) {
/* 176 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 178 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 187 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 197 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple4<String, String, Long, Long>> diskFree(Boolean all) throws CallError, InterruptedException {
/* 207 */     return (List<Tuple4<String, String, Long, Long>>)this.service.call("diskFree", new Object[] { all }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String robotName() throws CallError, InterruptedException {
/* 216 */     return (String)this.service.call("robotName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setRobotName(String name) throws CallError, InterruptedException {
/* 226 */     return (Boolean)this.service.call("setRobotName", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object robotIcon() throws CallError, InterruptedException {
/* 235 */     return this.service.call("robotIcon", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shutdown() throws CallError, InterruptedException {
/* 243 */     if (this.isAsynchronous) {
/* 244 */       this.service.call("shutdown", new Object[0]);
/*     */     } else {
/* 246 */       this.service.call("shutdown", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reboot() throws CallError, InterruptedException {
/* 254 */     if (this.isAsynchronous) {
/* 255 */       this.service.call("reboot", new Object[0]);
/*     */     } else {
/* 257 */       this.service.call("reboot", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String systemVersion() throws CallError, InterruptedException {
/* 266 */     return (String)this.service.call("systemVersion", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3<String, String, String> systemInfo() throws CallError, InterruptedException {
/* 275 */     return (Tuple3<String, String, String>)this.service.call("systemInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer freeMemory() throws CallError, InterruptedException {
/* 284 */     return (Integer)this.service.call("freeMemory", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer totalMemory() throws CallError, InterruptedException {
/* 293 */     return (Integer)this.service.call("totalMemory", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String timezone() throws CallError, InterruptedException {
/* 302 */     return (String)this.service.call("timezone", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setTimezone(String timezone) throws CallError, InterruptedException {
/* 312 */     return (Boolean)this.service.call("setTimezone", new Object[] { timezone }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String previousSystemVersion() throws CallError, InterruptedException {
/* 321 */     return (String)this.service.call("previousSystemVersion", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void changePassword(String oldPassword, String newPassword) throws CallError, InterruptedException {
/* 331 */     if (this.isAsynchronous) {
/* 332 */       this.service.call("changePassword", new Object[] { oldPassword, newPassword });
/*     */     } else {
/* 334 */       this.service.call("changePassword", new Object[] { oldPassword, newPassword }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void upgrade(String image, String checksum) throws CallError, InterruptedException {
/* 344 */     if (this.isAsynchronous) {
/* 345 */       this.service.call("upgrade", new Object[] { image, checksum });
/*     */     } else {
/* 347 */       this.service.call("upgrade", new Object[] { image, checksum }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALSystem.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */