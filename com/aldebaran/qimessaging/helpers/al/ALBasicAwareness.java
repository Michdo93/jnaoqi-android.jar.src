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
/*     */ public class ALBasicAwareness
/*     */   extends ALModule
/*     */ {
/*     */   public ALBasicAwareness(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEngagementMode() throws CallError, InterruptedException {
/*  27 */     return (String)this.service.call("getEngagementMode", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setContextualMoveType(String contextualMove) throws CallError, InterruptedException {
/*  36 */     if (this.isAsynchronous) {
/*  37 */       this.service.call("_setContextualMoveType", new Object[] { contextualMove });
/*     */     } else {
/*  39 */       this.service.call("_setContextualMoveType", new Object[] { contextualMove }).get();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String paramName, Object newVal) throws CallError, InterruptedException {
/* 119 */     if (this.isAsynchronous) {
/* 120 */       this.service.call("setParameter", new Object[] { paramName, newVal });
/*     */     } else {
/* 122 */       this.service.call("setParameter", new Object[] { paramName, newVal }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _pauseAwareness() throws CallError, InterruptedException {
/* 130 */     return (Boolean)this.service.call("_pauseAwareness", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _resumeAwareness() throws CallError, InterruptedException {
/* 138 */     return (Boolean)this.service.call("_resumeAwareness", new Object[0]).get();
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
/*     */ 
/*     */   
/*     */   public Object getParameter(String paramName) throws CallError, InterruptedException {
/* 183 */     return this.service.call("getParameter", new Object[] { paramName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _useLedDebug(Boolean useLeds) throws CallError, InterruptedException {
/* 192 */     if (this.isAsynchronous) {
/* 193 */       this.service.call("_useLedDebug", new Object[] { useLeds });
/*     */     } else {
/* 195 */       this.service.call("_useLedDebug", new Object[] { useLeds }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setLedGroup(String ledGroupName) throws CallError, InterruptedException {
/* 204 */     if (this.isAsynchronous) {
/* 205 */       this.service.call("_setLedGroup", new Object[] { ledGroupName });
/*     */     } else {
/* 207 */       this.service.call("_setLedGroup", new Object[] { ledGroupName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _displayRobotViewDebug(Boolean useDisplay) throws CallError, InterruptedException {
/* 216 */     if (this.isAsynchronous) {
/* 217 */       this.service.call("_displayRobotViewDebug", new Object[] { useDisplay });
/*     */     } else {
/* 219 */       this.service.call("_displayRobotViewDebug", new Object[] { useDisplay }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getParametersInfo() throws CallError, InterruptedException {
/* 228 */     return (String)this.service.call("_getParametersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setEnableStimuliFromBehind(Boolean enable) throws CallError, InterruptedException {
/* 237 */     if (this.isAsynchronous) {
/* 238 */       this.service.call("_setEnableStimuliFromBehind", new Object[] { enable });
/*     */     } else {
/* 240 */       this.service.call("_setEnableStimuliFromBehind", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEngagementMode(String modeName) throws CallError, InterruptedException {
/* 249 */     if (this.isAsynchronous) {
/* 250 */       this.service.call("setEngagementMode", new Object[] { modeName });
/*     */     } else {
/* 252 */       this.service.call("setEngagementMode", new Object[] { modeName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setEnableCheckLowStimuli(Boolean enable) throws CallError, InterruptedException {
/* 261 */     if (this.isAsynchronous) {
/* 262 */       this.service.call("_setEnableCheckLowStimuli", new Object[] { enable });
/*     */     } else {
/* 264 */       this.service.call("_setEnableCheckLowStimuli", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _getEnableCheckLowStimuli() throws CallError, InterruptedException {
/* 273 */     return (Boolean)this.service.call("_getEnableCheckLowStimuli", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> _getHomeReferencePosition() throws CallError, InterruptedException {
/* 282 */     return (List<Float>)this.service.call("_getHomeReferencePosition", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPreferenceUpdated(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 293 */     if (this.isAsynchronous) {
/* 294 */       this.service.call("_onPreferenceUpdated", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 296 */       this.service.call("_onPreferenceUpdated", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPreferenceSynchronized(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 307 */     if (this.isAsynchronous) {
/* 308 */       this.service.call("_onPreferenceSynchronized", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 310 */       this.service.call("_onPreferenceSynchronized", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setCustomEngagementMode(Boolean checkStimWhenFocused, List<String> stimuliWhenNotTracking, List<String> stimuliWhenTracking) throws CallError, InterruptedException {
/* 321 */     if (this.isAsynchronous) {
/* 322 */       this.service.call("_setCustomEngagementMode", new Object[] { checkStimWhenFocused, stimuliWhenNotTracking, stimuliWhenTracking });
/*     */     } else {
/* 324 */       this.service.call("_setCustomEngagementMode", new Object[] { checkStimWhenFocused, stimuliWhenNotTracking, stimuliWhenTracking }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTrackingMode(String modeName) throws CallError, InterruptedException {
/* 333 */     if (this.isAsynchronous) {
/* 334 */       this.service.call("setTrackingMode", new Object[] { modeName });
/*     */     } else {
/* 336 */       this.service.call("setTrackingMode", new Object[] { modeName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetAllParameters() throws CallError, InterruptedException {
/* 344 */     if (this.isAsynchronous) {
/* 345 */       this.service.call("resetAllParameters", new Object[0]);
/*     */     } else {
/* 347 */       this.service.call("resetAllParameters", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTrackingMode() throws CallError, InterruptedException {
/* 356 */     return (String)this.service.call("getTrackingMode", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean engagePerson(Integer engagePerson) throws CallError, InterruptedException {
/* 366 */     return (Boolean)this.service.call("engagePerson", new Object[] { engagePerson }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer triggerStimulus(List<Float> stimulusPosition) throws CallError, InterruptedException {
/* 376 */     return (Integer)this.service.call("triggerStimulus", new Object[] { stimulusPosition }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _getEnableStimuliFromBehind() throws CallError, InterruptedException {
/* 385 */     return (Boolean)this.service.call("_getEnableStimuliFromBehind", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isAwarenessPaused() throws CallError, InterruptedException {
/* 393 */     return (Boolean)this.service.call("_isAwarenessPaused", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 401 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 409 */     if (this.isAsynchronous) {
/* 410 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 412 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 420 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 428 */     if (this.isAsynchronous) {
/* 429 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 431 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 440 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 449 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 458 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 468 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 477 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 488 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 498 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 507 */     if (this.isAsynchronous) {
/* 508 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 510 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 519 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 529 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPeopleDetected(String name, Object populationUpdated, String message) throws CallError, InterruptedException {
/* 540 */     if (this.isAsynchronous) {
/* 541 */       this.service.call("_onPeopleDetected", new Object[] { name, populationUpdated, message });
/*     */     } else {
/* 543 */       this.service.call("_onPeopleDetected", new Object[] { name, populationUpdated, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onMovementDetected(String name, Object movementDetected, String message) throws CallError, InterruptedException {
/* 554 */     if (this.isAsynchronous) {
/* 555 */       this.service.call("_onMovementDetected", new Object[] { name, movementDetected, message });
/*     */     } else {
/* 557 */       this.service.call("_onMovementDetected", new Object[] { name, movementDetected, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onSoundDetected(String name, Object SoundLocated, String message) throws CallError, InterruptedException {
/* 568 */     if (this.isAsynchronous) {
/* 569 */       this.service.call("_onSoundDetected", new Object[] { name, SoundLocated, message });
/*     */     } else {
/* 571 */       this.service.call("_onSoundDetected", new Object[] { name, SoundLocated, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onTouchDetected(String name, Object touchDetected, String message) throws CallError, InterruptedException {
/* 582 */     if (this.isAsynchronous) {
/* 583 */       this.service.call("_onTouchDetected", new Object[] { name, touchDetected, message });
/*     */     } else {
/* 585 */       this.service.call("_onTouchDetected", new Object[] { name, touchDetected, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onFastPersonTracking(String name, Object tackerValue, String message) throws CallError, InterruptedException {
/* 596 */     if (this.isAsynchronous) {
/* 597 */       this.service.call("_onFastPersonTracking", new Object[] { name, tackerValue, message });
/*     */     } else {
/* 599 */       this.service.call("_onFastPersonTracking", new Object[] { name, tackerValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onNoFastPersonFound(String name, Object val, String message) throws CallError, InterruptedException {
/* 610 */     if (this.isAsynchronous) {
/* 611 */       this.service.call("_onNoFastPersonFound", new Object[] { name, val, message });
/*     */     } else {
/* 613 */       this.service.call("_onNoFastPersonFound", new Object[] { name, val, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onHeadTracking(String name, Object tackerValue, String message) throws CallError, InterruptedException {
/* 624 */     if (this.isAsynchronous) {
/* 625 */       this.service.call("_onHeadTracking", new Object[] { name, tackerValue, message });
/*     */     } else {
/* 627 */       this.service.call("_onHeadTracking", new Object[] { name, tackerValue, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onHeadNotFound(String name, Object val, String message) throws CallError, InterruptedException {
/* 638 */     if (this.isAsynchronous) {
/* 639 */       this.service.call("_onHeadNotFound", new Object[] { name, val, message });
/*     */     } else {
/* 641 */       this.service.call("_onHeadNotFound", new Object[] { name, val, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onHeadReached(String name, Object val, String message) throws CallError, InterruptedException {
/* 652 */     if (this.isAsynchronous) {
/* 653 */       this.service.call("_onHeadReached", new Object[] { name, val, message });
/*     */     } else {
/* 655 */       this.service.call("_onHeadReached", new Object[] { name, val, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onHeadTrackingStopped(String name, Object val, String message) throws CallError, InterruptedException {
/* 666 */     if (this.isAsynchronous) {
/* 667 */       this.service.call("_onHeadTrackingStopped", new Object[] { name, val, message });
/*     */     } else {
/* 669 */       this.service.call("_onHeadTrackingStopped", new Object[] { name, val, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startAwareness() throws CallError, InterruptedException {
/* 677 */     if (this.isAsynchronous) {
/* 678 */       this.service.call("startAwareness", new Object[0]);
/*     */     } else {
/* 680 */       this.service.call("startAwareness", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAwareness() throws CallError, InterruptedException {
/* 688 */     if (this.isAsynchronous) {
/* 689 */       this.service.call("stopAwareness", new Object[0]);
/*     */     } else {
/* 691 */       this.service.call("stopAwareness", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isAwarenessRunning() throws CallError, InterruptedException {
/* 700 */     return (Boolean)this.service.call("isAwarenessRunning", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStimulusDetectionEnabled(String stimulusName, Boolean isStimulusDetectionEnabled) throws CallError, InterruptedException {
/* 710 */     if (this.isAsynchronous) {
/* 711 */       this.service.call("setStimulusDetectionEnabled", new Object[] { stimulusName, isStimulusDetectionEnabled });
/*     */     } else {
/* 713 */       this.service.call("setStimulusDetectionEnabled", new Object[] { stimulusName, isStimulusDetectionEnabled }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStimulusDetectionEnabled(String stimulusName) throws CallError, InterruptedException {
/* 723 */     return (Boolean)this.service.call("isStimulusDetectionEnabled", new Object[] { stimulusName }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALBasicAwareness.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */