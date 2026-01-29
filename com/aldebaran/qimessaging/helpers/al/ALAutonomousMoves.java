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
/*     */ public class ALAutonomousMoves
/*     */   extends ALModule
/*     */ {
/*     */   public ALAutonomousMoves(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _disableBackgroundPosture() throws CallError, InterruptedException {
/*  26 */     if (this.isAsynchronous) {
/*  27 */       this.service.call("_disableBackgroundPosture", new Object[0]);
/*     */     } else {
/*  29 */       this.service.call("_disableBackgroundPosture", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _activeListeningCallback(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/*  40 */     if (this.isAsynchronous) {
/*  41 */       this.service.call("_activeListeningCallback", new Object[] { memoryKey, value, message });
/*     */     } else {
/*  43 */       this.service.call("_activeListeningCallback", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _postureFamilyChangedCallback(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/*  54 */     if (this.isAsynchronous) {
/*  55 */       this.service.call("_postureFamilyChangedCallback", new Object[] { memoryKey, value, message });
/*     */     } else {
/*  57 */       this.service.call("_postureFamilyChangedCallback", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _asrStatusCallback(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/*  68 */     if (this.isAsynchronous) {
/*  69 */       this.service.call("_asrStatusCallback", new Object[] { memoryKey, value, message });
/*     */     } else {
/*  71 */       this.service.call("_asrStatusCallback", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  79 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  87 */     if (this.isAsynchronous) {
/*  88 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  90 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  98 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 106 */     if (this.isAsynchronous) {
/* 107 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 109 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 118 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 127 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 136 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 146 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 155 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 166 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 176 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 185 */     if (this.isAsynchronous) {
/* 186 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 188 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 197 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 207 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startSmallDisplacements() throws CallError, InterruptedException {
/* 215 */     if (this.isAsynchronous) {
/* 216 */       this.service.call("startSmallDisplacements", new Object[0]);
/*     */     } else {
/* 218 */       this.service.call("startSmallDisplacements", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopSmallDisplacements() throws CallError, InterruptedException {
/* 226 */     if (this.isAsynchronous) {
/* 227 */       this.service.call("stopSmallDisplacements", new Object[0]);
/*     */     } else {
/* 229 */       this.service.call("stopSmallDisplacements", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _moveForward() throws CallError, InterruptedException {
/* 237 */     if (this.isAsynchronous) {
/* 238 */       this.service.call("_moveForward", new Object[0]);
/*     */     } else {
/* 240 */       this.service.call("_moveForward", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _moveBackward() throws CallError, InterruptedException {
/* 248 */     if (this.isAsynchronous) {
/* 249 */       this.service.call("_moveBackward", new Object[0]);
/*     */     } else {
/* 251 */       this.service.call("_moveBackward", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _moveSides() throws CallError, InterruptedException {
/* 259 */     if (this.isAsynchronous) {
/* 260 */       this.service.call("_moveSides", new Object[0]);
/*     */     } else {
/* 262 */       this.service.call("_moveSides", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _moveRandomly() throws CallError, InterruptedException {
/* 270 */     if (this.isAsynchronous) {
/* 271 */       this.service.call("_moveRandomly", new Object[0]);
/*     */     } else {
/* 273 */       this.service.call("_moveRandomly", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setExpressiveListeningEnabled(Boolean enable) throws CallError, InterruptedException {
/* 282 */     if (this.isAsynchronous) {
/* 283 */       this.service.call("setExpressiveListeningEnabled", new Object[] { enable });
/*     */     } else {
/* 285 */       this.service.call("setExpressiveListeningEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setExpressiveListeningEnabled(Boolean enable, String bodypart) throws CallError, InterruptedException {
/* 295 */     if (this.isAsynchronous) {
/* 296 */       this.service.call("_setExpressiveListeningEnabled", new Object[] { enable, bodypart });
/*     */     } else {
/* 298 */       this.service.call("_setExpressiveListeningEnabled", new Object[] { enable, bodypart }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getExpressiveListeningEnabled() throws CallError, InterruptedException {
/* 307 */     return (Boolean)this.service.call("getExpressiveListeningEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _getExpressiveListeningEnabled(String bodypart) throws CallError, InterruptedException {
/* 317 */     return (Boolean)this.service.call("_getExpressiveListeningEnabled", new Object[] { bodypart }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _startExpressiveListening() throws CallError, InterruptedException {
/* 325 */     if (this.isAsynchronous) {
/* 326 */       this.service.call("_startExpressiveListening", new Object[0]);
/*     */     } else {
/* 328 */       this.service.call("_startExpressiveListening", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _expressiveListeningHeadNode() throws CallError, InterruptedException {
/* 336 */     if (this.isAsynchronous) {
/* 337 */       this.service.call("_expressiveListeningHeadNode", new Object[0]);
/*     */     } else {
/* 339 */       this.service.call("_expressiveListeningHeadNode", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopExpressiveListening() throws CallError, InterruptedException {
/* 347 */     if (this.isAsynchronous) {
/* 348 */       this.service.call("_stopExpressiveListening", new Object[0]);
/*     */     } else {
/* 350 */       this.service.call("_stopExpressiveListening", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _enableJapaneseBackgroundPosture() throws CallError, InterruptedException {
/* 358 */     if (this.isAsynchronous) {
/* 359 */       this.service.call("_enableJapaneseBackgroundPosture", new Object[0]);
/*     */     } else {
/* 361 */       this.service.call("_enableJapaneseBackgroundPosture", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _enableDefaultBackgroundPosture() throws CallError, InterruptedException {
/* 369 */     if (this.isAsynchronous) {
/* 370 */       this.service.call("_enableDefaultBackgroundPosture", new Object[0]);
/*     */     } else {
/* 372 */       this.service.call("_enableDefaultBackgroundPosture", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALAutonomousMoves.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */