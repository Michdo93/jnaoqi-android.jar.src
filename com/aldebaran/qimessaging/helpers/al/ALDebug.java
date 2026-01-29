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
/*     */ public class ALDebug
/*     */   extends ALModule
/*     */ {
/*     */   public ALDebug(Session session) {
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
/*     */   public void _stopOneThread() throws CallError, InterruptedException {
/*  53 */     if (this.isAsynchronous) {
/*  54 */       this.service.call("_stopOneThread", new Object[0]);
/*     */     } else {
/*  56 */       this.service.call("_stopOneThread", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _dumpPythonTraces() throws CallError, InterruptedException {
/*  64 */     return (String)this.service.call("_dumpPythonTraces", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _makeMinidump() throws CallError, InterruptedException {
/*  72 */     if (this.isAsynchronous) {
/*  73 */       this.service.call("_makeMinidump", new Object[0]);
/*     */     } else {
/*  75 */       this.service.call("_makeMinidump", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _probesInit(Boolean param1, Integer param2) throws CallError, InterruptedException {
/*  83 */     if (this.isAsynchronous) {
/*  84 */       this.service.call("_probesInit", new Object[] { param1, param2 });
/*     */     } else {
/*  86 */       this.service.call("_probesInit", new Object[] { param1, param2 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _probesRecordSnapshot() throws CallError, InterruptedException {
/*  94 */     return (Boolean)this.service.call("_probesRecordSnapshot", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _probesSetTrigger(String param1, String param2, String param3) throws CallError, InterruptedException {
/* 102 */     if (this.isAsynchronous) {
/* 103 */       this.service.call("_probesSetTrigger", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 105 */       this.service.call("_probesSetTrigger", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _probesRemoveTrigger(String param1) throws CallError, InterruptedException {
/* 113 */     if (this.isAsynchronous) {
/* 114 */       this.service.call("_probesRemoveTrigger", new Object[] { param1 });
/*     */     } else {
/* 116 */       this.service.call("_probesRemoveTrigger", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _probesStartTrigger() throws CallError, InterruptedException {
/* 124 */     if (this.isAsynchronous) {
/* 125 */       this.service.call("_probesStartTrigger", new Object[0]);
/*     */     } else {
/* 127 */       this.service.call("_probesStartTrigger", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _probesStopTrigger() throws CallError, InterruptedException {
/* 135 */     if (this.isAsynchronous) {
/* 136 */       this.service.call("_probesStopTrigger", new Object[0]);
/*     */     } else {
/* 138 */       this.service.call("_probesStopTrigger", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALDebug.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */