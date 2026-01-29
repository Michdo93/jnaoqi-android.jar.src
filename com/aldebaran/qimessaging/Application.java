/*    */ package com.aldebaran.qimessaging;
/*    */ 
/*    */ 
/*    */ public class Application
/*    */ {
/*    */   long _application;
/*    */   
/*    */   static {
/*  9 */     if (!EmbeddedTools.LOADED_EMBEDDED_LIBRARY) {
/*    */       
/* 11 */       EmbeddedTools loader = new EmbeddedTools();
/* 12 */       loader.loadEmbeddedLibraries();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Application() {
/* 32 */     this._application = qiApplicationCreate();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Application(String[] args) {
/* 42 */     this._application = qiApplicationCreate();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void stop() {
/* 51 */     qiApplicationStop(this._application);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void run() {
/* 63 */     qiApplicationRun(this._application);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void finalize() throws Throwable {
/* 73 */     super.finalize();
/*    */   }
/*    */   
/*    */   private static native long qiApplicationCreate();
/*    */   
/*    */   private static native void qiApplicationRun(long paramLong);
/*    */   
/*    */   private static native void qiApplicationStop(long paramLong);
/*    */   
/*    */   private static native void qiApplicationDestroy(long paramLong);
/*    */   
/*    */   public static native void setLogCategory(String paramString, long paramLong);
/*    */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\Application.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */