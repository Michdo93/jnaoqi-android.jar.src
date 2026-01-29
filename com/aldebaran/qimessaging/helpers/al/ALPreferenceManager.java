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
/*     */ public class ALPreferenceManager
/*     */   extends ALModule
/*     */ {
/*     */   public ALPreferenceManager(Session session) {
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
/*     */   public void exit() throws CallError, InterruptedException {
/*  53 */     if (this.isAsynchronous) {
/*  54 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/*  56 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/*  65 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/*  74 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/*  83 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/*  93 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 102 */     return this.service.call("getModuleHelp", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean wait(Integer id, Integer timeoutPeriod) throws CallError, InterruptedException {
/* 113 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 123 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 132 */     if (this.isAsynchronous) {
/* 133 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 135 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 144 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 154 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getValue(String domain, String setting) throws CallError, InterruptedException {
/* 165 */     return this.service.call("getValue", new Object[] { domain, setting }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(String domain, String setting, Object value) throws CallError, InterruptedException {
/* 176 */     if (this.isAsynchronous) {
/* 177 */       this.service.call("setValue", new Object[] { domain, setting, value });
/*     */     } else {
/* 179 */       this.service.call("setValue", new Object[] { domain, setting, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<List<Object>> getValueList(String domain) throws CallError, InterruptedException {
/* 189 */     return (List<List<Object>>)this.service.call("getValueList", new Object[] { domain }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getDomainList() throws CallError, InterruptedException {
/* 198 */     return (List<String>)this.service.call("getDomainList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeValue(String domain, String setting) throws CallError, InterruptedException {
/* 208 */     if (this.isAsynchronous) {
/* 209 */       this.service.call("removeValue", new Object[] { domain, setting });
/*     */     } else {
/* 211 */       this.service.call("removeValue", new Object[] { domain, setting }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeDomainValues(String domain) throws CallError, InterruptedException {
/* 220 */     if (this.isAsynchronous) {
/* 221 */       this.service.call("removeDomainValues", new Object[] { domain });
/*     */     } else {
/* 223 */       this.service.call("removeDomainValues", new Object[] { domain }).get();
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
/*     */   public void importPrefFile(String domain, String applicationName, String filename, Boolean override) throws CallError, InterruptedException {
/* 235 */     if (this.isAsynchronous) {
/* 236 */       this.service.call("importPrefFile", new Object[] { domain, applicationName, filename, override });
/*     */     } else {
/* 238 */       this.service.call("importPrefFile", new Object[] { domain, applicationName, filename, override }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() throws CallError, InterruptedException {
/* 246 */     if (this.isAsynchronous) {
/* 247 */       this.service.call("update", new Object[0]);
/*     */     } else {
/* 249 */       this.service.call("update", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setFromCloud(String domain, String setting, Object value) throws CallError, InterruptedException {
/* 260 */     if (this.isAsynchronous) {
/* 261 */       this.service.call("_setFromCloud", new Object[] { domain, setting, value });
/*     */     } else {
/* 263 */       this.service.call("_setFromCloud", new Object[] { domain, setting, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _restart(String url, String path) throws CallError, InterruptedException {
/* 273 */     if (this.isAsynchronous) {
/* 274 */       this.service.call("_restart", new Object[] { url, path });
/*     */     } else {
/* 276 */       this.service.call("_restart", new Object[] { url, path }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALPreferenceManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */