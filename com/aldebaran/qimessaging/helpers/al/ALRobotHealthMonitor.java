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
/*     */ public class ALRobotHealthMonitor
/*     */   extends ALModule
/*     */ {
/*     */   public ALRobotHealthMonitor(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _uploadActiveDiagnosis() throws CallError, InterruptedException {
/*  26 */     if (this.isAsynchronous) {
/*  27 */       this.service.call("_uploadActiveDiagnosis", new Object[0]);
/*     */     } else {
/*  29 */       this.service.call("_uploadActiveDiagnosis", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  37 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  45 */     if (this.isAsynchronous) {
/*  46 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  48 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  56 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/*  64 */     if (this.isAsynchronous) {
/*  65 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/*  67 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/*  76 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/*  85 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/*  94 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 104 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 113 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 124 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 134 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 143 */     if (this.isAsynchronous) {
/* 144 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 146 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 155 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 165 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _start() throws CallError, InterruptedException {
/* 174 */     if (this.isAsynchronous) {
/* 175 */       this.service.call("_start", new Object[0]);
/*     */     } else {
/* 177 */       this.service.call("_start", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stop() throws CallError, InterruptedException {
/* 185 */     if (this.isAsynchronous) {
/* 186 */       this.service.call("_stop", new Object[0]);
/*     */     } else {
/* 188 */       this.service.call("_stop", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _mainThread() throws CallError, InterruptedException {
/* 196 */     if (this.isAsynchronous) {
/* 197 */       this.service.call("_mainThread", new Object[0]);
/*     */     } else {
/* 199 */       this.service.call("_mainThread", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _enableNetwork(Boolean param1) throws CallError, InterruptedException {
/* 207 */     if (this.isAsynchronous) {
/* 208 */       this.service.call("_enableNetwork", new Object[] { param1 });
/*     */     } else {
/* 210 */       this.service.call("_enableNetwork", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setNetworkVerboseLevel(Integer param1) throws CallError, InterruptedException {
/* 218 */     if (this.isAsynchronous) {
/* 219 */       this.service.call("_setNetworkVerboseLevel", new Object[] { param1 });
/*     */     } else {
/* 221 */       this.service.call("_setNetworkVerboseLevel", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setTimeInMinutePassiveDiagLoop(Integer timeInMinutePassiveDiagLoop) throws CallError, InterruptedException {
/* 230 */     if (this.isAsynchronous) {
/* 231 */       this.service.call("_setTimeInMinutePassiveDiagLoop", new Object[] { timeInMinutePassiveDiagLoop });
/*     */     } else {
/* 233 */       this.service.call("_setTimeInMinutePassiveDiagLoop", new Object[] { timeInMinutePassiveDiagLoop }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getTimeInMinutePassiveDiagLoop() throws CallError, InterruptedException {
/* 241 */     return (Integer)this.service.call("_getTimeInMinutePassiveDiagLoop", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onConnectivityChanged(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 252 */     if (this.isAsynchronous) {
/* 253 */       this.service.call("_onConnectivityChanged", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 255 */       this.service.call("_onConnectivityChanged", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onEventNotify(String dataName, Object dataValue, Object message) throws CallError, InterruptedException {
/* 266 */     if (this.isAsynchronous) {
/* 267 */       this.service.call("_onEventNotify", new Object[] { dataName, dataValue, message });
/*     */     } else {
/* 269 */       this.service.call("_onEventNotify", new Object[] { dataName, dataValue, message }).get();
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
/* 280 */     if (this.isAsynchronous) {
/* 281 */       this.service.call("_onKeyAdded", new Object[] { dataName, dataValue, message });
/*     */     } else {
/* 283 */       this.service.call("_onKeyAdded", new Object[] { dataName, dataValue, message }).get();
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
/* 294 */     if (this.isAsynchronous) {
/* 295 */       this.service.call("_onKeyRemoved", new Object[] { dataName, dataValue, message });
/*     */     } else {
/* 297 */       this.service.call("_onKeyRemoved", new Object[] { dataName, dataValue, message }).get();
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
/* 308 */     if (this.isAsynchronous) {
/* 309 */       this.service.call("_onKeyTypeChanged", new Object[] { dataName, dataValue, message });
/*     */     } else {
/* 311 */       this.service.call("_onKeyTypeChanged", new Object[] { dataName, dataValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onNetworkServiceAdded(String eventName, Object serviceId, String subscriberIdentifier) throws CallError, InterruptedException {
/* 322 */     if (this.isAsynchronous) {
/* 323 */       this.service.call("_onNetworkServiceAdded", new Object[] { eventName, serviceId, subscriberIdentifier });
/*     */     } else {
/* 325 */       this.service.call("_onNetworkServiceAdded", new Object[] { eventName, serviceId, subscriberIdentifier }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onNetworkServiceRemoved(String eventName, Object serviceId, String subscriberIdentifier) throws CallError, InterruptedException {
/* 336 */     if (this.isAsynchronous) {
/* 337 */       this.service.call("_onNetworkServiceRemoved", new Object[] { eventName, serviceId, subscriberIdentifier });
/*     */     } else {
/* 339 */       this.service.call("_onNetworkServiceRemoved", new Object[] { eventName, serviceId, subscriberIdentifier }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onNetworkServiceStateChanged(String eventName, Object serviceState, String subscriberIdentifier) throws CallError, InterruptedException {
/* 350 */     if (this.isAsynchronous) {
/* 351 */       this.service.call("_onNetworkServiceStateChanged", new Object[] { eventName, serviceState, subscriberIdentifier });
/*     */     } else {
/* 353 */       this.service.call("_onNetworkServiceStateChanged", new Object[] { eventName, serviceState, subscriberIdentifier }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALRobotHealthMonitor.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */