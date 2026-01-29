/*    */ package com.aldebaran.qimessaging;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ServiceDirectory
/*    */ {
/*    */   static {
/*  8 */     if (!EmbeddedTools.LOADED_EMBEDDED_LIBRARY) {
/*    */       
/* 10 */       EmbeddedTools loader = new EmbeddedTools();
/* 11 */       loader.loadEmbeddedLibraries();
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
/* 26 */   private long _sd = qiTestSDCreate();
/*    */ 
/*    */ 
/*    */   
/*    */   public String listenUrl() {
/* 31 */     return qiListenUrl(this._sd);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finalize() {
/* 36 */     qiTestSDDestroy(this._sd);
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 41 */     qiTestSDClose(this._sd);
/*    */   }
/*    */   
/*    */   private static native long qiTestSDCreate();
/*    */   
/*    */   private static native void qiTestSDDestroy(long paramLong);
/*    */   
/*    */   private static native String qiListenUrl(long paramLong);
/*    */   
/*    */   private static native void qiTestSDClose(long paramLong);
/*    */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\ServiceDirectory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */