/*     */ package com.aldebaran.qimessaging;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Hashtable;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EmbeddedTools
/*     */ {
/*  17 */   private File tmpDir = null;
/*     */ 
/*     */   
/*     */   public static boolean LOADED_EMBEDDED_LIBRARY = false;
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void initTypeSystem(java.lang.Object paramObject1, java.lang.Object paramObject2, java.lang.Object paramObject3, java.lang.Object paramObject4, java.lang.Object paramObject5, java.lang.Object paramObject6, java.lang.Object paramObject7, java.lang.Object paramObject8, java.lang.Object paramObject9, java.lang.Object paramObject10);
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void initTupleInTypeSystem(java.lang.Object paramObject1, java.lang.Object paramObject2, java.lang.Object paramObject3, java.lang.Object paramObject4, java.lang.Object paramObject5, java.lang.Object paramObject6, java.lang.Object paramObject7, java.lang.Object paramObject8, java.lang.Object paramObject9, java.lang.Object paramObject10, java.lang.Object paramObject11, java.lang.Object paramObject12, java.lang.Object paramObject13, java.lang.Object paramObject14, java.lang.Object paramObject15, java.lang.Object paramObject16, java.lang.Object paramObject17, java.lang.Object paramObject18, java.lang.Object paramObject19, java.lang.Object paramObject20, java.lang.Object paramObject21, java.lang.Object paramObject22, java.lang.Object paramObject23, java.lang.Object paramObject24, java.lang.Object paramObject25, java.lang.Object paramObject26, java.lang.Object paramObject27, java.lang.Object paramObject28, java.lang.Object paramObject29, java.lang.Object paramObject30, java.lang.Object paramObject31, java.lang.Object paramObject32);
/*     */ 
/*     */   
/*     */   private boolean initTypeSystem() {
/*  32 */     String str = new String();
/*  33 */     Integer i = new Integer(0);
/*  34 */     Float f = new Float(0.0F);
/*  35 */     Double d = new Double(0.0D);
/*  36 */     Long l = new Long(0L);
/*  37 */     Tuple t = new Tuple1();
/*  38 */     Boolean b = new Boolean(true);
/*     */     
/*  40 */     DynamicObjectBuilder ob = new DynamicObjectBuilder();
/*  41 */     Object obj = ob.object();
/*     */     
/*  43 */     Map<java.lang.Object, java.lang.Object> m = new Hashtable<java.lang.Object, java.lang.Object>();
/*  44 */     ArrayList<java.lang.Object> al = new ArrayList();
/*     */ 
/*     */     
/*  47 */     initTypeSystem(str, i, f, d, l, m, al, t, obj, b);
/*     */     
/*  49 */     Tuple t1 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0) });
/*  50 */     Tuple t2 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0) });
/*  51 */     Tuple t3 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  52 */     Tuple t4 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  53 */     Tuple t5 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  54 */     Tuple t6 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  55 */     Tuple t7 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  56 */     Tuple t8 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  57 */     Tuple t9 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  58 */     Tuple t10 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  59 */     Tuple t11 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  60 */     Tuple t12 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  61 */     Tuple t13 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  62 */     Tuple t14 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  63 */     Tuple t15 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  64 */     Tuple t16 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  65 */     Tuple t17 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  66 */     Tuple t18 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  67 */     Tuple t19 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  68 */     Tuple t20 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  69 */     Tuple t21 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  70 */     Tuple t22 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  71 */     Tuple t23 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  72 */     Tuple t24 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  73 */     Tuple t25 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  74 */     Tuple t26 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  75 */     Tuple t27 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  76 */     Tuple t28 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  77 */     Tuple t29 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  78 */     Tuple t30 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  79 */     Tuple t31 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*  80 */     Tuple t32 = Tuple.makeTuple(new java.lang.Object[] { Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0) });
/*     */     
/*  82 */     initTupleInTypeSystem(t1, t2, t3, t4, t5, t6, t7, t8, t9, t10, t11, t12, t13, t14, t15, t16, t17, t18, t19, t20, t21, t22, t23, t24, t25, t26, t27, t28, t29, t30, t31, t32);
/*  83 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void overrideTempDirectory(File newValue) {
/*  91 */     SharedLibrary.overrideTempDirectory(newValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean loadEmbeddedLibraries() {
/* 101 */     if (LOADED_EMBEDDED_LIBRARY == true) {
/*     */       
/* 103 */       System.out.print("Native libraries already loaded");
/* 104 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 108 */     SharedLibrary.loadLib("gnustl_shared");
/*     */     
/* 110 */     if (!SharedLibrary.loadLib("qi") || !SharedLibrary.loadLib("qimessagingjni")) {
/*     */       
/* 112 */       LOADED_EMBEDDED_LIBRARY = false;
/* 113 */       return false;
/*     */     } 
/*     */     
/* 116 */     System.out.printf("Libraries loaded. Initializing type system...\n", new java.lang.Object[0]);
/* 117 */     LOADED_EMBEDDED_LIBRARY = true;
/* 118 */     if (!initTypeSystem()) {
/*     */       
/* 120 */       System.out.printf("Cannot initialize type system\n", new java.lang.Object[0]);
/* 121 */       LOADED_EMBEDDED_LIBRARY = false;
/* 122 */       return false;
/*     */     } 
/*     */     
/* 125 */     return true;
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\EmbeddedTools.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */