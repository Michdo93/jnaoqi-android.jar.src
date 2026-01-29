/*     */ package com.aldebaran.qimessaging;
/*     */ 
/*     */ 
/*     */ public class Session
/*     */ {
/*     */   private long _session;
/*     */   
/*     */   static {
/*   9 */     if (!EmbeddedTools.LOADED_EMBEDDED_LIBRARY) {
/*     */       
/*  11 */       EmbeddedTools loader = new EmbeddedTools();
/*  12 */       loader.loadEmbeddedLibraries();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Session(String sdAddr) throws Exception {
/*  37 */     this._session = qiSessionCreate();
/*  38 */     connect(sdAddr).sync();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Session() {
/*  46 */     this._session = qiSessionCreate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isConnected() {
/*  54 */     if (this._session == 0L) {
/*  55 */       return false;
/*     */     }
/*  57 */     return qiSessionIsConnected(this._session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Future<Void> connect(String serviceDirectoryAddress) throws Exception {
/*  67 */     long pFuture = qiSessionConnect(this._session, serviceDirectoryAddress);
/*  68 */     Future<Void> future = new Future<Void>(pFuture);
/*  69 */     return future;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object service(String name) throws Exception {
/*  79 */     return service(this._session, name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/*  87 */     qiSessionClose(this._session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/*  98 */     super.finalize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int registerService(String name, Object object) {
/* 109 */     return registerService(this._session, name, object);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterService(int idx) {
/* 119 */     unregisterService(this._session, idx);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDisconnected(String callback, java.lang.Object object) {
/* 124 */     onDisconnected(this._session, callback, object);
/*     */   }
/*     */   
/*     */   private static native long qiSessionCreate();
/*     */   
/*     */   private static native void qiSessionDestroy(long paramLong);
/*     */   
/*     */   private static native long qiSessionConnect(long paramLong, String paramString);
/*     */   
/*     */   private static native boolean qiSessionIsConnected(long paramLong);
/*     */   
/*     */   private static native void qiSessionClose(long paramLong);
/*     */   
/*     */   private static native Object service(long paramLong, String paramString);
/*     */   
/*     */   private static native int registerService(long paramLong, String paramString, Object paramObject);
/*     */   
/*     */   private static native void unregisterService(long paramLong, int paramInt);
/*     */   
/*     */   private static native void onDisconnected(long paramLong, String paramString, java.lang.Object paramObject);
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\Session.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */