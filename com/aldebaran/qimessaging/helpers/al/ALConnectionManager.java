/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALConnectionManager
/*     */   extends ALModule
/*     */ {
/*     */   public ALConnectionManager(Session session) {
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
/*     */   public Object services() throws CallError, InterruptedException {
/*  53 */     return this.service.call("services", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object serviceName(String param1) throws CallError, InterruptedException {
/*  61 */     return this.service.call("service", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void scan(String param1) throws CallError, InterruptedException {
/*  69 */     if (this.isAsynchronous) {
/*  70 */       this.service.call("scan", new Object[] { param1 });
/*     */     } else {
/*  72 */       this.service.call("scan", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void scan() throws CallError, InterruptedException {
/*  80 */     if (this.isAsynchronous) {
/*  81 */       this.service.call("scan", new Object[0]);
/*     */     } else {
/*  83 */       this.service.call("scan", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setServiceConfiguration(Object param1) throws CallError, InterruptedException {
/*  91 */     if (this.isAsynchronous) {
/*  92 */       this.service.call("setServiceConfiguration", new Object[] { param1 });
/*     */     } else {
/*  94 */       this.service.call("setServiceConfiguration", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setServiceInput(Object param1) throws CallError, InterruptedException {
/* 102 */     if (this.isAsynchronous) {
/* 103 */       this.service.call("setServiceInput", new Object[] { param1 });
/*     */     } else {
/* 105 */       this.service.call("setServiceInput", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String state() throws CallError, InterruptedException {
/* 113 */     return (String)this.service.call("state", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void forget(String param1) throws CallError, InterruptedException {
/* 121 */     if (this.isAsynchronous) {
/* 122 */       this.service.call("forget", new Object[] { param1 });
/*     */     } else {
/* 124 */       this.service.call("forget", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void connect(String param1) throws CallError, InterruptedException {
/* 132 */     if (this.isAsynchronous) {
/* 133 */       this.service.call("connect", new Object[] { param1 });
/*     */     } else {
/* 135 */       this.service.call("connect", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disconnect(String param1) throws CallError, InterruptedException {
/* 143 */     if (this.isAsynchronous) {
/* 144 */       this.service.call("disconnect", new Object[] { param1 });
/*     */     } else {
/* 146 */       this.service.call("disconnect", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object technologies() throws CallError, InterruptedException {
/* 154 */     return this.service.call("technologies", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableTethering(String param1, String param2, String param3) throws CallError, InterruptedException {
/* 162 */     if (this.isAsynchronous) {
/* 163 */       this.service.call("enableTethering", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 165 */       this.service.call("enableTethering", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableTethering(String param1) throws CallError, InterruptedException {
/* 173 */     if (this.isAsynchronous) {
/* 174 */       this.service.call("enableTethering", new Object[] { param1 });
/*     */     } else {
/* 176 */       this.service.call("enableTethering", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disableTethering(String param1) throws CallError, InterruptedException {
/* 184 */     if (this.isAsynchronous) {
/* 185 */       this.service.call("disableTethering", new Object[] { param1 });
/*     */     } else {
/* 187 */       this.service.call("disableTethering", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getTetheringEnable(String param1) throws CallError, InterruptedException {
/* 195 */     return (Boolean)this.service.call("getTetheringEnable", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String tetheringName(String param1) throws CallError, InterruptedException {
/* 203 */     return (String)this.service.call("tetheringName", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String tetheringPassphrase(String param1) throws CallError, InterruptedException {
/* 211 */     return (String)this.service.call("tetheringPassphrase", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> countries() throws CallError, InterruptedException {
/* 219 */     return (List<String>)this.service.call("countries", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCountry(String param1) throws CallError, InterruptedException {
/* 227 */     if (this.isAsynchronous) {
/* 228 */       this.service.call("setCountry", new Object[] { param1 });
/*     */     } else {
/* 230 */       this.service.call("setCountry", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String country() throws CallError, InterruptedException {
/* 238 */     return (String)this.service.call("country", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object interfaces() throws CallError, InterruptedException {
/* 246 */     return this.service.call("interfaces", new Object[0]).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALConnectionManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */