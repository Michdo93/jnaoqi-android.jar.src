/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALTracker
/*     */   extends ALModule
/*     */ {
/*     */   public ALTracker(Session session) {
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
/*     */   public List<Float> getTargetPosition(Integer pFrame) throws CallError, InterruptedException {
/* 164 */     return (List<Float>)this.service.call("getTargetPosition", new Object[] { pFrame }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> getRobotPosition() throws CallError, InterruptedException {
/* 173 */     return (List<Float>)this.service.call("getRobotPosition", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isActive() throws CallError, InterruptedException {
/* 182 */     return (Boolean)this.service.call("isActive", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isNewTargetDetected() throws CallError, InterruptedException {
/* 191 */     return (Boolean)this.service.call("isNewTargetDetected", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRelativePosition(Object target) throws CallError, InterruptedException {
/* 200 */     if (this.isAsynchronous) {
/* 201 */       this.service.call("setRelativePosition", new Object[] { target });
/*     */     } else {
/* 203 */       this.service.call("setRelativePosition", new Object[] { target }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getRelativePosition() throws CallError, InterruptedException {
/* 212 */     return this.service.call("getRelativePosition", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTargetCoordinates(Object pCoord) throws CallError, InterruptedException {
/* 221 */     if (this.isAsynchronous) {
/* 222 */       this.service.call("setTargetCoordinates", new Object[] { pCoord });
/*     */     } else {
/* 224 */       this.service.call("setTargetCoordinates", new Object[] { pCoord }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getTargetCoordinates() throws CallError, InterruptedException {
/* 233 */     return this.service.call("getTargetCoordinates", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMode(String pMode) throws CallError, InterruptedException {
/* 242 */     if (this.isAsynchronous) {
/* 243 */       this.service.call("setMode", new Object[] { pMode });
/*     */     } else {
/* 245 */       this.service.call("setMode", new Object[] { pMode }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMode() throws CallError, InterruptedException {
/* 254 */     return (String)this.service.call("getMode", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getAvailableModes() throws CallError, InterruptedException {
/* 263 */     return (List<String>)this.service.call("getAvailableModes", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void toggleSearch(Boolean pSearch) throws CallError, InterruptedException {
/* 272 */     if (this.isAsynchronous) {
/* 273 */       this.service.call("toggleSearch", new Object[] { pSearch });
/*     */     } else {
/* 275 */       this.service.call("toggleSearch", new Object[] { pSearch }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSearchFractionMaxSpeed(Float pFractionMaxSpeed) throws CallError, InterruptedException {
/* 284 */     if (this.isAsynchronous) {
/* 285 */       this.service.call("setSearchFractionMaxSpeed", new Object[] { pFractionMaxSpeed });
/*     */     } else {
/* 287 */       this.service.call("setSearchFractionMaxSpeed", new Object[] { pFractionMaxSpeed }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getSearchFractionMaxSpeed() throws CallError, InterruptedException {
/* 296 */     return (Float)this.service.call("getSearchFractionMaxSpeed", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isSearchEnabled() throws CallError, InterruptedException {
/* 305 */     return (Boolean)this.service.call("isSearchEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopTracker() throws CallError, InterruptedException {
/* 313 */     if (this.isAsynchronous) {
/* 314 */       this.service.call("stopTracker", new Object[0]);
/*     */     } else {
/* 316 */       this.service.call("stopTracker", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTargetLost() throws CallError, InterruptedException {
/* 325 */     return (Boolean)this.service.call("isTargetLost", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void track(String pTarget) throws CallError, InterruptedException {
/* 334 */     if (this.isAsynchronous) {
/* 335 */       this.service.call("track", new Object[] { pTarget });
/*     */     } else {
/* 337 */       this.service.call("track", new Object[] { pTarget }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void trackEvent(String pEventName) throws CallError, InterruptedException {
/* 346 */     if (this.isAsynchronous) {
/* 347 */       this.service.call("trackEvent", new Object[] { pEventName });
/*     */     } else {
/* 349 */       this.service.call("trackEvent", new Object[] { pEventName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerTarget(String pTarget, Object pParams) throws CallError, InterruptedException {
/* 359 */     if (this.isAsynchronous) {
/* 360 */       this.service.call("registerTarget", new Object[] { pTarget, pParams });
/*     */     } else {
/* 362 */       this.service.call("registerTarget", new Object[] { pTarget, pParams }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setExtractorPeriod(String pTarget, Integer pPeriod) throws CallError, InterruptedException {
/* 372 */     if (this.isAsynchronous) {
/* 373 */       this.service.call("setExtractorPeriod", new Object[] { pTarget, pPeriod });
/*     */     } else {
/* 375 */       this.service.call("setExtractorPeriod", new Object[] { pTarget, pPeriod }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getExtractorPeriod(String pTarget) throws CallError, InterruptedException {
/* 385 */     return (Integer)this.service.call("getExtractorPeriod", new Object[] { pTarget }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterTarget(String pTarget) throws CallError, InterruptedException {
/* 394 */     if (this.isAsynchronous) {
/* 395 */       this.service.call("unregisterTarget", new Object[] { pTarget });
/*     */     } else {
/* 397 */       this.service.call("unregisterTarget", new Object[] { pTarget }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterTargets(List<String> pTarget) throws CallError, InterruptedException {
/* 406 */     if (this.isAsynchronous) {
/* 407 */       this.service.call("unregisterTargets", new Object[] { pTarget });
/*     */     } else {
/* 409 */       this.service.call("unregisterTargets", new Object[] { pTarget }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterAllTargets() throws CallError, InterruptedException {
/* 417 */     if (this.isAsynchronous) {
/* 418 */       this.service.call("unregisterAllTargets", new Object[0]);
/*     */     } else {
/* 420 */       this.service.call("unregisterAllTargets", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getActiveTarget() throws CallError, InterruptedException {
/* 429 */     return (String)this.service.call("getActiveTarget", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getSupportedTargets() throws CallError, InterruptedException {
/* 438 */     return (List<String>)this.service.call("getSupportedTargets", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getRegisteredTargets() throws CallError, InterruptedException {
/* 447 */     return (List<String>)this.service.call("getRegisteredTargets", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void lookAt(List<Float> pPosition, Integer pFrame, Float pFractionMaxSpeed, Boolean pUseWholeBody) throws CallError, InterruptedException {
/* 460 */     if (this.isAsynchronous) {
/* 461 */       this.service.call("lookAt", new Object[] { pPosition, pFrame, pFractionMaxSpeed, pUseWholeBody });
/*     */     } else {
/* 463 */       this.service.call("lookAt", new Object[] { pPosition, pFrame, pFractionMaxSpeed, pUseWholeBody }).get();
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
/*     */   
/*     */   public void pointAt(String pEffector, List<Float> pPosition, Integer pFrame, Float pFractionMaxSpeed) throws CallError, InterruptedException {
/* 476 */     if (this.isAsynchronous) {
/* 477 */       this.service.call("pointAt", new Object[] { pEffector, pPosition, pFrame, pFractionMaxSpeed });
/*     */     } else {
/* 479 */       this.service.call("pointAt", new Object[] { pEffector, pPosition, pFrame, pFractionMaxSpeed }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMoveConfig() throws CallError, InterruptedException {
/* 488 */     return this.service.call("getMoveConfig", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMoveConfig(Object config) throws CallError, InterruptedException {
/* 497 */     if (this.isAsynchronous) {
/* 498 */       this.service.call("setMoveConfig", new Object[] { config });
/*     */     } else {
/* 500 */       this.service.call("setMoveConfig", new Object[] { config }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getTimeOut() throws CallError, InterruptedException {
/* 509 */     return (Integer)this.service.call("getTimeOut", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimeOut(Integer pTimeMs) throws CallError, InterruptedException {
/* 518 */     if (this.isAsynchronous) {
/* 519 */       this.service.call("setTimeOut", new Object[] { pTimeMs });
/*     */     } else {
/* 521 */       this.service.call("setTimeOut", new Object[] { pTimeMs }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMaximumDistanceDetection() throws CallError, InterruptedException {
/* 530 */     return (Float)this.service.call("getMaximumDistanceDetection", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaximumDistanceDetection(Float pMaxDistance) throws CallError, InterruptedException {
/* 539 */     if (this.isAsynchronous) {
/* 540 */       this.service.call("setMaximumDistanceDetection", new Object[] { pMaxDistance });
/*     */     } else {
/* 542 */       this.service.call("setMaximumDistanceDetection", new Object[] { pMaxDistance }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEffector() throws CallError, InterruptedException {
/* 551 */     return (String)this.service.call("getEffector", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEffector(String pEffector) throws CallError, InterruptedException {
/* 560 */     if (this.isAsynchronous) {
/* 561 */       this.service.call("setEffector", new Object[] { pEffector });
/*     */     } else {
/* 563 */       this.service.call("setEffector", new Object[] { pEffector }).get();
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
/*     */   public void lookAt(List<Float> pPosition, Float pFractionMaxSpeed, Boolean pUseWholeBody) throws CallError, InterruptedException {
/* 575 */     if (this.isAsynchronous) {
/* 576 */       this.service.call("lookAt", new Object[] { pPosition, pFractionMaxSpeed, pUseWholeBody });
/*     */     } else {
/* 578 */       this.service.call("lookAt", new Object[] { pPosition, pFractionMaxSpeed, pUseWholeBody }).get();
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
/*     */   public void pointAt(String pEffector, List<Float> pPosition, Float pFractionMaxSpeed) throws CallError, InterruptedException {
/* 590 */     if (this.isAsynchronous) {
/* 591 */       this.service.call("pointAt", new Object[] { pEffector, pPosition, pFractionMaxSpeed });
/*     */     } else {
/* 593 */       this.service.call("pointAt", new Object[] { pEffector, pPosition, pFractionMaxSpeed }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> getTargetPosition() throws CallError, InterruptedException {
/* 602 */     return (List<Float>)this.service.call("getTargetPosition", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getTargetNames() throws CallError, InterruptedException {
/* 611 */     return (List<String>)this.service.call("getTargetNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getManagedTargets() throws CallError, InterruptedException {
/* 620 */     return (List<String>)this.service.call("getManagedTargets", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTarget(String pTarget, Object pParams) throws CallError, InterruptedException {
/* 630 */     if (this.isAsynchronous) {
/* 631 */       this.service.call("addTarget", new Object[] { pTarget, pParams });
/*     */     } else {
/* 633 */       this.service.call("addTarget", new Object[] { pTarget, pParams }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeTarget(String pTarget) throws CallError, InterruptedException {
/* 642 */     if (this.isAsynchronous) {
/* 643 */       this.service.call("removeTarget", new Object[] { pTarget });
/*     */     } else {
/* 645 */       this.service.call("removeTarget", new Object[] { pTarget }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeTargets(List<String> pTarget) throws CallError, InterruptedException {
/* 654 */     if (this.isAsynchronous) {
/* 655 */       this.service.call("removeTargets", new Object[] { pTarget });
/*     */     } else {
/* 657 */       this.service.call("removeTargets", new Object[] { pTarget }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAllTargets() throws CallError, InterruptedException {
/* 665 */     if (this.isAsynchronous) {
/* 666 */       this.service.call("removeAllTargets", new Object[0]);
/*     */     } else {
/* 668 */       this.service.call("removeAllTargets", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addEffector(String pEffector) throws CallError, InterruptedException {
/* 677 */     if (this.isAsynchronous) {
/* 678 */       this.service.call("addEffector", new Object[] { pEffector });
/*     */     } else {
/* 680 */       this.service.call("addEffector", new Object[] { pEffector }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeEffector(String pEffector) throws CallError, InterruptedException {
/* 689 */     if (this.isAsynchronous) {
/* 690 */       this.service.call("removeEffector", new Object[] { pEffector });
/*     */     } else {
/* 692 */       this.service.call("removeEffector", new Object[] { pEffector }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _pause() throws CallError, InterruptedException {
/* 700 */     if (this.isAsynchronous) {
/* 701 */       this.service.call("_pause", new Object[0]);
/*     */     } else {
/* 703 */       this.service.call("_pause", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _restart() throws CallError, InterruptedException {
/* 711 */     if (this.isAsynchronous) {
/* 712 */       this.service.call("_restart", new Object[0]);
/*     */     } else {
/* 714 */       this.service.call("_restart", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setTrackerConfig(Object config) throws CallError, InterruptedException {
/* 723 */     if (this.isAsynchronous) {
/* 724 */       this.service.call("_setTrackerConfig", new Object[] { config });
/*     */     } else {
/* 726 */       this.service.call("_setTrackerConfig", new Object[] { config }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, Float> _getTrackerConfig() throws CallError, InterruptedException {
/* 735 */     return (Map<String, Float>)this.service.call("_getTrackerConfig", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getTrackerConfigStr() throws CallError, InterruptedException {
/* 744 */     return (String)this.service.call("_getTrackerConfigStr", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _lostEvent() throws CallError, InterruptedException {
/* 752 */     if (this.isAsynchronous) {
/* 753 */       this.service.call("_lostEvent", new Object[0]);
/*     */     } else {
/* 755 */       this.service.call("_lostEvent", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _detectedEvent(String param1, Object param2) throws CallError, InterruptedException {
/* 763 */     if (this.isAsynchronous) {
/* 764 */       this.service.call("_detectedEvent", new Object[] { param1, param2 });
/*     */     } else {
/* 766 */       this.service.call("_detectedEvent", new Object[] { param1, param2 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setDebugInView3D(Boolean param1) throws CallError, InterruptedException {
/* 774 */     if (this.isAsynchronous) {
/* 775 */       this.service.call("_setDebugInView3D", new Object[] { param1 });
/*     */     } else {
/* 777 */       this.service.call("_setDebugInView3D", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _debugCallbackEvent(String param1, Object param2) throws CallError, InterruptedException {
/* 785 */     if (this.isAsynchronous) {
/* 786 */       this.service.call("_debugCallbackEvent", new Object[] { param1, param2 });
/*     */     } else {
/* 788 */       this.service.call("_debugCallbackEvent", new Object[] { param1, param2 }).get();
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
/*     */   
/*     */   public void _lookAtWithMove(List<Float> pPosition, Float pFractionMaxSpeed, Boolean pUseWholeBody, Boolean pUseMove) throws CallError, InterruptedException {
/* 801 */     if (this.isAsynchronous) {
/* 802 */       this.service.call("_lookAtWithMove", new Object[] { pPosition, pFractionMaxSpeed, pUseWholeBody, pUseMove });
/*     */     } else {
/* 804 */       this.service.call("_lookAtWithMove", new Object[] { pPosition, pFractionMaxSpeed, pUseWholeBody, pUseMove }).get();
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
/*     */ 
/*     */   
/*     */   public void _lookAtWithEffector(List<Float> pPosition, Integer pFrame, Integer pEffectorId, Float pFractionMaxSpeed, Boolean pUseWholeBody) throws CallError, InterruptedException {
/* 818 */     if (this.isAsynchronous) {
/* 819 */       this.service.call("_lookAtWithEffector", new Object[] { pPosition, pFrame, pEffectorId, pFractionMaxSpeed, pUseWholeBody });
/*     */     } else {
/* 821 */       this.service.call("_lookAtWithEffector", new Object[] { pPosition, pFrame, pEffectorId, pFractionMaxSpeed, pUseWholeBody }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopLookAt() throws CallError, InterruptedException {
/* 830 */     if (this.isAsynchronous) {
/* 831 */       this.service.call("_stopLookAt", new Object[0]);
/*     */     } else {
/* 833 */       this.service.call("_stopLookAt", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopPointAt() throws CallError, InterruptedException {
/* 842 */     if (this.isAsynchronous) {
/* 843 */       this.service.call("_stopPointAt", new Object[0]);
/*     */     } else {
/* 845 */       this.service.call("_stopPointAt", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _searcherSetUseWholeBodyLookAt(Boolean param1) throws CallError, InterruptedException {
/* 854 */     if (this.isAsynchronous) {
/* 855 */       this.service.call("_searcherSetUseWholeBodyLookAt", new Object[] { param1 });
/*     */     } else {
/* 857 */       this.service.call("_searcherSetUseWholeBodyLookAt", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setMoveEvent(String param1) throws CallError, InterruptedException {
/* 865 */     if (this.isAsynchronous) {
/* 866 */       this.service.call("_setMoveEvent", new Object[] { param1 });
/*     */     } else {
/* 868 */       this.service.call("_setMoveEvent", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALTracker.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */