/*     */ package com.aldebaran.qimessaging;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ 
/*     */ public class Object
/*     */ {
/*     */   private long _p;
/*     */   
/*     */   static {
/*  10 */     if (!EmbeddedTools.LOADED_EMBEDDED_LIBRARY) {
/*     */       
/*  12 */       EmbeddedTools loader = new EmbeddedTools();
/*  13 */       loader.loadEmbeddedLibraries();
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
/*     */   Object(long p) {
/*  38 */     this._p = p;
/*     */   }
/*     */ 
/*     */   
/*     */   public Future<Void> setProperty(String property, java.lang.Object o) throws Exception {
/*  43 */     return new Future<Void>(setProperty(this._p, property, o));
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Future<T> property(String property) {
/*  48 */     return new Future<T>(property(this._p, property));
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
/*     */   public <T> Future<T> call(String method, java.lang.Object... args) throws CallError {
/*  60 */     Future<T> ret = null;
/*     */ 
/*     */     
/*     */     try {
/*  64 */       ret = new Future<T>(asyncCall(this._p, method, args));
/*  65 */     } catch (Exception e) {
/*     */       
/*  67 */       throw new CallError(e.getMessage());
/*     */     } 
/*     */     
/*  70 */     if (!ret.isValid()) {
/*  71 */       throw new CallError("Future is null.");
/*     */     }
/*     */     
/*     */     try {
/*  75 */       return ret;
/*  76 */     } catch (Exception e) {
/*     */       
/*  78 */       throw new CallError(e.getMessage());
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
/*     */   public long connect(String eventName, String callback, java.lang.Object object) throws Exception {
/*  92 */     Class<? extends java.lang.Object> c = (Class)object.getClass();
/*  93 */     Method[] methods = c.getDeclaredMethods();
/*     */     
/*  95 */     for (Method method : methods) {
/*     */       
/*  97 */       String className = object.getClass().toString();
/*  98 */       className = className.substring(6);
/*  99 */       className = className.replace('.', '/');
/*     */ 
/*     */       
/* 102 */       if (callback.contains(method.getName()) == true) {
/* 103 */         return connect(this._p, callback, object, className, eventName);
/*     */       }
/*     */     } 
/* 106 */     throw new Exception("Cannot find " + callback + " in object " + object.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long disconnect(long subscriberId) {
/* 116 */     return disconnect(this._p, subscriberId);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void post(String eventName, java.lang.Object... args) {
/* 127 */     post(this._p, eventName, args);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 132 */     return printMetaObject(this._p);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/* 142 */     destroy(this._p);
/* 143 */     super.finalize();
/*     */   }
/*     */   
/*     */   private static native long property(long paramLong, String paramString);
/*     */   
/*     */   private static native long setProperty(long paramLong, String paramString, java.lang.Object paramObject);
/*     */   
/*     */   private static native long asyncCall(long paramLong, String paramString, java.lang.Object[] paramArrayOfObject);
/*     */   
/*     */   private static native String printMetaObject(long paramLong);
/*     */   
/*     */   private static native void destroy(long paramLong);
/*     */   
/*     */   private static native long connect(long paramLong, String paramString1, java.lang.Object paramObject, String paramString2, String paramString3);
/*     */   
/*     */   private static native long disconnect(long paramLong1, long paramLong2);
/*     */   
/*     */   private static native long post(long paramLong, String paramString, java.lang.Object[] paramArrayOfObject);
/*     */   
/*     */   public static native java.lang.Object decodeJSON(String paramString);
/*     */   
/*     */   public static native String encodeJSON(java.lang.Object paramObject);
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\Object.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */