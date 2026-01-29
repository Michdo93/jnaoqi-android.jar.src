/*      */ package com.aldebaran.qimessaging.helpers.al;
/*      */ 
/*      */ import com.aldebaran.qimessaging.CallError;
/*      */ import com.aldebaran.qimessaging.Session;
/*      */ import com.aldebaran.qimessaging.helpers.ALModule;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ALNavigation
/*      */   extends ALModule
/*      */ {
/*      */   public ALNavigation(Session session) {
/*   18 */     super(session);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*   26 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearStats() throws CallError, InterruptedException {
/*   34 */     if (this.isAsynchronous) {
/*   35 */       this.service.call("clearStats", new Object[0]);
/*      */     } else {
/*   37 */       this.service.call("clearStats", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*   45 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void exit() throws CallError, InterruptedException {
/*   53 */     if (this.isAsynchronous) {
/*   54 */       this.service.call("exit", new Object[0]);
/*      */     } else {
/*   56 */       this.service.call("exit", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String version() throws CallError, InterruptedException {
/*   65 */     return (String)this.service.call("version", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean ping() throws CallError, InterruptedException {
/*   74 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getMethodList() throws CallError, InterruptedException {
/*   83 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/*   93 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getModuleHelp() throws CallError, InterruptedException {
/*  102 */     return this.service.call("getModuleHelp", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean wait(Integer id, Integer timeoutPeriod) throws CallError, InterruptedException {
/*  113 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/*  123 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stop(Integer id) throws CallError, InterruptedException {
/*  132 */     if (this.isAsynchronous) {
/*  133 */       this.service.call("stop", new Object[] { id });
/*      */     } else {
/*  135 */       this.service.call("stop", new Object[] { id }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBrokerName() throws CallError, InterruptedException {
/*  144 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUsage(String name) throws CallError, InterruptedException {
/*  154 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean navigateTo(Float x, Float y) throws CallError, InterruptedException {
/*  164 */     return (Boolean)this.service.call("navigateTo", new Object[] { x, y }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean navigateTo(Float x, Float y, Object config) throws CallError, InterruptedException {
/*  175 */     return (Boolean)this.service.call("navigateTo", new Object[] { x, y, config }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean navigateTo(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  186 */     return (Boolean)this.service.call("navigateTo", new Object[] { x, y, theta }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean navigateTo(Float x, Float y, Float theta, Object config) throws CallError, InterruptedException {
/*  198 */     return (Boolean)this.service.call("navigateTo", new Object[] { x, y, theta, config }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveTo(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  209 */     if (this.isAsynchronous) {
/*  210 */       this.service.call("moveTo", new Object[] { x, y, theta });
/*      */     } else {
/*  212 */       this.service.call("moveTo", new Object[] { x, y, theta }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveTo(Float x, Float y, Float theta, Object moveConfig) throws CallError, InterruptedException {
/*  224 */     if (this.isAsynchronous) {
/*  225 */       this.service.call("moveTo", new Object[] { x, y, theta, moveConfig });
/*      */     } else {
/*  227 */       this.service.call("moveTo", new Object[] { x, y, theta, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void move(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  238 */     if (this.isAsynchronous) {
/*  239 */       this.service.call("move", new Object[] { x, y, theta });
/*      */     } else {
/*  241 */       this.service.call("move", new Object[] { x, y, theta }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void move(Float x, Float y, Float theta, Object moveConfig) throws CallError, InterruptedException {
/*  253 */     if (this.isAsynchronous) {
/*  254 */       this.service.call("move", new Object[] { x, y, theta, moveConfig });
/*      */     } else {
/*  256 */       this.service.call("move", new Object[] { x, y, theta, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveToward(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  267 */     if (this.isAsynchronous) {
/*  268 */       this.service.call("moveToward", new Object[] { x, y, theta });
/*      */     } else {
/*  270 */       this.service.call("moveToward", new Object[] { x, y, theta }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveToward(Float x, Float y, Float theta, Object moveConfig) throws CallError, InterruptedException {
/*  282 */     if (this.isAsynchronous) {
/*  283 */       this.service.call("moveToward", new Object[] { x, y, theta, moveConfig });
/*      */     } else {
/*  285 */       this.service.call("moveToward", new Object[] { x, y, theta, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setNavigationConfig(Object config) throws CallError, InterruptedException {
/*  294 */     if (this.isAsynchronous) {
/*  295 */       this.service.call("_setNavigationConfig", new Object[] { config });
/*      */     } else {
/*  297 */       this.service.call("_setNavigationConfig", new Object[] { config }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSecurityDistance(Float param1) throws CallError, InterruptedException {
/*  305 */     if (this.isAsynchronous) {
/*  306 */       this.service.call("setSecurityDistance", new Object[] { param1 });
/*      */     } else {
/*  308 */       this.service.call("setSecurityDistance", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getSecurityDistance() throws CallError, InterruptedException {
/*  316 */     return (Float)this.service.call("getSecurityDistance", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stopNavigateTo() throws CallError, InterruptedException {
/*  324 */     if (this.isAsynchronous) {
/*  325 */       this.service.call("stopNavigateTo", new Object[0]);
/*      */     } else {
/*  327 */       this.service.call("stopNavigateTo", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setTangentialSecurityDistance(Float param1) throws CallError, InterruptedException {
/*  335 */     if (this.isAsynchronous) {
/*  336 */       this.service.call("_setTangentialSecurityDistance", new Object[] { param1 });
/*      */     } else {
/*  338 */       this.service.call("_setTangentialSecurityDistance", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getTangentialSecurityDistance() throws CallError, InterruptedException {
/*  346 */     return (Float)this.service.call("_getTangentialSecurityDistance", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getNavigateToStatus() throws CallError, InterruptedException {
/*  354 */     return (Integer)this.service.call("_getNavigateToStatus", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getObstacleData() throws CallError, InterruptedException {
/*  362 */     return this.service.call("_getObstacleData", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getSensorData() throws CallError, InterruptedException {
/*  370 */     return this.service.call("_getSensorData", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getSensorData(String param1) throws CallError, InterruptedException {
/*  378 */     return this.service.call("_getSensorData", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getSensorData(List<String> param1) throws CallError, InterruptedException {
/*  386 */     return this.service.call("_getSensorData", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _subscribeToAll(String param1) throws CallError, InterruptedException {
/*  394 */     return (Boolean)this.service.call("_subscribeToAll", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _subscribe(String clientName, List<String> param1) throws CallError, InterruptedException {
/*  403 */     return (Boolean)this.service.call("_subscribe", new Object[] { clientName, param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _unsubscribeFromAll(String param1) throws CallError, InterruptedException {
/*  411 */     return (Boolean)this.service.call("_unsubscribeFromAll", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _unsubscribe(String clientName, List<String> param1) throws CallError, InterruptedException {
/*  420 */     return (Boolean)this.service.call("_unsubscribe", new Object[] { clientName, param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _addSensor(String sensor) throws CallError, InterruptedException {
/*  429 */     return (Boolean)this.service.call("_addSensor", new Object[] { sensor }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _removeSensor(String sensor) throws CallError, InterruptedException {
/*  438 */     return (Boolean)this.service.call("_removeSensor", new Object[] { sensor }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getTrajectory() throws CallError, InterruptedException {
/*  446 */     return this.service.call("_getTrajectory", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setSpeedFactor(Float param1) throws CallError, InterruptedException {
/*  454 */     if (this.isAsynchronous) {
/*  455 */       this.service.call("_setSpeedFactor", new Object[] { param1 });
/*      */     } else {
/*  457 */       this.service.call("_setSpeedFactor", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getObstacleMap() throws CallError, InterruptedException {
/*  465 */     return this.service.call("_getObstacleMap", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableSensorDebug(Boolean param1) throws CallError, InterruptedException {
/*  473 */     if (this.isAsynchronous) {
/*  474 */       this.service.call("_enableSensorDebug", new Object[] { param1 });
/*      */     } else {
/*  476 */       this.service.call("_enableSensorDebug", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _useHeadChecking(Boolean param1) throws CallError, InterruptedException {
/*  484 */     if (this.isAsynchronous) {
/*  485 */       this.service.call("_useHeadChecking", new Object[] { param1 });
/*      */     } else {
/*  487 */       this.service.call("_useHeadChecking", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _usePathChecking(Boolean param1) throws CallError, InterruptedException {
/*  495 */     if (this.isAsynchronous) {
/*  496 */       this.service.call("_usePathChecking", new Object[] { param1 });
/*      */     } else {
/*  498 */       this.service.call("_usePathChecking", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableClearMap(Boolean param1) throws CallError, InterruptedException {
/*  506 */     if (this.isAsynchronous) {
/*  507 */       this.service.call("_enableClearMap", new Object[] { param1 });
/*      */     } else {
/*  509 */       this.service.call("_enableClearMap", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _clearObstacleMap() throws CallError, InterruptedException {
/*  517 */     if (this.isAsynchronous) {
/*  518 */       this.service.call("_clearObstacleMap", new Object[0]);
/*      */     } else {
/*  520 */       this.service.call("_clearObstacleMap", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getSensorSubscribers() throws CallError, InterruptedException {
/*  528 */     return this.service.call("_getSensorSubscribers", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getSensorList() throws CallError, InterruptedException {
/*  536 */     return this.service.call("_getSensorList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getSensorListBySubscriber(String param1) throws CallError, InterruptedException {
/*  544 */     return this.service.call("_getSensorListBySubscriber", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getActiveSensorList() throws CallError, InterruptedException {
/*  552 */     return this.service.call("_getActiveSensorList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _isSensorEnabled(String param1) throws CallError, InterruptedException {
/*  560 */     return (Boolean)this.service.call("_isSensorEnabled", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getSecureNavSensors() throws CallError, InterruptedException {
/*  568 */     return this.service.call("_getSecureNavSensors", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableLogger(Boolean param1) throws CallError, InterruptedException {
/*  576 */     if (this.isAsynchronous) {
/*  577 */       this.service.call("_enableLogger", new Object[] { param1 });
/*      */     } else {
/*  579 */       this.service.call("_enableLogger", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setController(Integer param1) throws CallError, InterruptedException {
/*  587 */     if (this.isAsynchronous) {
/*  588 */       this.service.call("_setController", new Object[] { param1 });
/*      */     } else {
/*  590 */       this.service.call("_setController", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _writeTree() throws CallError, InterruptedException {
/*  598 */     if (this.isAsynchronous) {
/*  599 */       this.service.call("_writeTree", new Object[0]);
/*      */     } else {
/*  601 */       this.service.call("_writeTree", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean moveAlong(Object trajectory) throws CallError, InterruptedException {
/*  610 */     return (Boolean)this.service.call("moveAlong", new Object[] { trajectory }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _moveAlong(Float moveAlongScale, Boolean allowMove, Object trajectory) throws CallError, InterruptedException {
/*  621 */     return (Boolean)this.service.call("_moveAlong", new Object[] { moveAlongScale, allowMove, trajectory }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableSafety(Boolean param1) throws CallError, InterruptedException {
/*  629 */     if (this.isAsynchronous) {
/*  630 */       this.service.call("_enableSafety", new Object[] { param1 });
/*      */     } else {
/*  632 */       this.service.call("_enableSafety", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _isSafetyEnabled() throws CallError, InterruptedException {
/*  640 */     return (Boolean)this.service.call("_isSafetyEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _isSafetyLoopRunning() throws CallError, InterruptedException {
/*  648 */     return (Boolean)this.service.call("_isSafetyLoopRunning", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wakeUpCallBack() throws CallError, InterruptedException {
/*  656 */     if (this.isAsynchronous) {
/*  657 */       this.service.call("_wakeUpCallBack", new Object[0]);
/*      */     } else {
/*  659 */       this.service.call("_wakeUpCallBack", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _restCallBack(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  667 */     if (this.isAsynchronous) {
/*  668 */       this.service.call("_restCallBack", new Object[] { param1, param2, param3 });
/*      */     } else {
/*  670 */       this.service.call("_restCallBack", new Object[] { param1, param2, param3 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getFreeZoneCenter(Double param1) throws CallError, InterruptedException {
/*  678 */     return this.service.call("_getFreeZoneCenter", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getFreeZoneWithConstraints(Float param1) throws CallError, InterruptedException {
/*  686 */     return this.service.call("_getFreeZoneWithConstraints", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _updateFreeZone() throws CallError, InterruptedException {
/*  694 */     return (Integer)this.service.call("_updateFreeZone", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void startFreeZoneUpdate() throws CallError, InterruptedException {
/*  702 */     if (this.isAsynchronous) {
/*  703 */       this.service.call("startFreeZoneUpdate", new Object[0]);
/*      */     } else {
/*  705 */       this.service.call("startFreeZoneUpdate", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _startFreeZoneUpdateWithTimeout(Integer param1) throws CallError, InterruptedException {
/*  713 */     if (this.isAsynchronous) {
/*  714 */       this.service.call("_startFreeZoneUpdateWithTimeout", new Object[] { param1 });
/*      */     } else {
/*  716 */       this.service.call("_startFreeZoneUpdateWithTimeout", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object stopAndComputeFreeZone(Float desiredRadius, Float maximumDisplacement) throws CallError, InterruptedException {
/*  727 */     return this.service.call("stopAndComputeFreeZone", new Object[] { desiredRadius, maximumDisplacement }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _writeFreeZone() throws CallError, InterruptedException {
/*  735 */     if (this.isAsynchronous) {
/*  736 */       this.service.call("_writeFreeZone", new Object[0]);
/*      */     } else {
/*  738 */       this.service.call("_writeFreeZone", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _clearFreeZone() throws CallError, InterruptedException {
/*  746 */     if (this.isAsynchronous) {
/*  747 */       this.service.call("_clearFreeZone", new Object[0]);
/*      */     } else {
/*  749 */       this.service.call("_clearFreeZone", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getFreeZoneMap() throws CallError, InterruptedException {
/*  757 */     return this.service.call("_getFreeZoneMap", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _computeFreeZone(Float param1, Float param2) throws CallError, InterruptedException {
/*  765 */     return this.service.call("_computeFreeZone", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object findFreeZone(Float desiredRadius, Float maximumDisplacement) throws CallError, InterruptedException {
/*  776 */     return this.service.call("findFreeZone", new Object[] { desiredRadius, maximumDisplacement }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _moveToFreeZoneCenter() throws CallError, InterruptedException {
/*  784 */     if (this.isAsynchronous) {
/*  785 */       this.service.call("_moveToFreeZoneCenter", new Object[0]);
/*      */     } else {
/*  787 */       this.service.call("_moveToFreeZoneCenter", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _stopFreeZoneTasks() throws CallError, InterruptedException {
/*  795 */     if (this.isAsynchronous) {
/*  796 */       this.service.call("_stopFreeZoneTasks", new Object[0]);
/*      */     } else {
/*  798 */       this.service.call("_stopFreeZoneTasks", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _writeDilatedMaps() throws CallError, InterruptedException {
/*  806 */     if (this.isAsynchronous) {
/*  807 */       this.service.call("_writeDilatedMaps", new Object[0]);
/*      */     } else {
/*  809 */       this.service.call("_writeDilatedMaps", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _startDiagnosis(List<String> param1) throws CallError, InterruptedException {
/*  817 */     if (this.isAsynchronous) {
/*  818 */       this.service.call("_startDiagnosis", new Object[] { param1 });
/*      */     } else {
/*  820 */       this.service.call("_startDiagnosis", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _stopDiagnosis() throws CallError, InterruptedException {
/*  828 */     return this.service.call("_stopDiagnosis", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _passiveDiagnosisCallBack(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  836 */     if (this.isAsynchronous) {
/*  837 */       this.service.call("_passiveDiagnosisCallBack", new Object[] { param1, param2, param3 });
/*      */     } else {
/*  839 */       this.service.call("_passiveDiagnosisCallBack", new Object[] { param1, param2, param3 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _activeDiagnosisCallBack(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  847 */     if (this.isAsynchronous) {
/*  848 */       this.service.call("_activeDiagnosisCallBack", new Object[] { param1, param2, param3 });
/*      */     } else {
/*  850 */       this.service.call("_activeDiagnosisCallBack", new Object[] { param1, param2, param3 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setObstacleModeForSafety(Integer param1) throws CallError, InterruptedException {
/*  858 */     if (this.isAsynchronous) {
/*  859 */       this.service.call("_setObstacleModeForSafety", new Object[] { param1 });
/*      */     } else {
/*  861 */       this.service.call("_setObstacleModeForSafety", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setTimeChecking(Boolean param1) throws CallError, InterruptedException {
/*  869 */     if (this.isAsynchronous) {
/*  870 */       this.service.call("_setTimeChecking", new Object[] { param1 });
/*      */     } else {
/*  872 */       this.service.call("_setTimeChecking", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _onTouchChanged(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  880 */     if (this.isAsynchronous) {
/*  881 */       this.service.call("_onTouchChanged", new Object[] { param1, param2, param3 });
/*      */     } else {
/*  883 */       this.service.call("_onTouchChanged", new Object[] { param1, param2, param3 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setSafetyMemoryTime(Integer param1) throws CallError, InterruptedException {
/*  891 */     if (this.isAsynchronous) {
/*  892 */       this.service.call("_setSafetyMemoryTime", new Object[] { param1 });
/*      */     } else {
/*  894 */       this.service.call("_setSafetyMemoryTime", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getSafetyMemoryTime() throws CallError, InterruptedException {
/*  902 */     return (Integer)this.service.call("_getSafetyMemoryTime", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setPublishBlindZones(Boolean param1) throws CallError, InterruptedException {
/*  910 */     if (this.isAsynchronous) {
/*  911 */       this.service.call("_setPublishBlindZones", new Object[] { param1 });
/*      */     } else {
/*  913 */       this.service.call("_setPublishBlindZones", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _getPublishBlindZones() throws CallError, InterruptedException {
/*  921 */     return (Boolean)this.service.call("_getPublishBlindZones", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setPublishCollisionObstacle(Boolean param1) throws CallError, InterruptedException {
/*  929 */     if (this.isAsynchronous) {
/*  930 */       this.service.call("_setPublishCollisionObstacle", new Object[] { param1 });
/*      */     } else {
/*  932 */       this.service.call("_setPublishCollisionObstacle", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _getPublishCollisionObstacle() throws CallError, InterruptedException {
/*  940 */     return (Boolean)this.service.call("_getPublishCollisionObstacle", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getKnownZoneOffset() throws CallError, InterruptedException {
/*  948 */     return (Float)this.service.call("_getKnownZoneOffset", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setKnownZoneOffset(Float param1) throws CallError, InterruptedException {
/*  956 */     if (this.isAsynchronous) {
/*  957 */       this.service.call("_setKnownZoneOffset", new Object[] { param1 });
/*      */     } else {
/*  959 */       this.service.call("_setKnownZoneOffset", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getUnknownZoneOffset() throws CallError, InterruptedException {
/*  967 */     return (Float)this.service.call("_getUnknownZoneOffset", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setUnknownZoneOffset(Float param1) throws CallError, InterruptedException {
/*  975 */     if (this.isAsynchronous) {
/*  976 */       this.service.call("_setUnknownZoneOffset", new Object[] { param1 });
/*      */     } else {
/*  978 */       this.service.call("_setUnknownZoneOffset", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getCollisionObstacleDistance() throws CallError, InterruptedException {
/*  986 */     return (Float)this.service.call("_getCollisionObstacleDistance", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setCollisionObstacleDistance(Float param1) throws CallError, InterruptedException {
/*  994 */     if (this.isAsynchronous) {
/*  995 */       this.service.call("_setCollisionObstacleDistance", new Object[] { param1 });
/*      */     } else {
/*  997 */       this.service.call("_setCollisionObstacleDistance", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getCollisionObstacleRadius() throws CallError, InterruptedException {
/* 1005 */     return (Float)this.service.call("_getCollisionObstacleRadius", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setCollisionObstacleRadius(Float param1) throws CallError, InterruptedException {
/* 1013 */     if (this.isAsynchronous) {
/* 1014 */       this.service.call("_setCollisionObstacleRadius", new Object[] { param1 });
/*      */     } else {
/* 1016 */       this.service.call("_setCollisionObstacleRadius", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setBlindZoneMode(Integer param1) throws CallError, InterruptedException {
/* 1024 */     if (this.isAsynchronous) {
/* 1025 */       this.service.call("_setBlindZoneMode", new Object[] { param1 });
/*      */     } else {
/* 1027 */       this.service.call("_setBlindZoneMode", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getBlindZoneMode() throws CallError, InterruptedException {
/* 1035 */     return (Integer)this.service.call("_getBlindZoneMode", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setUseHardwareBlindZoneSensor(Boolean param1) throws CallError, InterruptedException {
/* 1043 */     if (this.isAsynchronous) {
/* 1044 */       this.service.call("_setUseHardwareBlindZoneSensor", new Object[] { param1 });
/*      */     } else {
/* 1046 */       this.service.call("_setUseHardwareBlindZoneSensor", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _getUseHardwareBlindZoneSensor() throws CallError, InterruptedException {
/* 1054 */     return (Boolean)this.service.call("_getUseHardwareBlindZoneSensor", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setBlindZoneObstacleMaxDist(Float param1) throws CallError, InterruptedException {
/* 1062 */     if (this.isAsynchronous) {
/* 1063 */       this.service.call("_setBlindZoneObstacleMaxDist", new Object[] { param1 });
/*      */     } else {
/* 1065 */       this.service.call("_setBlindZoneObstacleMaxDist", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getBlindZoneObstacleMaxDist() throws CallError, InterruptedException {
/* 1073 */     return (Float)this.service.call("_getBlindZoneObstacleMaxDist", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String _get3DMap() throws CallError, InterruptedException {
/* 1081 */     return (String)this.service.call("_get3DMap", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _eventMoveFailedCallback() throws CallError, InterruptedException {
/* 1089 */     if (this.isAsynchronous) {
/* 1090 */       this.service.call("_eventMoveFailedCallback", new Object[0]);
/*      */     } else {
/* 1092 */       this.service.call("_eventMoveFailedCallback", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setFreeZoneTimeout(Integer param1) throws CallError, InterruptedException {
/* 1100 */     if (this.isAsynchronous) {
/* 1101 */       this.service.call("_setFreeZoneTimeout", new Object[] { param1 });
/*      */     } else {
/* 1103 */       this.service.call("_setFreeZoneTimeout", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setFreeZoneThreshold(Float param1) throws CallError, InterruptedException {
/* 1111 */     if (this.isAsynchronous) {
/* 1112 */       this.service.call("_setFreeZoneThreshold", new Object[] { param1 });
/*      */     } else {
/* 1114 */       this.service.call("_setFreeZoneThreshold", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setObstaclesNumber(Integer param1) throws CallError, InterruptedException {
/* 1122 */     if (this.isAsynchronous) {
/* 1123 */       this.service.call("_setObstaclesNumber", new Object[] { param1 });
/*      */     } else {
/* 1125 */       this.service.call("_setObstaclesNumber", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getObstaclesNumber() throws CallError, InterruptedException {
/* 1133 */     return (Integer)this.service.call("_getObstaclesNumber", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableTouchType(Integer param1) throws CallError, InterruptedException {
/* 1141 */     if (this.isAsynchronous) {
/* 1142 */       this.service.call("_enableTouchType", new Object[] { param1 });
/*      */     } else {
/* 1144 */       this.service.call("_enableTouchType", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _disableTouchType(Integer param1) throws CallError, InterruptedException {
/* 1152 */     if (this.isAsynchronous) {
/* 1153 */       this.service.call("_disableTouchType", new Object[] { param1 });
/*      */     } else {
/* 1155 */       this.service.call("_disableTouchType", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Integer> _getEnabledTouchTypes() throws CallError, InterruptedException {
/* 1163 */     return (List<Integer>)this.service.call("_getEnabledTouchTypes", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setDataTooOldThresholdMs(Integer param1) throws CallError, InterruptedException {
/* 1171 */     if (this.isAsynchronous) {
/* 1172 */       this.service.call("_setDataTooOldThresholdMs", new Object[] { param1 });
/*      */     } else {
/* 1174 */       this.service.call("_setDataTooOldThresholdMs", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getDataTooOldThresholdMs() throws CallError, InterruptedException {
/* 1182 */     return (Integer)this.service.call("_getDataTooOldThresholdMs", new Object[0]).get();
/*      */   }
/*      */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALNavigation.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */