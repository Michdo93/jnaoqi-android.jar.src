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
/*     */ public class ALFrameManager
/*     */   extends ALModule
/*     */ {
/*     */   public ALFrameManager(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gotoAndPlay(String id, String frame) throws CallError, InterruptedException {
/*  28 */     if (this.isAsynchronous) {
/*  29 */       this.service.call("gotoAndPlay", new Object[] { id, frame });
/*     */     } else {
/*  31 */       this.service.call("gotoAndPlay", new Object[] { id, frame }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _newBoxFromFile(String xmlFilePath, String path) throws CallError, InterruptedException {
/*  42 */     return (String)this.service.call("_newBoxFromFile", new Object[] { xmlFilePath, path }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMotionLength(String id) throws CallError, InterruptedException {
/*  52 */     return (Float)this.service.call("getMotionLength", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPreferenceUpdated(String key, Object value, String message) throws CallError, InterruptedException {
/*  63 */     if (this.isAsynchronous) {
/*  64 */       this.service.call("_onPreferenceUpdated", new Object[] { key, value, message });
/*     */     } else {
/*  66 */       this.service.call("_onPreferenceUpdated", new Object[] { key, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPreferencesSynchronized(String key, Object value, String message) throws CallError, InterruptedException {
/*  77 */     if (this.isAsynchronous) {
/*  78 */       this.service.call("_onPreferencesSynchronized", new Object[] { key, value, message });
/*     */     } else {
/*  80 */       this.service.call("_onPreferencesSynchronized", new Object[] { key, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gotoAndStop(String id, String frame) throws CallError, InterruptedException {
/*  90 */     if (this.isAsynchronous) {
/*  91 */       this.service.call("gotoAndStop", new Object[] { id, frame });
/*     */     } else {
/*  93 */       this.service.call("gotoAndStop", new Object[] { id, frame }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gotoAndStop(String id, Integer frame) throws CallError, InterruptedException {
/* 103 */     if (this.isAsynchronous) {
/* 104 */       this.service.call("gotoAndStop", new Object[] { id, frame });
/*     */     } else {
/* 106 */       this.service.call("gotoAndStop", new Object[] { id, frame }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gotoAndPlay(String id, Integer frame) throws CallError, InterruptedException {
/* 116 */     if (this.isAsynchronous) {
/* 117 */       this.service.call("gotoAndPlay", new Object[] { id, frame });
/*     */     } else {
/* 119 */       this.service.call("gotoAndPlay", new Object[] { id, frame }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _dataChanged(String dataName, Object data, String message) throws CallError, InterruptedException {
/* 130 */     if (this.isAsynchronous) {
/* 131 */       this.service.call("_dataChanged", new Object[] { dataName, data, message });
/*     */     } else {
/* 133 */       this.service.call("_dataChanged", new Object[] { dataName, data, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> behaviors() throws CallError, InterruptedException {
/* 142 */     return (List<String>)this.service.call("behaviors", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _startBenchmark() throws CallError, InterruptedException {
/* 150 */     if (this.isAsynchronous) {
/* 151 */       this.service.call("_startBenchmark", new Object[0]);
/*     */     } else {
/* 153 */       this.service.call("_startBenchmark", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _stopBenchmark() throws CallError, InterruptedException {
/* 162 */     return (String)this.service.call("_stopBenchmark", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _waitForStopped(String fmid) throws CallError, InterruptedException {
/* 171 */     if (this.isAsynchronous) {
/* 172 */       this.service.call("_waitForStopped", new Object[] { fmid });
/*     */     } else {
/* 174 */       this.service.call("_waitForStopped", new Object[] { fmid }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _reportError(String fmid, String boxid, String error) throws CallError, InterruptedException {
/* 185 */     if (this.isAsynchronous) {
/* 186 */       this.service.call("_reportError", new Object[] { fmid, boxid, error });
/*     */     } else {
/* 188 */       this.service.call("_reportError", new Object[] { fmid, boxid, error }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 196 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 204 */     if (this.isAsynchronous) {
/* 205 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 207 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 215 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 223 */     if (this.isAsynchronous) {
/* 224 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 226 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 235 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 244 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 253 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 263 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 272 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 283 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 293 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 302 */     if (this.isAsynchronous) {
/* 303 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 305 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 314 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 324 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String newBehaviorFromFile(String xmlFilePath, String behName) throws CallError, InterruptedException {
/* 335 */     return (String)this.service.call("newBehaviorFromFile", new Object[] { xmlFilePath, behName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String newBehavior(String path, String xmlFile) throws CallError, InterruptedException {
/* 346 */     return (String)this.service.call("newBehavior", new Object[] { path, xmlFile }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String newBehaviorFromChoregraphe() throws CallError, InterruptedException {
/* 355 */     return (String)this.service.call("newBehaviorFromChoregraphe", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void completeBehavior(String id) throws CallError, InterruptedException {
/* 364 */     if (this.isAsynchronous) {
/* 365 */       this.service.call("completeBehavior", new Object[] { id });
/*     */     } else {
/* 367 */       this.service.call("completeBehavior", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteBehavior(String id) throws CallError, InterruptedException {
/* 376 */     if (this.isAsynchronous) {
/* 377 */       this.service.call("deleteBehavior", new Object[] { id });
/*     */     } else {
/* 379 */       this.service.call("deleteBehavior", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playBehavior(String id) throws CallError, InterruptedException {
/* 388 */     if (this.isAsynchronous) {
/* 389 */       this.service.call("playBehavior", new Object[] { id });
/*     */     } else {
/* 391 */       this.service.call("playBehavior", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exitBehavior(String id) throws CallError, InterruptedException {
/* 400 */     if (this.isAsynchronous) {
/* 401 */       this.service.call("exitBehavior", new Object[] { id });
/*     */     } else {
/* 403 */       this.service.call("exitBehavior", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isBehaviorRunning(String id) throws CallError, InterruptedException {
/* 413 */     return (Boolean)this.service.call("isBehaviorRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cleanBehaviors() throws CallError, InterruptedException {
/* 421 */     if (this.isAsynchronous) {
/* 422 */       this.service.call("cleanBehaviors", new Object[0]);
/*     */     } else {
/* 424 */       this.service.call("cleanBehaviors", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBehaviorPath(String id) throws CallError, InterruptedException {
/* 434 */     return (String)this.service.call("getBehaviorPath", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createTimeline(String timelineContent) throws CallError, InterruptedException {
/* 444 */     return (String)this.service.call("createTimeline", new Object[] { timelineContent }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playTimeline(String id) throws CallError, InterruptedException {
/* 453 */     if (this.isAsynchronous) {
/* 454 */       this.service.call("playTimeline", new Object[] { id });
/*     */     } else {
/* 456 */       this.service.call("playTimeline", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopTimeline(String id) throws CallError, InterruptedException {
/* 465 */     if (this.isAsynchronous) {
/* 466 */       this.service.call("stopTimeline", new Object[] { id });
/*     */     } else {
/* 468 */       this.service.call("stopTimeline", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimelineFps(String id, Integer fps) throws CallError, InterruptedException {
/* 478 */     if (this.isAsynchronous) {
/* 479 */       this.service.call("setTimelineFps", new Object[] { id, fps });
/*     */     } else {
/* 481 */       this.service.call("setTimelineFps", new Object[] { id, fps }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getTimelineFps(String id) throws CallError, InterruptedException {
/* 491 */     return (Integer)this.service.call("getTimelineFps", new Object[] { id }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALFrameManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */