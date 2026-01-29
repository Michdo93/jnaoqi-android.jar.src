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
/*     */ public class ALMemoryWatcher
/*     */   extends ALModule
/*     */ {
/*     */   public ALMemoryWatcher(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onEventNotify(String dataName, Object dataValue, Object message) throws CallError, InterruptedException {
/*  29 */     if (this.isAsynchronous) {
/*  30 */       this.service.call("_onEventNotify", new Object[] { dataName, dataValue, message });
/*     */     } else {
/*  32 */       this.service.call("_onEventNotify", new Object[] { dataName, dataValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onKeyRemoved(String dataName, Object dataValue, Object message) throws CallError, InterruptedException {
/*  43 */     if (this.isAsynchronous) {
/*  44 */       this.service.call("_onKeyRemoved", new Object[] { dataName, dataValue, message });
/*     */     } else {
/*  46 */       this.service.call("_onKeyRemoved", new Object[] { dataName, dataValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onKeyTypeChanged(String dataName, Object dataValue, Object message) throws CallError, InterruptedException {
/*  57 */     if (this.isAsynchronous) {
/*  58 */       this.service.call("_onKeyTypeChanged", new Object[] { dataName, dataValue, message });
/*     */     } else {
/*  60 */       this.service.call("_onKeyTypeChanged", new Object[] { dataName, dataValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onKeyAdded(String dataName, Object dataValue, Object message) throws CallError, InterruptedException {
/*  71 */     if (this.isAsynchronous) {
/*  72 */       this.service.call("_onKeyAdded", new Object[] { dataName, dataValue, message });
/*     */     } else {
/*  74 */       this.service.call("_onKeyAdded", new Object[] { dataName, dataValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  82 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  90 */     if (this.isAsynchronous) {
/*  91 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  93 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 101 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 109 */     if (this.isAsynchronous) {
/* 110 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 112 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 121 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 130 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 139 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 149 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 158 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 169 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 179 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 188 */     if (this.isAsynchronous) {
/* 189 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 191 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 200 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 210 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> listeners() throws CallError, InterruptedException {
/* 219 */     return (List<String>)this.service.call("listeners", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addListener(String name, Integer interval) throws CallError, InterruptedException {
/* 229 */     if (this.isAsynchronous) {
/* 230 */       this.service.call("addListener", new Object[] { name, interval });
/*     */     } else {
/* 232 */       this.service.call("addListener", new Object[] { name, interval }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addListener(String name) throws CallError, InterruptedException {
/* 241 */     if (this.isAsynchronous) {
/* 242 */       this.service.call("addListener", new Object[] { name });
/*     */     } else {
/* 244 */       this.service.call("addListener", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addListeners(List<String> listNames, Integer interval) throws CallError, InterruptedException {
/* 254 */     if (this.isAsynchronous) {
/* 255 */       this.service.call("addListeners", new Object[] { listNames, interval });
/*     */     } else {
/* 257 */       this.service.call("addListeners", new Object[] { listNames, interval }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addListeners(List<String> listNames) throws CallError, InterruptedException {
/* 266 */     if (this.isAsynchronous) {
/* 267 */       this.service.call("addListeners", new Object[] { listNames });
/*     */     } else {
/* 269 */       this.service.call("addListeners", new Object[] { listNames }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAllListeners() throws CallError, InterruptedException {
/* 277 */     if (this.isAsynchronous) {
/* 278 */       this.service.call("removeAllListeners", new Object[0]);
/*     */     } else {
/* 280 */       this.service.call("removeAllListeners", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeListener(String name) throws CallError, InterruptedException {
/* 289 */     if (this.isAsynchronous) {
/* 290 */       this.service.call("removeListener", new Object[] { name });
/*     */     } else {
/* 292 */       this.service.call("removeListener", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeListeners(List<String> listNames) throws CallError, InterruptedException {
/* 301 */     if (this.isAsynchronous) {
/* 302 */       this.service.call("removeListeners", new Object[] { listNames });
/*     */     } else {
/* 304 */       this.service.call("removeListeners", new Object[] { listNames }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getData() throws CallError, InterruptedException {
/* 313 */     return this.service.call("getData", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearBuffer() throws CallError, InterruptedException {
/* 321 */     if (this.isAsynchronous) {
/* 322 */       this.service.call("clearBuffer", new Object[0]);
/*     */     } else {
/* 324 */       this.service.call("clearBuffer", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isWatching() throws CallError, InterruptedException {
/* 333 */     return (Boolean)this.service.call("isWatching", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startWatching(Integer period) throws CallError, InterruptedException {
/* 342 */     if (this.isAsynchronous) {
/* 343 */       this.service.call("startWatching", new Object[] { period });
/*     */     } else {
/* 345 */       this.service.call("startWatching", new Object[] { period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopWatching() throws CallError, InterruptedException {
/* 353 */     if (this.isAsynchronous) {
/* 354 */       this.service.call("stopWatching", new Object[0]);
/*     */     } else {
/* 356 */       this.service.call("stopWatching", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _mainThread() throws CallError, InterruptedException {
/* 364 */     if (this.isAsynchronous) {
/* 365 */       this.service.call("_mainThread", new Object[0]);
/*     */     } else {
/* 367 */       this.service.call("_mainThread", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPeriodMs(Integer period) throws CallError, InterruptedException {
/* 376 */     if (this.isAsynchronous) {
/* 377 */       this.service.call("setPeriodMs", new Object[] { period });
/*     */     } else {
/* 379 */       this.service.call("setPeriodMs", new Object[] { period }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALMemoryWatcher.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */