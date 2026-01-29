/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALStore
/*     */   extends ALModule
/*     */ {
/*     */   public ALStore(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  26 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  34 */     if (this.isAsynchronous) {
/*  35 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  37 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  45 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object __init__(Object param1) throws CallError, InterruptedException {
/*  53 */     return this.service.call("__init__", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _updateStoreList() throws CallError, InterruptedException {
/*  61 */     return this.service.call("_updateStoreList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object add_notification(Object param1) throws CallError, InterruptedException {
/*  69 */     return this.service.call("add_notification", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object analyse() throws CallError, InterruptedException {
/*  77 */     return this.service.call("analyse", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object assign(Object param1, Object param2) throws CallError, InterruptedException {
/*  85 */     return this.service.call("assign", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object checkUpdate() throws CallError, InterruptedException {
/*  93 */     return this.service.call("checkUpdate", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object download(Object param1) throws CallError, InterruptedException {
/* 101 */     return this.service.call("download", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getPackageInfo(Object param1) throws CallError, InterruptedException {
/* 109 */     return this.service.call("getPackageInfo", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object install(Object param1, Object param2) throws CallError, InterruptedException {
/* 117 */     return this.service.call("install", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object log_debug(Object param1) throws CallError, InterruptedException {
/* 125 */     return this.service.call("log_debug", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object log_error(Object param1) throws CallError, InterruptedException {
/* 133 */     return this.service.call("log_error", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object log_info(Object param1) throws CallError, InterruptedException {
/* 141 */     return this.service.call("log_info", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object log_warning(Object param1) throws CallError, InterruptedException {
/* 149 */     return this.service.call("log_warning", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object play_sound(Object param1) throws CallError, InterruptedException {
/* 157 */     return this.service.call("play_sound", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object status() throws CallError, InterruptedException {
/* 165 */     return this.service.call("status", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object stopUpdate() throws CallError, InterruptedException {
/* 173 */     return this.service.call("stopUpdate", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object translate(Object param1) throws CallError, InterruptedException {
/* 181 */     return this.service.call("translate", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object update() throws CallError, InterruptedException {
/* 189 */     return this.service.call("update", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object updateApps() throws CallError, InterruptedException {
/* 197 */     return this.service.call("updateApps", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object updateOnConnect() throws CallError, InterruptedException {
/* 205 */     return this.service.call("updateOnConnect", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object updateSystem() throws CallError, InterruptedException {
/* 213 */     return this.service.call("updateSystem", new Object[0]).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALStore.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */