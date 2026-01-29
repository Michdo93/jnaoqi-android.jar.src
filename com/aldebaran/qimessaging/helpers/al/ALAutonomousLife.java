/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.Tuple2;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALAutonomousLife
/*     */   extends ALModule
/*     */ {
/*     */   public ALAutonomousLife(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAll() throws CallError, InterruptedException {
/*  26 */     if (this.isAsynchronous) {
/*  27 */       this.service.call("stopAll", new Object[0]);
/*     */     } else {
/*  29 */       this.service.call("stopAll", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple2<String, Integer>> getStateHistory() throws CallError, InterruptedException {
/*  38 */     return (List<Tuple2<String, Integer>>)this.service.call("getStateHistory", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String focusedActivity() throws CallError, InterruptedException {
/*  47 */     return (String)this.service.call("focusedActivity", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple2<String, Integer>> getStateHistory(Integer depth) throws CallError, InterruptedException {
/*  57 */     return (List<Tuple2<String, Integer>>)this.service.call("getStateHistory", new Object[] { depth }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getLifeTime() throws CallError, InterruptedException {
/*  66 */     return (Integer)this.service.call("getLifeTime", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void switchFocus(String activity_name, Integer flags) throws CallError, InterruptedException {
/*  76 */     if (this.isAsynchronous) {
/*  77 */       this.service.call("switchFocus", new Object[] { activity_name, flags });
/*     */     } else {
/*  79 */       this.service.call("switchFocus", new Object[] { activity_name, flags }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopMonitoringLaunchpadConditions() throws CallError, InterruptedException {
/*  87 */     if (this.isAsynchronous) {
/*  88 */       this.service.call("stopMonitoringLaunchpadConditions", new Object[0]);
/*     */     } else {
/*  90 */       this.service.call("stopMonitoringLaunchpadConditions", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isMonitoringLaunchpadConditions() throws CallError, InterruptedException {
/*  99 */     return (Boolean)this.service.call("isMonitoringLaunchpadConditions", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLaunchpadPluginEnabled(String plugin_name, Boolean enabled) throws CallError, InterruptedException {
/* 109 */     if (this.isAsynchronous) {
/* 110 */       this.service.call("setLaunchpadPluginEnabled", new Object[] { plugin_name, enabled });
/*     */     } else {
/* 112 */       this.service.call("setLaunchpadPluginEnabled", new Object[] { plugin_name, enabled }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEnabledLaunchpadPlugins() throws CallError, InterruptedException {
/* 121 */     return (List<String>)this.service.call("getEnabledLaunchpadPlugins", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setMovedSafeguardInstantaneous(Boolean instantaneous) throws CallError, InterruptedException {
/* 130 */     if (this.isAsynchronous) {
/* 131 */       this.service.call("_setMovedSafeguardInstantaneous", new Object[] { instantaneous });
/*     */     } else {
/* 133 */       this.service.call("_setMovedSafeguardInstantaneous", new Object[] { instantaneous }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopFocus() throws CallError, InterruptedException {
/* 141 */     if (this.isAsynchronous) {
/* 142 */       this.service.call("stopFocus", new Object[0]);
/*     */     } else {
/* 144 */       this.service.call("stopFocus", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getLaunchpadPluginsForGroup(String group) throws CallError, InterruptedException {
/* 154 */     return (List<String>)this.service.call("getLaunchpadPluginsForGroup", new Object[] { group }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRobotOffsetFromFloor(Float offset) throws CallError, InterruptedException {
/* 163 */     if (this.isAsynchronous) {
/* 164 */       this.service.call("setRobotOffsetFromFloor", new Object[] { offset });
/*     */     } else {
/* 166 */       this.service.call("setRobotOffsetFromFloor", new Object[] { offset }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getRobotOffsetFromFloor() throws CallError, InterruptedException {
/* 175 */     return (Float)this.service.call("getRobotOffsetFromFloor", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _forbidAutonomousInteractiveStateChange(Boolean is_forbidden) throws CallError, InterruptedException {
/* 184 */     if (this.isAsynchronous) {
/* 185 */       this.service.call("_forbidAutonomousInteractiveStateChange", new Object[] { is_forbidden });
/*     */     } else {
/* 187 */       this.service.call("_forbidAutonomousInteractiveStateChange", new Object[] { is_forbidden }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _forbidAutonomousActivityFocusSwitch(Boolean is_forbidden) throws CallError, InterruptedException {
/* 196 */     if (this.isAsynchronous) {
/* 197 */       this.service.call("_forbidAutonomousActivityFocusSwitch", new Object[] { is_forbidden });
/*     */     } else {
/* 199 */       this.service.call("_forbidAutonomousActivityFocusSwitch", new Object[] { is_forbidden }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setPushRecoverySafeguardDuration(Integer duration_ms) throws CallError, InterruptedException {
/* 208 */     if (this.isAsynchronous) {
/* 209 */       this.service.call("_setPushRecoverySafeguardDuration", new Object[] { duration_ms });
/*     */     } else {
/* 211 */       this.service.call("_setPushRecoverySafeguardDuration", new Object[] { duration_ms }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getPushRecoverySafeguardDuration() throws CallError, InterruptedException {
/* 220 */     return (Integer)this.service.call("_getPushRecoverySafeguardDuration", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSafeguardEnabled(String name, Boolean enabled) throws CallError, InterruptedException {
/* 230 */     if (this.isAsynchronous) {
/* 231 */       this.service.call("setSafeguardEnabled", new Object[] { name, enabled });
/*     */     } else {
/* 233 */       this.service.call("setSafeguardEnabled", new Object[] { name, enabled }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isSafeguardEnabled(String name) throws CallError, InterruptedException {
/* 243 */     return (Boolean)this.service.call("isSafeguardEnabled", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setChestButtonDoubleClickEnabled(Boolean enable) throws CallError, InterruptedException {
/* 252 */     if (this.isAsynchronous) {
/* 253 */       this.service.call("_setChestButtonDoubleClickEnabled", new Object[] { enable });
/*     */     } else {
/* 255 */       this.service.call("_setChestButtonDoubleClickEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isChestButtonDoubleClickEnabled() throws CallError, InterruptedException {
/* 264 */     return (Boolean)this.service.call("_isChestButtonDoubleClickEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getActivityNature(String activity_name) throws CallError, InterruptedException {
/* 274 */     return (String)this.service.call("getActivityNature", new Object[] { activity_name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, Map<String, Integer>> getActivityStatistics() throws CallError, InterruptedException {
/* 283 */     return (Map<String, Map<String, Integer>>)this.service.call("getActivityStatistics", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void switchFocus(String activity_name) throws CallError, InterruptedException {
/* 292 */     if (this.isAsynchronous) {
/* 293 */       this.service.call("switchFocus", new Object[] { activity_name });
/*     */     } else {
/* 295 */       this.service.call("switchFocus", new Object[] { activity_name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, Map<String, Integer>> getAutonomousActivityStatistics() throws CallError, InterruptedException {
/* 304 */     return (Map<String, Map<String, Integer>>)this.service.call("getAutonomousActivityStatistics", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple2<String, Integer>> getFocusHistory() throws CallError, InterruptedException {
/* 313 */     return (List<Tuple2<String, Integer>>)this.service.call("getFocusHistory", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getFocusContext(String name) throws CallError, InterruptedException {
/* 323 */     return this.service.call("getFocusContext", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Tuple2<String, Integer>> getFocusHistory(Integer depth) throws CallError, InterruptedException {
/* 333 */     return (List<Tuple2<String, Integer>>)this.service.call("getFocusHistory", new Object[] { depth }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isMovedSafeguardInstantaneous() throws CallError, InterruptedException {
/* 342 */     return (Boolean)this.service.call("_isMovedSafeguardInstantaneous", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startMonitoringLaunchpadConditions() throws CallError, InterruptedException {
/* 350 */     if (this.isAsynchronous) {
/* 351 */       this.service.call("startMonitoringLaunchpadConditions", new Object[0]);
/*     */     } else {
/* 353 */       this.service.call("startMonitoringLaunchpadConditions", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 361 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 369 */     if (this.isAsynchronous) {
/* 370 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 372 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 380 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 388 */     if (this.isAsynchronous) {
/* 389 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 391 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 400 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 409 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 418 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 428 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 437 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 448 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 458 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 467 */     if (this.isAsynchronous) {
/* 468 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 470 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 479 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 489 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onLaunchSuggestions(List<String> param1) throws CallError, InterruptedException {
/* 498 */     if (this.isAsynchronous) {
/* 499 */       this.service.call("_onLaunchSuggestions", new Object[] { param1 });
/*     */     } else {
/* 501 */       this.service.call("_onLaunchSuggestions", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onHeadTapEvents(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 512 */     if (this.isAsynchronous) {
/* 513 */       this.service.call("_onHeadTapEvents", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 515 */       this.service.call("_onHeadTapEvents", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onChestButtonClicked(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 526 */     if (this.isAsynchronous) {
/* 527 */       this.service.call("_onChestButtonClicked", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 529 */       this.service.call("_onChestButtonClicked", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPackagesChanged(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 540 */     if (this.isAsynchronous) {
/* 541 */       this.service.call("_onPackagesChanged", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 543 */       this.service.call("_onPackagesChanged", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onFocusedActivityChanged(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 554 */     if (this.isAsynchronous) {
/* 555 */       this.service.call("_onFocusedActivityChanged", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 557 */       this.service.call("_onFocusedActivityChanged", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onCompletedActivity(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 568 */     if (this.isAsynchronous) {
/* 569 */       this.service.call("_onCompletedActivity", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 571 */       this.service.call("_onCompletedActivity", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onNextActivity(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 582 */     if (this.isAsynchronous) {
/* 583 */       this.service.call("_onNextActivity", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 585 */       this.service.call("_onNextActivity", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onRobotHealthChanged(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 596 */     if (this.isAsynchronous) {
/* 597 */       this.service.call("_onRobotHealthChanged", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 599 */       this.service.call("_onRobotHealthChanged", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPushRecovery(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 610 */     if (this.isAsynchronous) {
/* 611 */       this.service.call("_onPushRecovery", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 613 */       this.service.call("_onPushRecovery", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onFallRecovery(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 624 */     if (this.isAsynchronous) {
/* 625 */       this.service.call("_onFallRecovery", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 627 */       this.service.call("_onFallRecovery", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onRobotMoved(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 638 */     if (this.isAsynchronous) {
/* 639 */       this.service.call("_onRobotMoved", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 641 */       this.service.call("_onRobotMoved", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onPreferenceUpdated(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 652 */     if (this.isAsynchronous) {
/* 653 */       this.service.call("_onPreferenceUpdated", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 655 */       this.service.call("_onPreferenceUpdated", new Object[] { param1, param2, param3 }).get();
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
/* 666 */     if (this.isAsynchronous) {
/* 667 */       this.service.call("_onPreferenceSynchronized", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 669 */       this.service.call("_onPreferenceSynchronized", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setState(String state) throws CallError, InterruptedException {
/* 678 */     if (this.isAsynchronous) {
/* 679 */       this.service.call("setState", new Object[] { state });
/*     */     } else {
/* 681 */       this.service.call("setState", new Object[] { state }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getState() throws CallError, InterruptedException {
/* 690 */     return (String)this.service.call("getState", new Object[0]).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALAutonomousLife.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */