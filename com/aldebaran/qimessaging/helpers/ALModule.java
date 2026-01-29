/*    */ package com.aldebaran.qimessaging.helpers;
/*    */ 
/*    */ import com.aldebaran.qimessaging.CallError;
/*    */ import com.aldebaran.qimessaging.Object;
/*    */ import com.aldebaran.qimessaging.Session;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ALModule
/*    */ {
/*    */   protected Object service;
/*    */   protected boolean isAsynchronous = false;
/*    */   public static ALInterface alInterface;
/*    */   
/*    */   public ALModule(Session session) {
/*    */     try {
/* 17 */       this.service = session.service(getClass().getSimpleName());
/* 18 */       if (alInterface != null)
/* 19 */         alInterface.onALModuleReady(); 
/* 20 */     } catch (Exception e) {
/* 21 */       if (alInterface != null)
/* 22 */         alInterface.onALModuleException(e); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean isAsynchronous() {
/* 27 */     return this.isAsynchronous;
/*    */   }
/*    */   
/*    */   public void setAsynchronous(boolean isAsynchronous) {
/* 31 */     this.isAsynchronous = isAsynchronous;
/*    */   }
/*    */   
/*    */   public void subscribeToEvent(String event, String signature, Object callback) throws Exception {
/* 35 */     subscriber(event).connect("signal", signature, callback);
/*    */   }
/*    */   
/*    */   public Object subscriber(String eventName) throws CallError, InterruptedException {
/* 39 */     return (Object)this.service.call("subscriber", new Object[] { eventName }).get();
/*    */   }
/*    */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\ALModule.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */