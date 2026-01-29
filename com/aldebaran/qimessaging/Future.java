/*     */ package com.aldebaran.qimessaging;
/*     */ 
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.TimeoutException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Future<T>
/*     */ {
/*     */   private long _fut;
/*     */   
/*     */   static {
/*  18 */     if (!EmbeddedTools.LOADED_EMBEDDED_LIBRARY) {
/*     */       
/*  20 */       EmbeddedTools loader = new EmbeddedTools();
/*  21 */       loader.loadEmbeddedLibraries();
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
/*     */   private Future() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Future(long pFuture) {
/*  45 */     this._fut = pFuture;
/*     */   }
/*     */ 
/*     */   
/*     */   public void sync(long timeout, TimeUnit unit) {
/*  50 */     qiFutureCallWaitWithTimeout(this._fut, (int)unit.toMillis(timeout));
/*     */   }
/*     */ 
/*     */   
/*     */   public void sync() {
/*  55 */     sync(0L, TimeUnit.SECONDS);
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
/*     */   public boolean addCallback(Callback<?> callback, java.lang.Object... args) {
/*  67 */     String className = callback.getClass().toString();
/*  68 */     className = className.substring(6);
/*  69 */     className = className.replace('.', '/');
/*     */     
/*  71 */     return qiFutureCallConnect(this._fut, callback, className, args);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean cancel() {
/*  77 */     return qiFutureCallCancel(this._fut);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T get() throws InterruptedException, CallError {
/*  84 */     java.lang.Object ret = null;
/*     */ 
/*     */     
/*     */     try {
/*  88 */       ret = qiFutureCallGet(this._fut);
/*  89 */     } catch (Exception e) {
/*     */       
/*  91 */       throw new CallError(e.getMessage());
/*     */     } 
/*     */     
/*  94 */     if (isCancelled()) {
/*  95 */       throw new InterruptedException();
/*     */     }
/*  97 */     return (T)ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
/* 105 */     java.lang.Object ret = null;
/* 106 */     int timeoutms = (int)unit.toMillis(timeout);
/*     */ 
/*     */     
/*     */     try {
/* 110 */       ret = qiFutureCallGetWithTimeout(this._fut, timeoutms);
/* 111 */     } catch (Exception e) {
/*     */       
/* 113 */       throw new ExecutionException(e.getCause());
/*     */     } 
/*     */     
/* 116 */     if (ret == null) {
/* 117 */       throw new TimeoutException();
/*     */     }
/* 119 */     return (T)ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCancelled() {
/* 124 */     return qiFutureCallIsCancelled(this._fut);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDone() {
/* 129 */     return qiFutureCallIsDone(this._fut);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValid() {
/* 134 */     if (this._fut == 0L) {
/* 135 */       return false;
/*     */     }
/* 137 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/* 147 */     qiFutureDestroy(this._fut);
/* 148 */     super.finalize();
/*     */   }
/*     */   
/*     */   private static native boolean qiFutureCallCancel(long paramLong);
/*     */   
/*     */   private static native java.lang.Object qiFutureCallGet(long paramLong);
/*     */   
/*     */   private static native java.lang.Object qiFutureCallGetWithTimeout(long paramLong, int paramInt);
/*     */   
/*     */   private static native boolean qiFutureCallIsCancelled(long paramLong);
/*     */   
/*     */   private static native boolean qiFutureCallIsDone(long paramLong);
/*     */   
/*     */   private static native boolean qiFutureCallConnect(long paramLong, java.lang.Object paramObject, String paramString, java.lang.Object[] paramArrayOfObject);
/*     */   
/*     */   private static native void qiFutureCallWaitWithTimeout(long paramLong, int paramInt);
/*     */   
/*     */   private static native void qiFutureDestroy(long paramLong);
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\Future.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */