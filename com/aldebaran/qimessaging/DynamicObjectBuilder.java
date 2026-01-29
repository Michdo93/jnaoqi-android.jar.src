/*     */ package com.aldebaran.qimessaging;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DynamicObjectBuilder
/*     */ {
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
/*     */   public enum ObjectThreadingModel
/*     */   {
/*  31 */     SingleThread,
/*     */     
/*  33 */     MultiThread;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  38 */   private long _p = create();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void advertiseMethod(String methodSignature, QimessagingService service, String description) throws QimessagingException {
/*  49 */     Class<? extends java.lang.Object> c = (Class)service.getClass();
/*  50 */     Method[] methods = c.getDeclaredMethods();
/*     */     
/*  52 */     if (this._p == 0L) {
/*  53 */       throw new QimessagingException("Invalid object.\n");
/*     */     }
/*  55 */     for (Method method : methods) {
/*     */       
/*  57 */       String className = service.getClass().toString();
/*  58 */       className = className.substring(6);
/*  59 */       className = className.replace('.', '/');
/*     */ 
/*     */       
/*  62 */       if (methodSignature.contains(method.getName()) == true) {
/*     */         
/*  64 */         if (advertiseMethod(this._p, methodSignature, service, className, description) == 0L) {
/*  65 */           throw new QimessagingException("Cannot register method " + methodSignature);
/*     */         }
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void advertiseSignal(String signalSignature) throws Exception {
/*  78 */     if (this._p == 0L)
/*  79 */       throw new Exception("Invalid object"); 
/*  80 */     advertiseSignal(this._p, signalSignature);
/*     */   }
/*     */ 
/*     */   
/*     */   public void advertiseProperty(String name, Class<?> propertyBase) throws QimessagingException {
/*  85 */     if (this._p == 0L)
/*  86 */       throw new QimessagingException("Invalid object"); 
/*  87 */     if (advertiseProperty(this._p, name, propertyBase) <= 0L) {
/*  88 */       throw new QimessagingException("Cannot advertise " + name + " property");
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
/*     */   public void setThreadingModel(ObjectThreadingModel threadModel) throws QimessagingException {
/* 102 */     if (this._p == 0L)
/* 103 */       throw new QimessagingException("Invalid object"); 
/* 104 */     advertiseThreadSafeness(this._p, (threadModel == ObjectThreadingModel.MultiThread));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object object() {
/* 114 */     return (Object)object(this._p);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/* 124 */     destroy(this._p);
/* 125 */     super.finalize();
/*     */   }
/*     */   
/*     */   private static native long create();
/*     */   
/*     */   private static native void destroy(long paramLong);
/*     */   
/*     */   private static native java.lang.Object object(long paramLong);
/*     */   
/*     */   private static native long advertiseMethod(long paramLong, String paramString1, java.lang.Object paramObject, String paramString2, String paramString3);
/*     */   
/*     */   private static native long advertiseSignal(long paramLong, String paramString);
/*     */   
/*     */   private static native long advertiseProperty(long paramLong, String paramString, Class<?> paramClass);
/*     */   
/*     */   private static native long advertiseThreadSafeness(long paramLong, boolean paramBoolean);
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\DynamicObjectBuilder.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */