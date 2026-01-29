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
/*     */ public class ALRobotPosture
/*     */   extends ALModule
/*     */ {
/*     */   public ALRobotPosture(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _saveCurrentPosture(Integer param1) throws CallError, InterruptedException {
/*  26 */     return (Boolean)this.service.call("_saveCurrentPosture", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _addNeighbourToPosture(Integer param1, Integer param2, Float param3) throws CallError, InterruptedException {
/*  34 */     return (Boolean)this.service.call("_addNeighbourToPosture", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _resavePosture(Integer param1) throws CallError, InterruptedException {
/*  42 */     return (Boolean)this.service.call("_resavePosture", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _unBindPostures(Integer param1, Integer param2) throws CallError, InterruptedException {
/*  50 */     return (Boolean)this.service.call("_unBindPostures", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _erasePosture(Integer param1) throws CallError, InterruptedException {
/*  58 */     return (Boolean)this.service.call("_erasePosture", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _setAntiCollision(Integer param1, Boolean param2) throws CallError, InterruptedException {
/*  66 */     return (Boolean)this.service.call("_setAntiCollision", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _loadPostureLibraryFromName(String param1) throws CallError, InterruptedException {
/*  74 */     return (Boolean)this.service.call("_loadPostureLibraryFromName", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> _getCurrentPath() throws CallError, InterruptedException {
/*  82 */     return (List<Float>)this.service.call("_getCurrentPath", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _isStandCallBack(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  90 */     if (this.isAsynchronous) {
/*  91 */       this.service.call("_isStandCallBack", new Object[] { param1, param2, param3 });
/*     */     } else {
/*  93 */       this.service.call("_isStandCallBack", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _savePostureLibrary(String param1) throws CallError, InterruptedException {
/* 101 */     return (Boolean)this.service.call("_savePostureLibrary", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float _getArticularDistanceToPosture(Integer param1) throws CallError, InterruptedException {
/* 109 */     return (Float)this.service.call("_getArticularDistanceToPosture", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _setCost(Integer param1, Float param2) throws CallError, InterruptedException {
/* 117 */     return (Boolean)this.service.call("_setCost", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> _getCartesianDistanceVector(Integer param1) throws CallError, InterruptedException {
/* 125 */     return (List<Float>)this.service.call("_getCartesianDistanceVector", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> _getPostureIdList() throws CallError, InterruptedException {
/* 133 */     return (List<Integer>)this.service.call("_getPostureIdList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isReachable(Integer param1) throws CallError, InterruptedException {
/* 141 */     return (Boolean)this.service.call("_isReachable", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _generateCartesianMap() throws CallError, InterruptedException {
/* 149 */     if (this.isAsynchronous) {
/* 150 */       this.service.call("_generateCartesianMap", new Object[0]);
/*     */     } else {
/* 152 */       this.service.call("_generateCartesianMap", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _getPostureZ(Float param1) throws CallError, InterruptedException {
/* 160 */     return this.service.call("_getPostureZ", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _getPostureNoZ() throws CallError, InterruptedException {
/* 168 */     return this.service.call("_getPostureNoZ", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _saveCurrentPostureWithName(Integer param1, String param2) throws CallError, InterruptedException {
/* 176 */     return (Boolean)this.service.call("_saveCurrentPostureWithName", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _applyPostures(List<Integer> param1, Float param2, Boolean param3, Boolean param4) throws CallError, InterruptedException {
/* 184 */     return (Boolean)this.service.call("_applyPostures", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _setSlowFactor(Integer param1, Integer param2, Float param3) throws CallError, InterruptedException {
/* 192 */     return (Boolean)this.service.call("_setSlowFactor", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _eraseAllPostures() throws CallError, InterruptedException {
/* 200 */     return (Boolean)this.service.call("_eraseAllPostures", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _bindPostures(Integer param1, Integer param2, Float param3, Float param4) throws CallError, InterruptedException {
/* 208 */     return (Boolean)this.service.call("_bindPostures", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _removeNeighbourFromPosture(Integer param1, Integer param2) throws CallError, InterruptedException {
/* 216 */     return (Boolean)this.service.call("_removeNeighbourFromPosture", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _getCartesianDistanceToPosture(Integer param1) throws CallError, InterruptedException {
/* 224 */     return this.service.call("_getCartesianDistanceToPosture", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getLibrarySize() throws CallError, InterruptedException {
/* 232 */     return (Integer)this.service.call("_getLibrarySize", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 240 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 248 */     if (this.isAsynchronous) {
/* 249 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 251 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 259 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 267 */     if (this.isAsynchronous) {
/* 268 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 270 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 279 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 288 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 297 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 307 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 316 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 327 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 337 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 346 */     if (this.isAsynchronous) {
/* 347 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 349 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 358 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 368 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPostureFamily() throws CallError, InterruptedException {
/* 377 */     return (String)this.service.call("getPostureFamily", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean goToPosture(String postureName, Float maxSpeedFraction) throws CallError, InterruptedException {
/* 388 */     return (Boolean)this.service.call("goToPosture", new Object[] { postureName, maxSpeedFraction }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean applyPosture(String postureName, Float maxSpeedFraction) throws CallError, InterruptedException {
/* 399 */     return (Boolean)this.service.call("applyPosture", new Object[] { postureName, maxSpeedFraction }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopMove() throws CallError, InterruptedException {
/* 407 */     if (this.isAsynchronous) {
/* 408 */       this.service.call("stopMove", new Object[0]);
/*     */     } else {
/* 410 */       this.service.call("stopMove", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getPostureList() throws CallError, InterruptedException {
/* 418 */     return (List<String>)this.service.call("getPostureList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getPostureFamilyList() throws CallError, InterruptedException {
/* 426 */     return (List<String>)this.service.call("getPostureFamilyList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxTryNumber(Integer pMaxTryNumber) throws CallError, InterruptedException {
/* 435 */     if (this.isAsynchronous) {
/* 436 */       this.service.call("setMaxTryNumber", new Object[] { pMaxTryNumber });
/*     */     } else {
/* 438 */       this.service.call("setMaxTryNumber", new Object[] { pMaxTryNumber }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPosture() throws CallError, InterruptedException {
/* 446 */     return (String)this.service.call("getPosture", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _isRobotInPosture(String param1, Float param2, Float param3) throws CallError, InterruptedException {
/* 454 */     return this.service.call("_isRobotInPosture", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isRobotInPostureId(Integer param1, Float param2, Float param3) throws CallError, InterruptedException {
/* 462 */     return (Boolean)this.service.call("_isRobotInPostureId", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _getPosture() throws CallError, InterruptedException {
/* 470 */     return this.service.call("_getPosture", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _setPostureId(Integer param1, Float param2) throws CallError, InterruptedException {
/* 478 */     return (Boolean)this.service.call("_setPostureId", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _goToPostureId(Integer param1, Float param2) throws CallError, InterruptedException {
/* 486 */     return (Boolean)this.service.call("_goToPostureId", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _namePosture(Integer param1, String param2) throws CallError, InterruptedException {
/* 494 */     return (Boolean)this.service.call("_namePosture", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _renamePosture(String param1, String param2) throws CallError, InterruptedException {
/* 502 */     return (Boolean)this.service.call("_renamePosture", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALRobotPosture.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */