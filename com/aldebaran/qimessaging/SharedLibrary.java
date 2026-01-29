/*     */ package com.aldebaran.qimessaging;
/*     */ 
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.net.URL;
/*     */ 
/*     */ public class SharedLibrary
/*     */ {
/*  13 */   private static String osName = System.getProperty("os.name");
/*  14 */   private static String tmpDir = System.getProperty("java.io.tmpdir");
/*     */ 
/*     */   
/*     */   public static String getLibraryName(String name) {
/*  18 */     return getPrefix() + name + getSuffix();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void overrideTempDirectory(File newValue) {
/*  23 */     tmpDir = newValue.getAbsolutePath();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean loadLib(String name) {
/*  28 */     boolean firstTry = false;
/*  29 */     String libName = getLibraryName(name);
/*  30 */     firstTry = loadLibHelper(libName);
/*  31 */     if (firstTry)
/*     */     {
/*  33 */       return true;
/*     */     }
/*     */     
/*  36 */     if (!osName.startsWith("Windows"))
/*     */     {
/*  38 */       return firstTry;
/*     */     }
/*  40 */     String debugLibName = getLibraryName(name + "_d");
/*  41 */     boolean secondTry = loadLibHelper(debugLibName);
/*  42 */     return secondTry;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean loadLibHelper(String libraryName) {
/*  47 */     System.out.format("Loading %s\n", new java.lang.Object[] { libraryName });
/*  48 */     String resourcePath = "/" + libraryName;
/*  49 */     URL libraryUrl = SharedLibrary.class.getResource(resourcePath);
/*  50 */     if (libraryUrl == null) {
/*     */       
/*  52 */       System.out.format("No such resource %s\n", new java.lang.Object[] { resourcePath });
/*  53 */       return false;
/*     */     } 
/*     */     
/*  56 */     String libPath = libraryUrl.getPath();
/*  57 */     File libFile = new File(libPath);
/*  58 */     if (libFile.exists()) {
/*     */ 
/*     */       
/*  61 */       System.out.format("Loading %s from filesystem\n", new java.lang.Object[] { libraryUrl });
/*  62 */       System.load(libPath);
/*  63 */       return true;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  68 */     return extractAndLoad(libraryUrl, libraryName);
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean extractAndLoad(URL libraryUrl, String libraryName) {
/*     */     InputStream in;
/*     */     OutputStream out;
/*  75 */     String tmpLibraryPath = tmpDir + File.separator + libraryName;
/*  76 */     File libraryFile = new File(tmpLibraryPath);
/*  77 */     if (libraryFile.exists())
/*     */     {
/*  79 */       libraryFile.delete();
/*     */     }
/*     */     
/*  82 */     libraryFile = new File(tmpLibraryPath);
/*  83 */     libraryFile.deleteOnExit();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  88 */       in = libraryUrl.openStream();
/*     */     }
/*  90 */     catch (IOException e) {
/*     */       
/*  92 */       System.out.format("Could not open %s for reading. Error was: %s\n", new java.lang.Object[] { libraryUrl, e.getMessage() });
/*     */       
/*  94 */       return false;
/*     */     } 
/*     */     
/*     */     try {
/*  98 */       out = new BufferedOutputStream(new FileOutputStream(libraryFile));
/*     */     }
/* 100 */     catch (IOException e) {
/*     */       
/* 102 */       System.out.format("Could not open %s for writing. Error was: %s\n", new java.lang.Object[] { libraryFile, e.getMessage() });
/*     */       
/* 104 */       return false;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 110 */       int len = 0;
/* 111 */       byte[] buffer = new byte[10000];
/* 112 */       while ((len = in.read(buffer)) > -1)
/*     */       {
/* 114 */         out.write(buffer, 0, len);
/*     */       }
/*     */ 
/*     */       
/* 118 */       out.close();
/* 119 */       in.close();
/*     */     }
/* 121 */     catch (IOException e) {
/*     */       
/* 123 */       System.out.format("Could not copy from %s to %s: %s\n", new java.lang.Object[] { libraryUrl, tmpLibraryPath, e.getMessage() });
/*     */       
/* 125 */       return false;
/*     */     } 
/*     */     
/* 128 */     System.out.format("Loading: %s \n", new java.lang.Object[] { tmpLibraryPath });
/* 129 */     System.load(tmpLibraryPath);
/*     */     
/* 131 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getPrefix() {
/* 136 */     if (osName.startsWith("Linux") || osName.startsWith("Mac"))
/*     */     {
/* 138 */       return "lib";
/*     */     }
/* 140 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getSuffix() {
/* 145 */     if (osName.startsWith("Linux"))
/*     */     {
/* 147 */       return ".so";
/*     */     }
/* 149 */     if (osName.startsWith("Mac"))
/*     */     {
/* 151 */       return ".dylib";
/*     */     }
/* 153 */     if (osName.startsWith("Windows"))
/*     */     {
/* 155 */       return ".dll";
/*     */     }
/*     */     
/* 158 */     return ".so";
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\SharedLibrary.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */