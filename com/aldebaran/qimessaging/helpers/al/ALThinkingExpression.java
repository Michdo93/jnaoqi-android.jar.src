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
/*     */ public class ALThinkingExpression
/*     */   extends ALModule
/*     */ {
/*     */   public ALThinkingExpression(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _startActivity(String param1) throws CallError, InterruptedException {
/*  26 */     if (this.isAsynchronous) {
/*  27 */       this.service.call("_startActivity", new Object[] { param1 });
/*     */     } else {
/*  29 */       this.service.call("_startActivity", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPreferenceSynchronized() throws CallError, InterruptedException {
/*  37 */     if (this.isAsynchronous) {
/*  38 */       this.service.call("_onPreferenceSynchronized", new Object[0]);
/*     */     } else {
/*  40 */       this.service.call("_onPreferenceSynchronized", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _refCount() throws CallError, InterruptedException {
/*  48 */     return (Integer)this.service.call("_refCount", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning() throws CallError, InterruptedException {
/*  56 */     return (Boolean)this.service.call("isRunning", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  64 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  72 */     if (this.isAsynchronous) {
/*  73 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  75 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  83 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPreferenceUpdated(Object param1) throws CallError, InterruptedException {
/*  91 */     if (this.isAsynchronous) {
/*  92 */       this.service.call("_onPreferenceUpdated", new Object[] { param1 });
/*     */     } else {
/*  94 */       this.service.call("_onPreferenceUpdated", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop() throws CallError, InterruptedException {
/* 102 */     if (this.isAsynchronous) {
/* 103 */       this.service.call("stop", new Object[0]);
/*     */     } else {
/* 105 */       this.service.call("stop", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() throws CallError, InterruptedException {
/* 113 */     if (this.isAsynchronous) {
/* 114 */       this.service.call("start", new Object[0]);
/*     */     } else {
/* 116 */       this.service.call("start", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALThinkingExpression.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */