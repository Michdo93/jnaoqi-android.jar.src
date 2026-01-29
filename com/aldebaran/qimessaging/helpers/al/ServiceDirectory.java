/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Object;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.Tuple6;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServiceDirectory
/*     */   extends ALModule
/*     */ {
/*     */   public ServiceDirectory(Session session) {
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
/*     */   public Tuple6<String, Integer, String, Integer, List<String>, String> serviceName(String param1) throws CallError, InterruptedException {
/*  53 */     return (Tuple6<String, Integer, String, Integer, List<String>, String>)this.service.call("service", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple6<String, Integer, String, Integer, List<String>, String>> services() throws CallError, InterruptedException {
/*  61 */     return (List<Tuple6<String, Integer, String, Integer, List<String>, String>>)this.service.call("services", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer registerService(Tuple6<String, Integer, String, Integer, List<String>, String> param1) throws CallError, InterruptedException {
/*  69 */     return (Integer)this.service.call("registerService", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterService(Integer param1) throws CallError, InterruptedException {
/*  77 */     if (this.isAsynchronous) {
/*  78 */       this.service.call("unregisterService", new Object[] { param1 });
/*     */     } else {
/*  80 */       this.service.call("unregisterService", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void serviceReady(Integer param1) throws CallError, InterruptedException {
/*  88 */     if (this.isAsynchronous) {
/*  89 */       this.service.call("serviceReady", new Object[] { param1 });
/*     */     } else {
/*  91 */       this.service.call("serviceReady", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateServiceInfo(Tuple6<String, Integer, String, Integer, List<String>, String> param1) throws CallError, InterruptedException {
/*  99 */     if (this.isAsynchronous) {
/* 100 */       this.service.call("updateServiceInfo", new Object[] { param1 });
/*     */     } else {
/* 102 */       this.service.call("updateServiceInfo", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String machineId() throws CallError, InterruptedException {
/* 110 */     return (String)this.service.call("machineId", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _socketOfService(Integer param1) throws CallError, InterruptedException {
/* 118 */     return (Object)this.service.call("_socketOfService", new Object[] { param1 }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ServiceDirectory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */