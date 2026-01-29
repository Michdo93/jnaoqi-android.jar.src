/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.Tuple10;
/*     */ import com.aldebaran.qimessaging.Tuple2;
/*     */ import com.aldebaran.qimessaging.Tuple20;
/*     */ import com.aldebaran.qimessaging.Tuple3;
/*     */ import com.aldebaran.qimessaging.Tuple5;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class PackageManager
/*     */   extends ALModule
/*     */ {
/*     */   public PackageManager(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  26 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  34 */     if (this.isAsynchronous) {
/*  35 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  37 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  45 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean install(String param1) throws CallError, InterruptedException {
/*  53 */     return (Boolean)this.service.call("install", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean installCheckMd5(String param1, String param2) throws CallError, InterruptedException {
/*  61 */     return (Boolean)this.service.call("installCheckMd5", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _install(String param1, String param2) throws CallError, InterruptedException {
/*  69 */     return (Boolean)this.service.call("_install", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _install(String param1, String param2, String param3) throws CallError, InterruptedException {
/*  77 */     return (Boolean)this.service.call("_install", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _install(String param1, String param2, String param3, Boolean param4) throws CallError, InterruptedException {
/*  85 */     return (Boolean)this.service.call("_install", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setServiceDirectory(String param1) throws CallError, InterruptedException {
/*  93 */     if (this.isAsynchronous) {
/*  94 */       this.service.call("setServiceDirectory", new Object[] { param1 });
/*     */     } else {
/*  96 */       this.service.call("setServiceDirectory", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean hasPackage(String param1) throws CallError, InterruptedException {
/* 104 */     return (Boolean)this.service.call("hasPackage", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple10<String, String, String, String, String, String, String, String, String, Map<String, Object>>> packages2() throws CallError, InterruptedException {
/* 112 */     return (List<Tuple10<String, String, String, String, String, String, String, String, String, Map<String, Object>>>)this.service.call("packages2", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple10<String, String, String, String, String, String, String, String, String, Map<String, Object>> package2(String param1) throws CallError, InterruptedException {
/* 120 */     return (Tuple10<String, String, String, String, String, String, String, String, String, Map<String, Object>>)this.service.call("package2", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String packageIcon(String param1) throws CallError, InterruptedException {
/* 128 */     return (String)this.service.call("packageIcon", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removePkg(String param1) throws CallError, InterruptedException {
/* 136 */     if (this.isAsynchronous) {
/* 137 */       this.service.call("removePkg", new Object[] { param1 });
/*     */     } else {
/* 139 */       this.service.call("removePkg", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getHttpTransferPort() throws CallError, InterruptedException {
/* 147 */     return (Integer)this.service.call("_getHttpTransferPort", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _openFileTransferSession(String param1) throws CallError, InterruptedException {
/* 155 */     return this.service.call("_openFileTransferSession", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _closeFileTransferSession(String param1) throws CallError, InterruptedException {
/* 163 */     if (this.isAsynchronous) {
/* 164 */       this.service.call("_closeFileTransferSession", new Object[] { param1 });
/*     */     } else {
/* 166 */       this.service.call("_closeFileTransferSession", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getPackages() throws CallError, InterruptedException {
/* 174 */     return this.service.call("getPackages", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple20<String, String, String, String, String, String, String, String, Map<String, String>, Map<String, String>, List<String>, List<Tuple10<String, String, Map<String, String>, Map<String, String>, String, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, List<String>>>, List<Tuple5<String, String, String, String, Map<String, String>>>, String, List<Tuple5<String, String, String, String, String>>, List<Tuple2<String, String>>, List<Tuple3<String, String, Boolean>>, List<String>, List<Tuple3<String, String, Map<String, String>>>, List<String>>> packages() throws CallError, InterruptedException {
/* 182 */     return (List<Tuple20<String, String, String, String, String, String, String, String, Map<String, String>, Map<String, String>, List<String>, List<Tuple10<String, String, Map<String, String>, Map<String, String>, String, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, List<String>>>, List<Tuple5<String, String, String, String, Map<String, String>>>, String, List<Tuple5<String, String, String, String, String>>, List<Tuple2<String, String>>, List<Tuple3<String, String, Boolean>>, List<String>, List<Tuple3<String, String, Map<String, String>>>, List<String>>>)this.service.call("packages", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple20<String, String, String, String, String, String, String, String, Map<String, String>, Map<String, String>, List<String>, List<Tuple10<String, String, Map<String, String>, Map<String, String>, String, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, List<String>>>, List<Tuple5<String, String, String, String, Map<String, String>>>, String, List<Tuple5<String, String, String, String, String>>, List<Tuple2<String, String>>, List<Tuple3<String, String, Boolean>>, List<String>, List<Tuple3<String, String, Map<String, String>>>, List<String>> getPackage2(String param1) throws CallError, InterruptedException {
/* 190 */     return (Tuple20<String, String, String, String, String, String, String, String, Map<String, String>, Map<String, String>, List<String>, List<Tuple10<String, String, Map<String, String>, Map<String, String>, String, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, Map<String, List<String>>, List<String>>>, List<Tuple5<String, String, String, String, Map<String, String>>>, String, List<Tuple5<String, String, String, String, String>>, List<Tuple2<String, String>>, List<Tuple3<String, String, Boolean>>, List<String>, List<Tuple3<String, String, Map<String, String>>>, List<String>>)this.service.call("package", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getPackage(String param1) throws CallError, InterruptedException {
/* 198 */     return this.service.call("getPackage", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getPackageIcon(String param1) throws CallError, InterruptedException {
/* 206 */     return this.service.call("getPackageIcon", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer install(String param1, String param2) throws CallError, InterruptedException {
/* 214 */     return (Integer)this.service.call("install", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer install(String param1, String param2, String param3) throws CallError, InterruptedException {
/* 222 */     return (Integer)this.service.call("install", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer remove(String param1) throws CallError, InterruptedException {
/* 230 */     return (Integer)this.service.call("remove", new Object[] { param1 }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\PackageManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */