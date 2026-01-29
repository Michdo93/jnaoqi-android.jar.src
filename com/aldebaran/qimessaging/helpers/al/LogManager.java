/*    */ package com.aldebaran.qimessaging.helpers.al;
/*    */ 
/*    */ import com.aldebaran.qimessaging.CallError;
/*    */ import com.aldebaran.qimessaging.Object;
/*    */ import com.aldebaran.qimessaging.Session;
/*    */ import com.aldebaran.qimessaging.Tuple2;
/*    */ import com.aldebaran.qimessaging.Tuple7;
/*    */ import com.aldebaran.qimessaging.helpers.ALModule;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LogManager
/*    */   extends ALModule
/*    */ {
/*    */   public LogManager(Session session) {
/* 18 */     super(session);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void log(List<Tuple7<String, Integer, Tuple2<Long, Long>, String, String, String, Integer>> param1) throws CallError, InterruptedException {
/* 26 */     if (this.isAsynchronous) {
/* 27 */       this.service.call("log", new Object[] { param1 });
/*    */     } else {
/* 29 */       this.service.call("log", new Object[] { param1 }).get();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeProvider(Integer param1) throws CallError, InterruptedException {
/* 37 */     if (this.isAsynchronous) {
/* 38 */       this.service.call("removeProvider", new Object[] { param1 });
/*    */     } else {
/* 40 */       this.service.call("removeProvider", new Object[] { param1 }).get();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 48 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void clearStats() throws CallError, InterruptedException {
/* 56 */     if (this.isAsynchronous) {
/* 57 */       this.service.call("clearStats", new Object[0]);
/*    */     } else {
/* 59 */       this.service.call("clearStats", new Object[0]).get();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 67 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Integer addProvider(Object param1) throws CallError, InterruptedException {
/* 75 */     return (Integer)this.service.call("addProvider", new Object[] { param1 }).get();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getListener() throws CallError, InterruptedException {
/* 83 */     return (Object)this.service.call("getListener", new Object[0]).get();
/*    */   }
/*    */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\LogManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */