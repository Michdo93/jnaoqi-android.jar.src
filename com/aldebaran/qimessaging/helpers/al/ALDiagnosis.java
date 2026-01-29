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
/*     */ public class ALDiagnosis
/*     */   extends ALModule
/*     */ {
/*     */   public ALDiagnosis(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _clearActiveDiagnosis() throws CallError, InterruptedException {
/*  26 */     if (this.isAsynchronous) {
/*  27 */       this.service.call("_clearActiveDiagnosis", new Object[0]);
/*     */     } else {
/*  29 */       this.service.call("_clearActiveDiagnosis", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setLogToFileEnabled(Boolean param1) throws CallError, InterruptedException {
/*  37 */     if (this.isAsynchronous) {
/*  38 */       this.service.call("_setLogToFileEnabled", new Object[] { param1 });
/*     */     } else {
/*  40 */       this.service.call("_setLogToFileEnabled", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  48 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  56 */     if (this.isAsynchronous) {
/*  57 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  59 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  67 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/*  75 */     if (this.isAsynchronous) {
/*  76 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/*  78 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/*  87 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/*  96 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 105 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 115 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 124 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 135 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 145 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 154 */     if (this.isAsynchronous) {
/* 155 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 157 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 166 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 176 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getPassiveDiagnosis() throws CallError, InterruptedException {
/* 184 */     return this.service.call("getPassiveDiagnosis", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getActiveDiagnosis() throws CallError, InterruptedException {
/* 192 */     return this.service.call("getActiveDiagnosis", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEnableNotification(Boolean enable) throws CallError, InterruptedException {
/* 201 */     if (this.isAsynchronous) {
/* 202 */       this.service.call("setEnableNotification", new Object[] { enable });
/*     */     } else {
/* 204 */       this.service.call("setEnableNotification", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isNotificationEnabled() throws CallError, InterruptedException {
/* 213 */     return (Boolean)this.service.call("isNotificationEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _run() throws CallError, InterruptedException {
/* 221 */     return (Boolean)this.service.call("_run", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _run(String diagnosisFamily) throws CallError, InterruptedException {
/* 230 */     return (Boolean)this.service.call("_run", new Object[] { diagnosisFamily }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _getFamilyNames() throws CallError, InterruptedException {
/* 238 */     return (List<String>)this.service.call("_getFamilyNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _getActiveDiagnosisSummary() throws CallError, InterruptedException {
/* 246 */     return this.service.call("_getActiveDiagnosisSummary", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _getPassiveDiagnosisSummary(Boolean clearBuffers) throws CallError, InterruptedException {
/* 255 */     return this.service.call("_getPassiveDiagnosisSummary", new Object[] { clearBuffers }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _wakeUpStartedCallBack() throws CallError, InterruptedException {
/* 263 */     if (this.isAsynchronous) {
/* 264 */       this.service.call("_wakeUpStartedCallBack", new Object[0]);
/*     */     } else {
/* 266 */       this.service.call("_wakeUpStartedCallBack", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _wakeUpFinishedCallBack() throws CallError, InterruptedException {
/* 274 */     if (this.isAsynchronous) {
/* 275 */       this.service.call("_wakeUpFinishedCallBack", new Object[0]);
/*     */     } else {
/* 277 */       this.service.call("_wakeUpFinishedCallBack", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _restStartedCallBack() throws CallError, InterruptedException {
/* 285 */     if (this.isAsynchronous) {
/* 286 */       this.service.call("_restStartedCallBack", new Object[0]);
/*     */     } else {
/* 288 */       this.service.call("_restStartedCallBack", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _restFinishedCallBack() throws CallError, InterruptedException {
/* 296 */     if (this.isAsynchronous) {
/* 297 */       this.service.call("_restFinishedCallBack", new Object[0]);
/*     */     } else {
/* 299 */       this.service.call("_restFinishedCallBack", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _naoqiReadyCallBack() throws CallError, InterruptedException {
/* 307 */     if (this.isAsynchronous) {
/* 308 */       this.service.call("_naoqiReadyCallBack", new Object[0]);
/*     */     } else {
/* 310 */       this.service.call("_naoqiReadyCallBack", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _robotIsFallingCallBack() throws CallError, InterruptedException {
/* 318 */     if (this.isAsynchronous) {
/* 319 */       this.service.call("_robotIsFallingCallBack", new Object[0]);
/*     */     } else {
/* 321 */       this.service.call("_robotIsFallingCallBack", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALDiagnosis.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */