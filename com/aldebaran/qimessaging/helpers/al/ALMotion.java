/*      */ package com.aldebaran.qimessaging.helpers.al;
/*      */ 
/*      */ import com.aldebaran.qimessaging.CallError;
/*      */ import com.aldebaran.qimessaging.Session;
/*      */ import com.aldebaran.qimessaging.Tuple2;
/*      */ import com.aldebaran.qimessaging.helpers.ALModule;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ALMotion
/*      */   extends ALModule
/*      */ {
/*      */   public ALMotion(Session session) {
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
/*      */   public void wakeUp() throws CallError, InterruptedException {
/*  162 */     if (this.isAsynchronous) {
/*  163 */       this.service.call("wakeUp", new Object[0]);
/*      */     } else {
/*  165 */       this.service.call("wakeUp", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void rest() throws CallError, InterruptedException {
/*  173 */     if (this.isAsynchronous) {
/*  174 */       this.service.call("rest", new Object[0]);
/*      */     } else {
/*  176 */       this.service.call("rest", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void rest(String param1) throws CallError, InterruptedException {
/*  184 */     if (this.isAsynchronous) {
/*  185 */       this.service.call("rest", new Object[] { param1 });
/*      */     } else {
/*  187 */       this.service.call("rest", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _rest(String chainName) throws CallError, InterruptedException {
/*  196 */     if (this.isAsynchronous) {
/*  197 */       this.service.call("_rest", new Object[] { chainName });
/*      */     } else {
/*  199 */       this.service.call("_rest", new Object[] { chainName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _stopChain(String chainName) throws CallError, InterruptedException {
/*  208 */     if (this.isAsynchronous) {
/*  209 */       this.service.call("_stopChain", new Object[] { chainName });
/*      */     } else {
/*  211 */       this.service.call("_stopChain", new Object[] { chainName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _shutdown() throws CallError, InterruptedException {
/*  219 */     if (this.isAsynchronous) {
/*  220 */       this.service.call("_shutdown", new Object[0]);
/*      */     } else {
/*  222 */       this.service.call("_shutdown", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _isChainGoToOrInRest(String chainName) throws CallError, InterruptedException {
/*  231 */     return (Boolean)this.service.call("_isChainGoToOrInRest", new Object[] { chainName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _setMotionPosture(String postureName, List<Float> bodyAngles) throws CallError, InterruptedException {
/*  242 */     return (Boolean)this.service.call("_setMotionPosture", new Object[] { postureName, bodyAngles }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getMotionPosture(String postureName) throws CallError, InterruptedException {
/*  252 */     return (List<Float>)this.service.call("_getMotionPosture", new Object[] { postureName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> _getMotionPostureList() throws CallError, InterruptedException {
/*  261 */     return (List<String>)this.service.call("_getMotionPostureList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean robotIsWakeUp() throws CallError, InterruptedException {
/*  270 */     return (Boolean)this.service.call("robotIsWakeUp", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stiffnessInterpolation(Object names, Object stiffnessLists, Object timeLists) throws CallError, InterruptedException {
/*  281 */     if (this.isAsynchronous) {
/*  282 */       this.service.call("stiffnessInterpolation", new Object[] { names, stiffnessLists, timeLists });
/*      */     } else {
/*  284 */       this.service.call("stiffnessInterpolation", new Object[] { names, stiffnessLists, timeLists }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setStiffnesses(Object names, Object stiffnesses) throws CallError, InterruptedException {
/*  294 */     if (this.isAsynchronous) {
/*  295 */       this.service.call("setStiffnesses", new Object[] { names, stiffnesses });
/*      */     } else {
/*  297 */       this.service.call("setStiffnesses", new Object[] { names, stiffnesses }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setStiffnesses(Object names, Object stiffnesses) throws CallError, InterruptedException {
/*  307 */     if (this.isAsynchronous) {
/*  308 */       this.service.call("_setStiffnesses", new Object[] { names, stiffnesses });
/*      */     } else {
/*  310 */       this.service.call("_setStiffnesses", new Object[] { names, stiffnesses }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getStiffnesses(Object jointName) throws CallError, InterruptedException {
/*  320 */     return (List<Float>)this.service.call("getStiffnesses", new Object[] { jointName }).get();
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
/*      */   public void angleInterpolation(Object names, Object angleLists, Object timeLists, Boolean isAbsolute) throws CallError, InterruptedException {
/*  332 */     if (this.isAsynchronous) {
/*  333 */       this.service.call("angleInterpolation", new Object[] { names, angleLists, timeLists, isAbsolute });
/*      */     } else {
/*  335 */       this.service.call("angleInterpolation", new Object[] { names, angleLists, timeLists, isAbsolute }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void angleInterpolationWithSpeed(Object names, Object targetAngles, Float maxSpeedFraction) throws CallError, InterruptedException {
/*  346 */     if (this.isAsynchronous) {
/*  347 */       this.service.call("angleInterpolationWithSpeed", new Object[] { names, targetAngles, maxSpeedFraction });
/*      */     } else {
/*  349 */       this.service.call("angleInterpolationWithSpeed", new Object[] { names, targetAngles, maxSpeedFraction }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void angleInterpolationBezier(List<String> jointNames, Object times, Object controlPoints) throws CallError, InterruptedException {
/*  360 */     if (this.isAsynchronous) {
/*  361 */       this.service.call("angleInterpolationBezier", new Object[] { jointNames, times, controlPoints });
/*      */     } else {
/*  363 */       this.service.call("angleInterpolationBezier", new Object[] { jointNames, times, controlPoints }).get();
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
/*      */   
/*      */   public void animation(List<String> jointNames, Object times, Object controlPoints, Object isAbsolute, Object supportSequence) throws CallError, InterruptedException {
/*  376 */     if (this.isAsynchronous) {
/*  377 */       this.service.call("animation", new Object[] { jointNames, times, controlPoints, isAbsolute, supportSequence });
/*      */     } else {
/*  379 */       this.service.call("animation", new Object[] { jointNames, times, controlPoints, isAbsolute, supportSequence }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAngles(Object names, Object angles, Float fractionMaxSpeed) throws CallError, InterruptedException {
/*  390 */     if (this.isAsynchronous) {
/*  391 */       this.service.call("setAngles", new Object[] { names, angles, fractionMaxSpeed });
/*      */     } else {
/*  393 */       this.service.call("setAngles", new Object[] { names, angles, fractionMaxSpeed }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAngles(Object names, Object angles, List<Float> fractionMaxSpeeds) throws CallError, InterruptedException {
/*  404 */     if (this.isAsynchronous) {
/*  405 */       this.service.call("setAngles", new Object[] { names, angles, fractionMaxSpeeds });
/*      */     } else {
/*  407 */       this.service.call("setAngles", new Object[] { names, angles, fractionMaxSpeeds }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void changeAngles(Object names, Object changes, Float fractionMaxSpeed) throws CallError, InterruptedException {
/*  418 */     if (this.isAsynchronous) {
/*  419 */       this.service.call("changeAngles", new Object[] { names, changes, fractionMaxSpeed });
/*      */     } else {
/*  421 */       this.service.call("changeAngles", new Object[] { names, changes, fractionMaxSpeed }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getAngles(Object names, Boolean useSensors) throws CallError, InterruptedException {
/*  432 */     return (List<Float>)this.service.call("getAngles", new Object[] { names, useSensors }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void openHand(String handName) throws CallError, InterruptedException {
/*  441 */     if (this.isAsynchronous) {
/*  442 */       this.service.call("openHand", new Object[] { handName });
/*      */     } else {
/*  444 */       this.service.call("openHand", new Object[] { handName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void closeHand(String handName) throws CallError, InterruptedException {
/*  453 */     if (this.isAsynchronous) {
/*  454 */       this.service.call("closeHand", new Object[] { handName });
/*      */     } else {
/*  456 */       this.service.call("closeHand", new Object[] { handName }).get();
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
/*  467 */     if (this.isAsynchronous) {
/*  468 */       this.service.call("move", new Object[] { x, y, theta });
/*      */     } else {
/*  470 */       this.service.call("move", new Object[] { x, y, theta }).get();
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
/*  482 */     if (this.isAsynchronous) {
/*  483 */       this.service.call("move", new Object[] { x, y, theta, moveConfig });
/*      */     } else {
/*  485 */       this.service.call("move", new Object[] { x, y, theta, moveConfig }).get();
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
/*  496 */     if (this.isAsynchronous) {
/*  497 */       this.service.call("moveToward", new Object[] { x, y, theta });
/*      */     } else {
/*  499 */       this.service.call("moveToward", new Object[] { x, y, theta }).get();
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
/*  511 */     if (this.isAsynchronous) {
/*  512 */       this.service.call("moveToward", new Object[] { x, y, theta, moveConfig });
/*      */     } else {
/*  514 */       this.service.call("moveToward", new Object[] { x, y, theta, moveConfig }).get();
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
/*      */   public void setWalkTargetVelocity(Float x, Float y, Float theta, Float frequency) throws CallError, InterruptedException {
/*  526 */     if (this.isAsynchronous) {
/*  527 */       this.service.call("setWalkTargetVelocity", new Object[] { x, y, theta, frequency });
/*      */     } else {
/*  529 */       this.service.call("setWalkTargetVelocity", new Object[] { x, y, theta, frequency }).get();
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
/*      */   
/*      */   public void setWalkTargetVelocity(Float x, Float y, Float theta, Float frequency, Object feetGaitConfig) throws CallError, InterruptedException {
/*  542 */     if (this.isAsynchronous) {
/*  543 */       this.service.call("setWalkTargetVelocity", new Object[] { x, y, theta, frequency, feetGaitConfig });
/*      */     } else {
/*  545 */       this.service.call("setWalkTargetVelocity", new Object[] { x, y, theta, frequency, feetGaitConfig }).get();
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
/*      */ 
/*      */   
/*      */   public void setWalkTargetVelocity(Float x, Float y, Float theta, Float frequency, Object leftFootMoveConfig, Object rightFootMoveConfig) throws CallError, InterruptedException {
/*  559 */     if (this.isAsynchronous) {
/*  560 */       this.service.call("setWalkTargetVelocity", new Object[] { x, y, theta, frequency, leftFootMoveConfig, rightFootMoveConfig });
/*      */     } else {
/*  562 */       this.service.call("setWalkTargetVelocity", new Object[] { x, y, theta, frequency, leftFootMoveConfig, rightFootMoveConfig }).get();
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
/*      */   public void _setMpcWalkTargetVelocity(Float x, Float y, Float theta, Float frequency) throws CallError, InterruptedException {
/*  574 */     if (this.isAsynchronous) {
/*  575 */       this.service.call("_setMpcWalkTargetVelocity", new Object[] { x, y, theta, frequency });
/*      */     } else {
/*  577 */       this.service.call("_setMpcWalkTargetVelocity", new Object[] { x, y, theta, frequency }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveTo(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  588 */     if (this.isAsynchronous) {
/*  589 */       this.service.call("moveTo", new Object[] { x, y, theta });
/*      */     } else {
/*  591 */       this.service.call("moveTo", new Object[] { x, y, theta }).get();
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
/*      */   public void moveTo(Float x, Float y, Float theta, Float time) throws CallError, InterruptedException {
/*  603 */     if (this.isAsynchronous) {
/*  604 */       this.service.call("moveTo", new Object[] { x, y, theta, time });
/*      */     } else {
/*  606 */       this.service.call("moveTo", new Object[] { x, y, theta, time }).get();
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
/*  618 */     if (this.isAsynchronous) {
/*  619 */       this.service.call("moveTo", new Object[] { x, y, theta, moveConfig });
/*      */     } else {
/*  621 */       this.service.call("moveTo", new Object[] { x, y, theta, moveConfig }).get();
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
/*      */   
/*      */   public void moveTo(Float x, Float y, Float theta, Float time, Object moveConfig) throws CallError, InterruptedException {
/*  634 */     if (this.isAsynchronous) {
/*  635 */       this.service.call("moveTo", new Object[] { x, y, theta, time, moveConfig });
/*      */     } else {
/*  637 */       this.service.call("moveTo", new Object[] { x, y, theta, time, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveTo(Object controlPoint) throws CallError, InterruptedException {
/*  647 */     if (this.isAsynchronous) {
/*  648 */       this.service.call("moveTo", new Object[] { controlPoint });
/*      */     } else {
/*  650 */       this.service.call("moveTo", new Object[] { controlPoint }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveTo(Object controlPoint, Object moveConfig) throws CallError, InterruptedException {
/*  661 */     if (this.isAsynchronous) {
/*  662 */       this.service.call("moveTo", new Object[] { controlPoint, moveConfig });
/*      */     } else {
/*  664 */       this.service.call("moveTo", new Object[] { controlPoint, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _moveToPod(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  675 */     if (this.isAsynchronous) {
/*  676 */       this.service.call("_moveToPod", new Object[] { x, y, theta });
/*      */     } else {
/*  678 */       this.service.call("_moveToPod", new Object[] { x, y, theta }).get();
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
/*      */   public void _moveToPod(Float x, Float y, Float theta, Object moveConfig) throws CallError, InterruptedException {
/*  690 */     if (this.isAsynchronous) {
/*  691 */       this.service.call("_moveToPod", new Object[] { x, y, theta, moveConfig });
/*      */     } else {
/*  693 */       this.service.call("_moveToPod", new Object[] { x, y, theta, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _followPath(Object path, Object moveConfig) throws CallError, InterruptedException {
/*  703 */     if (this.isAsynchronous) {
/*  704 */       this.service.call("_followPath", new Object[] { path, moveConfig });
/*      */     } else {
/*  706 */       this.service.call("_followPath", new Object[] { path, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _followPath(Object path) throws CallError, InterruptedException {
/*  715 */     if (this.isAsynchronous) {
/*  716 */       this.service.call("_followPath", new Object[] { path });
/*      */     } else {
/*  718 */       this.service.call("_followPath", new Object[] { path }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _followPathInWorld(Object poseStart, Object path, Object moveConfig) throws CallError, InterruptedException {
/*  729 */     if (this.isAsynchronous) {
/*  730 */       this.service.call("_followPathInWorld", new Object[] { poseStart, path, moveConfig });
/*      */     } else {
/*  732 */       this.service.call("_followPathInWorld", new Object[] { poseStart, path, moveConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _followPathInWorld(Object poseStart, Object path) throws CallError, InterruptedException {
/*  742 */     if (this.isAsynchronous) {
/*  743 */       this.service.call("_followPathInWorld", new Object[] { poseStart, path });
/*      */     } else {
/*  745 */       this.service.call("_followPathInWorld", new Object[] { poseStart, path }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setFollowPathSpeedFactor(Float speedFactor) throws CallError, InterruptedException {
/*  754 */     if (this.isAsynchronous) {
/*  755 */       this.service.call("_setFollowPathSpeedFactor", new Object[] { speedFactor });
/*      */     } else {
/*  757 */       this.service.call("_setFollowPathSpeedFactor", new Object[] { speedFactor }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _moveAlong(Object trajectory) throws CallError, InterruptedException {
/*  767 */     return (Integer)this.service.call("_moveAlong", new Object[] { trajectory }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _moveAlong(Object trajectory, Float scaleFactor) throws CallError, InterruptedException {
/*  778 */     return (Integer)this.service.call("_moveAlong", new Object[] { trajectory, scaleFactor }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getTrajectoryId() throws CallError, InterruptedException {
/*  786 */     return (Integer)this.service.call("_getTrajectoryId", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _stopAndStitchMoveAlong() throws CallError, InterruptedException {
/*  794 */     if (this.isAsynchronous) {
/*  795 */       this.service.call("_stopAndStitchMoveAlong", new Object[0]);
/*      */     } else {
/*  797 */       this.service.call("_stopAndStitchMoveAlong", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getRemainingPath(Float sampleStep) throws CallError, InterruptedException {
/*  807 */     return this.service.call("_getRemainingPath", new Object[] { sampleStep }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getRemainingTrajectory(Float timeStep, Float preview) throws CallError, InterruptedException {
/*  818 */     return this.service.call("_getRemainingTrajectory", new Object[] { timeStep, preview }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getTrajectoryCompletion() throws CallError, InterruptedException {
/*  827 */     return (Float)this.service.call("_getTrajectoryCompletion", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void walkTo(Float x, Float y, Float theta) throws CallError, InterruptedException {
/*  838 */     if (this.isAsynchronous) {
/*  839 */       this.service.call("walkTo", new Object[] { x, y, theta });
/*      */     } else {
/*  841 */       this.service.call("walkTo", new Object[] { x, y, theta }).get();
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
/*      */   public void walkTo(Float x, Float y, Float theta, Object feetGaitConfig) throws CallError, InterruptedException {
/*  853 */     if (this.isAsynchronous) {
/*  854 */       this.service.call("walkTo", new Object[] { x, y, theta, feetGaitConfig });
/*      */     } else {
/*  856 */       this.service.call("walkTo", new Object[] { x, y, theta, feetGaitConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void walkTo(Object controlPoint) throws CallError, InterruptedException {
/*  865 */     if (this.isAsynchronous) {
/*  866 */       this.service.call("walkTo", new Object[] { controlPoint });
/*      */     } else {
/*  868 */       this.service.call("walkTo", new Object[] { controlPoint }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void walkTo(Object controlPoint, Object feetGaitConfig) throws CallError, InterruptedException {
/*  878 */     if (this.isAsynchronous) {
/*  879 */       this.service.call("walkTo", new Object[] { controlPoint, feetGaitConfig });
/*      */     } else {
/*  881 */       this.service.call("walkTo", new Object[] { controlPoint, feetGaitConfig }).get();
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
/*      */   public void setFootSteps(List<String> legName, Object footSteps, List<Float> timeList, Boolean clearExisting) throws CallError, InterruptedException {
/*  893 */     if (this.isAsynchronous) {
/*  894 */       this.service.call("setFootSteps", new Object[] { legName, footSteps, timeList, clearExisting });
/*      */     } else {
/*  896 */       this.service.call("setFootSteps", new Object[] { legName, footSteps, timeList, clearExisting }).get();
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
/*      */   public void setFootStepsWithSpeed(List<String> legName, Object footSteps, List<Float> fractionMaxSpeed, Boolean clearExisting) throws CallError, InterruptedException {
/*  908 */     if (this.isAsynchronous) {
/*  909 */       this.service.call("setFootStepsWithSpeed", new Object[] { legName, footSteps, fractionMaxSpeed, clearExisting });
/*      */     } else {
/*  911 */       this.service.call("setFootStepsWithSpeed", new Object[] { legName, footSteps, fractionMaxSpeed, clearExisting }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getFootSteps() throws CallError, InterruptedException {
/*  920 */     return this.service.call("getFootSteps", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void walkInit() throws CallError, InterruptedException {
/*  928 */     if (this.isAsynchronous) {
/*  929 */       this.service.call("walkInit", new Object[0]);
/*      */     } else {
/*  931 */       this.service.call("walkInit", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveInit() throws CallError, InterruptedException {
/*  939 */     if (this.isAsynchronous) {
/*  940 */       this.service.call("moveInit", new Object[0]);
/*      */     } else {
/*  942 */       this.service.call("moveInit", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void waitUntilWalkIsFinished() throws CallError, InterruptedException {
/*  950 */     if (this.isAsynchronous) {
/*  951 */       this.service.call("waitUntilWalkIsFinished", new Object[0]);
/*      */     } else {
/*  953 */       this.service.call("waitUntilWalkIsFinished", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void waitUntilMoveIsFinished() throws CallError, InterruptedException {
/*  961 */     if (this.isAsynchronous) {
/*  962 */       this.service.call("waitUntilMoveIsFinished", new Object[0]);
/*      */     } else {
/*  964 */       this.service.call("waitUntilMoveIsFinished", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean walkIsActive() throws CallError, InterruptedException {
/*  972 */     return (Boolean)this.service.call("walkIsActive", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean moveIsActive() throws CallError, InterruptedException {
/*  981 */     return (Boolean)this.service.call("moveIsActive", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stopWalk() throws CallError, InterruptedException {
/*  989 */     if (this.isAsynchronous) {
/*  990 */       this.service.call("stopWalk", new Object[0]);
/*      */     } else {
/*  992 */       this.service.call("stopWalk", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stopMove() throws CallError, InterruptedException {
/* 1001 */     if (this.isAsynchronous) {
/* 1002 */       this.service.call("stopMove", new Object[0]);
/*      */     } else {
/* 1004 */       this.service.call("stopMove", new Object[0]).get();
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getFootGaitConfig(String config) throws CallError, InterruptedException {
/* 1022 */     return this.service.call("getFootGaitConfig", new Object[] { config }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getMoveConfig(String config) throws CallError, InterruptedException {
/* 1032 */     return this.service.call("getMoveConfig", new Object[] { config }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getRobotPosition(Boolean useSensors) throws CallError, InterruptedException {
/* 1042 */     return (List<Float>)this.service.call("getRobotPosition", new Object[] { useSensors }).get();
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
/*      */   public List<Float> getNextRobotPosition() throws CallError, InterruptedException {
/* 1054 */     return (List<Float>)this.service.call("getNextRobotPosition", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getStopMovePosition() throws CallError, InterruptedException {
/* 1063 */     return (List<Float>)this.service.call("_getStopMovePosition", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getRobotVelocity() throws CallError, InterruptedException {
/* 1072 */     return (List<Float>)this.service.call("getRobotVelocity", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getCumulatedDisplacement() throws CallError, InterruptedException {
/* 1081 */     return (List<Float>)this.service.call("_getCumulatedDisplacement", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getWalkArmsEnabled() throws CallError, InterruptedException {
/* 1090 */     return this.service.call("getWalkArmsEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setWalkArmsEnabled(Boolean leftArmEnabled, Boolean rightArmEnabled) throws CallError, InterruptedException {
/* 1100 */     if (this.isAsynchronous) {
/* 1101 */       this.service.call("setWalkArmsEnabled", new Object[] { leftArmEnabled, rightArmEnabled });
/*      */     } else {
/* 1103 */       this.service.call("setWalkArmsEnabled", new Object[] { leftArmEnabled, rightArmEnabled }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getMoveArmsEnabled(String chainName) throws CallError, InterruptedException {
/* 1113 */     return (Boolean)this.service.call("getMoveArmsEnabled", new Object[] { chainName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMoveArmsEnabled(Boolean leftArmEnabled, Boolean rightArmEnabled) throws CallError, InterruptedException {
/* 1123 */     if (this.isAsynchronous) {
/* 1124 */       this.service.call("setMoveArmsEnabled", new Object[] { leftArmEnabled, rightArmEnabled });
/*      */     } else {
/* 1126 */       this.service.call("setMoveArmsEnabled", new Object[] { leftArmEnabled, rightArmEnabled }).get();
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
/*      */ 
/*      */   
/*      */   public void positionInterpolation(String chainName, Integer space, Object path, Integer axisMask, Object durations, Boolean isAbsolute) throws CallError, InterruptedException {
/* 1140 */     if (this.isAsynchronous) {
/* 1141 */       this.service.call("positionInterpolation", new Object[] { chainName, space, path, axisMask, durations, isAbsolute });
/*      */     } else {
/* 1143 */       this.service.call("positionInterpolation", new Object[] { chainName, space, path, axisMask, durations, isAbsolute }).get();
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
/*      */ 
/*      */   
/*      */   public void positionInterpolations(List<String> effectorNames, Integer taskSpaceForAllPaths, Object paths, Object axisMasks, Object relativeTimes, Boolean isAbsolute) throws CallError, InterruptedException {
/* 1157 */     if (this.isAsynchronous) {
/* 1158 */       this.service.call("positionInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes, isAbsolute });
/*      */     } else {
/* 1160 */       this.service.call("positionInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes, isAbsolute }).get();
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
/*      */   
/*      */   public void positionInterpolations(Object effectorNames, Object taskSpaceForAllPaths, Object paths, Object axisMasks, Object relativeTimes) throws CallError, InterruptedException {
/* 1173 */     if (this.isAsynchronous) {
/* 1174 */       this.service.call("positionInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes });
/*      */     } else {
/* 1176 */       this.service.call("positionInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes }).get();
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
/*      */   
/*      */   public void setPosition(String chainName, Integer space, List<Float> position, Float fractionMaxSpeed, Integer axisMask) throws CallError, InterruptedException {
/* 1189 */     if (this.isAsynchronous) {
/* 1190 */       this.service.call("setPosition", new Object[] { chainName, space, position, fractionMaxSpeed, axisMask });
/*      */     } else {
/* 1192 */       this.service.call("setPosition", new Object[] { chainName, space, position, fractionMaxSpeed, axisMask }).get();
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
/*      */   
/*      */   public void setPositions(Object names, Object spaces, Object positions, Float fractionMaxSpeed, Object axisMask) throws CallError, InterruptedException {
/* 1205 */     if (this.isAsynchronous) {
/* 1206 */       this.service.call("setPositions", new Object[] { names, spaces, positions, fractionMaxSpeed, axisMask });
/*      */     } else {
/* 1208 */       this.service.call("setPositions", new Object[] { names, spaces, positions, fractionMaxSpeed, axisMask }).get();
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
/*      */   
/*      */   public void changePosition(String effectorName, Integer space, List<Float> positionChange, Float fractionMaxSpeed, Integer axisMask) throws CallError, InterruptedException {
/* 1221 */     if (this.isAsynchronous) {
/* 1222 */       this.service.call("changePosition", new Object[] { effectorName, space, positionChange, fractionMaxSpeed, axisMask });
/*      */     } else {
/* 1224 */       this.service.call("changePosition", new Object[] { effectorName, space, positionChange, fractionMaxSpeed, axisMask }).get();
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
/*      */   public List<Float> getPosition(String name, Integer space, Boolean useSensorValues) throws CallError, InterruptedException {
/* 1236 */     return (List<Float>)this.service.call("getPosition", new Object[] { name, space, useSensorValues }).get();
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
/*      */ 
/*      */   
/*      */   public void transformInterpolation(String chainName, Integer space, Object path, Integer axisMask, Object duration, Boolean isAbsolute) throws CallError, InterruptedException {
/* 1250 */     if (this.isAsynchronous) {
/* 1251 */       this.service.call("transformInterpolation", new Object[] { chainName, space, path, axisMask, duration, isAbsolute });
/*      */     } else {
/* 1253 */       this.service.call("transformInterpolation", new Object[] { chainName, space, path, axisMask, duration, isAbsolute }).get();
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
/*      */ 
/*      */   
/*      */   public void transformInterpolations(List<String> effectorNames, Integer taskSpaceForAllPaths, Object paths, Object axisMasks, Object relativeTimes, Boolean isAbsolute) throws CallError, InterruptedException {
/* 1267 */     if (this.isAsynchronous) {
/* 1268 */       this.service.call("transformInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes, isAbsolute });
/*      */     } else {
/* 1270 */       this.service.call("transformInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes, isAbsolute }).get();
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
/*      */   
/*      */   public void transformInterpolations(Object effectorNames, Object taskSpaceForAllPaths, Object paths, Object axisMasks, Object relativeTimes) throws CallError, InterruptedException {
/* 1283 */     if (this.isAsynchronous) {
/* 1284 */       this.service.call("transformInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes });
/*      */     } else {
/* 1286 */       this.service.call("transformInterpolations", new Object[] { effectorNames, taskSpaceForAllPaths, paths, axisMasks, relativeTimes }).get();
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
/*      */   
/*      */   public void setTransform(String chainName, Integer space, List<Float> transform, Float fractionMaxSpeed, Integer axisMask) throws CallError, InterruptedException {
/* 1299 */     if (this.isAsynchronous) {
/* 1300 */       this.service.call("setTransform", new Object[] { chainName, space, transform, fractionMaxSpeed, axisMask });
/*      */     } else {
/* 1302 */       this.service.call("setTransform", new Object[] { chainName, space, transform, fractionMaxSpeed, axisMask }).get();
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
/*      */   
/*      */   public void setTransforms(Object names, Object spaces, Object transforms, Float fractionMaxSpeed, Object axisMask) throws CallError, InterruptedException {
/* 1315 */     if (this.isAsynchronous) {
/* 1316 */       this.service.call("setTransforms", new Object[] { names, spaces, transforms, fractionMaxSpeed, axisMask });
/*      */     } else {
/* 1318 */       this.service.call("setTransforms", new Object[] { names, spaces, transforms, fractionMaxSpeed, axisMask }).get();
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
/*      */   
/*      */   public void changeTransform(String chainName, Integer space, List<Float> transform, Float fractionMaxSpeed, Integer axisMask) throws CallError, InterruptedException {
/* 1331 */     if (this.isAsynchronous) {
/* 1332 */       this.service.call("changeTransform", new Object[] { chainName, space, transform, fractionMaxSpeed, axisMask });
/*      */     } else {
/* 1334 */       this.service.call("changeTransform", new Object[] { chainName, space, transform, fractionMaxSpeed, axisMask }).get();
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
/*      */   public List<Float> getTransform(String name, Integer space, Boolean useSensorValues) throws CallError, InterruptedException {
/* 1346 */     return (List<Float>)this.service.call("getTransform", new Object[] { name, space, useSensorValues }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getSensorTransformAtTime(String sensorName, Tuple2<Long, Long> timestamp) throws CallError, InterruptedException {
/* 1357 */     return (List<Float>)this.service.call("_getSensorTransformAtTime", new Object[] { sensorName, timestamp }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wbEnable(Boolean isEnabled) throws CallError, InterruptedException {
/* 1366 */     if (this.isAsynchronous) {
/* 1367 */       this.service.call("wbEnable", new Object[] { isEnabled });
/*      */     } else {
/* 1369 */       this.service.call("wbEnable", new Object[] { isEnabled }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wbFootState(String stateName, String supportLeg) throws CallError, InterruptedException {
/* 1379 */     if (this.isAsynchronous) {
/* 1380 */       this.service.call("wbFootState", new Object[] { stateName, supportLeg });
/*      */     } else {
/* 1382 */       this.service.call("wbFootState", new Object[] { stateName, supportLeg }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wbEnableBalanceConstraint(Boolean isEnable, String supportLeg) throws CallError, InterruptedException {
/* 1392 */     if (this.isAsynchronous) {
/* 1393 */       this.service.call("wbEnableBalanceConstraint", new Object[] { isEnable, supportLeg });
/*      */     } else {
/* 1395 */       this.service.call("wbEnableBalanceConstraint", new Object[] { isEnable, supportLeg }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wbGoToBalance(String supportLeg, Float duration) throws CallError, InterruptedException {
/* 1405 */     if (this.isAsynchronous) {
/* 1406 */       this.service.call("wbGoToBalance", new Object[] { supportLeg, duration });
/*      */     } else {
/* 1408 */       this.service.call("wbGoToBalance", new Object[] { supportLeg, duration }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wbEnableEffectorControl(String effectorName, Boolean isEnabled) throws CallError, InterruptedException {
/* 1418 */     if (this.isAsynchronous) {
/* 1419 */       this.service.call("wbEnableEffectorControl", new Object[] { effectorName, isEnabled });
/*      */     } else {
/* 1421 */       this.service.call("wbEnableEffectorControl", new Object[] { effectorName, isEnabled }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wbSetEffectorControl(String effectorName, Object targetCoordinate) throws CallError, InterruptedException {
/* 1431 */     if (this.isAsynchronous) {
/* 1432 */       this.service.call("wbSetEffectorControl", new Object[] { effectorName, targetCoordinate });
/*      */     } else {
/* 1434 */       this.service.call("wbSetEffectorControl", new Object[] { effectorName, targetCoordinate }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wbEnableEffectorOptimization(String effectorName, Boolean isActive) throws CallError, InterruptedException {
/* 1444 */     if (this.isAsynchronous) {
/* 1445 */       this.service.call("wbEnableEffectorOptimization", new Object[] { effectorName, isActive });
/*      */     } else {
/* 1447 */       this.service.call("wbEnableEffectorOptimization", new Object[] { effectorName, isActive }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String _wbGetBalanceState() throws CallError, InterruptedException {
/* 1456 */     return (String)this.service.call("_wbGetBalanceState", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _wbIsActive() throws CallError, InterruptedException {
/* 1465 */     return (Boolean)this.service.call("_wbIsActive", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbDefaultConfiguration() throws CallError, InterruptedException {
/* 1473 */     if (this.isAsynchronous) {
/* 1474 */       this.service.call("_wbDefaultConfiguration", new Object[0]);
/*      */     } else {
/* 1476 */       this.service.call("_wbDefaultConfiguration", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String _wbGetFootState(String supportLeg) throws CallError, InterruptedException {
/* 1486 */     return (String)this.service.call("_wbGetFootState", new Object[] { supportLeg }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbSetReferencePosture(String postureName) throws CallError, InterruptedException {
/* 1495 */     if (this.isAsynchronous) {
/* 1496 */       this.service.call("_wbSetReferencePosture", new Object[] { postureName });
/*      */     } else {
/* 1498 */       this.service.call("_wbSetReferencePosture", new Object[] { postureName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbSetBalanceSecurityMargin(Float percentForwards, Float percentSideways) throws CallError, InterruptedException {
/* 1508 */     if (this.isAsynchronous) {
/* 1509 */       this.service.call("_wbSetBalanceSecurityMargin", new Object[] { percentForwards, percentSideways });
/*      */     } else {
/* 1511 */       this.service.call("_wbSetBalanceSecurityMargin", new Object[] { percentForwards, percentSideways }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbSetJointWeighting(String jointNames, Float weightings) throws CallError, InterruptedException {
/* 1521 */     if (this.isAsynchronous) {
/* 1522 */       this.service.call("_wbSetJointWeighting", new Object[] { jointNames, weightings });
/*      */     } else {
/* 1524 */       this.service.call("_wbSetJointWeighting", new Object[] { jointNames, weightings }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbSetJointStiffness(String jointName, Float stateName) throws CallError, InterruptedException {
/* 1535 */     if (this.isAsynchronous) {
/* 1536 */       this.service.call("_wbSetJointStiffness", new Object[] { jointName, stateName });
/*      */     } else {
/* 1538 */       this.service.call("_wbSetJointStiffness", new Object[] { jointName, stateName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbSetArticularLimitPreview(String jointName, Integer stateName) throws CallError, InterruptedException {
/* 1549 */     if (this.isAsynchronous) {
/* 1550 */       this.service.call("_wbSetArticularLimitPreview", new Object[] { jointName, stateName });
/*      */     } else {
/* 1552 */       this.service.call("_wbSetArticularLimitPreview", new Object[] { jointName, stateName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbEnableEffectorConstraint(String effectorName, Boolean isActive, Integer axisMask) throws CallError, InterruptedException {
/* 1563 */     if (this.isAsynchronous) {
/* 1564 */       this.service.call("_wbEnableEffectorConstraint", new Object[] { effectorName, isActive, axisMask });
/*      */     } else {
/* 1566 */       this.service.call("_wbEnableEffectorConstraint", new Object[] { effectorName, isActive, axisMask }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _wbGetEffectorConstraint(String effectorName) throws CallError, InterruptedException {
/* 1576 */     return this.service.call("_wbGetEffectorConstraint", new Object[] { effectorName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbAxisMaskEffector(String effectorName, Boolean isOptimized, Integer axisMask) throws CallError, InterruptedException {
/* 1587 */     if (this.isAsynchronous) {
/* 1588 */       this.service.call("_wbAxisMaskEffector", new Object[] { effectorName, isOptimized, axisMask });
/*      */     } else {
/* 1590 */       this.service.call("_wbAxisMaskEffector", new Object[] { effectorName, isOptimized, axisMask }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbEnableJointOptimization(String jointName, Boolean isActive) throws CallError, InterruptedException {
/* 1600 */     if (this.isAsynchronous) {
/* 1601 */       this.service.call("_wbEnableJointOptimization", new Object[] { jointName, isActive });
/*      */     } else {
/* 1603 */       this.service.call("_wbEnableJointOptimization", new Object[] { jointName, isActive }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _wbGetEffectorOptimization(String effectorName) throws CallError, InterruptedException {
/* 1613 */     return this.service.call("_wbGetEffectorOptimization", new Object[] { effectorName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbSetEffectorWeight(String effectorName, Object weightingList) throws CallError, InterruptedException {
/* 1623 */     if (this.isAsynchronous) {
/* 1624 */       this.service.call("_wbSetEffectorWeight", new Object[] { effectorName, weightingList });
/*      */     } else {
/* 1626 */       this.service.call("_wbSetEffectorWeight", new Object[] { effectorName, weightingList }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _wbSetEffectorStiffness(String effectorName, Object stiffnessList) throws CallError, InterruptedException {
/* 1636 */     if (this.isAsynchronous) {
/* 1637 */       this.service.call("_wbSetEffectorStiffness", new Object[] { effectorName, stiffnessList });
/*      */     } else {
/* 1639 */       this.service.call("_wbSetEffectorStiffness", new Object[] { effectorName, stiffnessList }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setCollisionProtectionEnabled(String pChainName, Boolean pEnable) throws CallError, InterruptedException {
/* 1650 */     return (Boolean)this.service.call("setCollisionProtectionEnabled", new Object[] { pChainName, pEnable }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getCollisionProtectionEnabled(String pChainName) throws CallError, InterruptedException {
/* 1660 */     return (Boolean)this.service.call("getCollisionProtectionEnabled", new Object[] { pChainName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setExternalCollisionProtectionEnabled(String pName, Boolean pEnable) throws CallError, InterruptedException {
/* 1670 */     if (this.isAsynchronous) {
/* 1671 */       this.service.call("setExternalCollisionProtectionEnabled", new Object[] { pName, pEnable });
/*      */     } else {
/* 1673 */       this.service.call("setExternalCollisionProtectionEnabled", new Object[] { pName, pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enablePhysicalInteractionForChain(String pChain, Boolean pEnabled) throws CallError, InterruptedException {
/* 1683 */     if (this.isAsynchronous) {
/* 1684 */       this.service.call("_enablePhysicalInteractionForChain", new Object[] { pChain, pEnabled });
/*      */     } else {
/* 1686 */       this.service.call("_enablePhysicalInteractionForChain", new Object[] { pChain, pEnabled }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getChainClosestObstaclePosition(String pName, Integer space) throws CallError, InterruptedException {
/* 1697 */     return (List<Float>)this.service.call("getChainClosestObstaclePosition", new Object[] { pName, space }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getExternalCollisionProtectionEnabled(String pName) throws CallError, InterruptedException {
/* 1707 */     return (Boolean)this.service.call("getExternalCollisionProtectionEnabled", new Object[] { pName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOrthogonalSecurityDistance(Float securityDistance) throws CallError, InterruptedException {
/* 1716 */     if (this.isAsynchronous) {
/* 1717 */       this.service.call("setOrthogonalSecurityDistance", new Object[] { securityDistance });
/*      */     } else {
/* 1719 */       this.service.call("setOrthogonalSecurityDistance", new Object[] { securityDistance }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getOrthogonalSecurityDistance() throws CallError, InterruptedException {
/* 1728 */     return (Float)this.service.call("getOrthogonalSecurityDistance", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTangentialSecurityDistance(Float securityDistance) throws CallError, InterruptedException {
/* 1737 */     if (this.isAsynchronous) {
/* 1738 */       this.service.call("setTangentialSecurityDistance", new Object[] { securityDistance });
/*      */     } else {
/* 1740 */       this.service.call("setTangentialSecurityDistance", new Object[] { securityDistance }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getTangentialSecurityDistance() throws CallError, InterruptedException {
/* 1749 */     return (Float)this.service.call("getTangentialSecurityDistance", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String isCollision(String pChainName) throws CallError, InterruptedException {
/* 1760 */     return (String)this.service.call("isCollision", new Object[] { pChainName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _getCollisionStateForObstacleSummary(String pChainName) throws CallError, InterruptedException {
/* 1770 */     return (Boolean)this.service.call("_getCollisionStateForObstacleSummary", new Object[] { pChainName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getCollisionNames() throws CallError, InterruptedException {
/* 1780 */     return this.service.call("_getCollisionNames", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getCollisionShapes(String pName) throws CallError, InterruptedException {
/* 1790 */     return this.service.call("_getCollisionShapes", new Object[] { pName }).get();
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
/*      */ 
/*      */   
/*      */   public void _setCollisionShapes(List<String> pNameList, List<String> pPairList, List<String> pBodyList, List<String> pTypeList, Object pShapeList, Object pPositionList) throws CallError, InterruptedException {
/* 1804 */     if (this.isAsynchronous) {
/* 1805 */       this.service.call("_setCollisionShapes", new Object[] { pNameList, pPairList, pBodyList, pTypeList, pShapeList, pPositionList });
/*      */     } else {
/* 1807 */       this.service.call("_setCollisionShapes", new Object[] { pNameList, pPairList, pBodyList, pTypeList, pShapeList, pPositionList }).get();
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
/*      */   public void _setCollisionShapes(List<String> pNameList, List<String> pPairList, Object pShapeList, Object pPositionList) throws CallError, InterruptedException {
/* 1819 */     if (this.isAsynchronous) {
/* 1820 */       this.service.call("_setCollisionShapes", new Object[] { pNameList, pPairList, pShapeList, pPositionList });
/*      */     } else {
/* 1822 */       this.service.call("_setCollisionShapes", new Object[] { pNameList, pPairList, pShapeList, pPositionList }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getDetectedCollisions(Float pMinimumDistance) throws CallError, InterruptedException {
/* 1832 */     return this.service.call("_getDetectedCollisions", new Object[] { pMinimumDistance }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getDangerousRegion() throws CallError, InterruptedException {
/* 1841 */     return this.service.call("_getDangerousRegion", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFallManagerEnabled(Boolean pEnable) throws CallError, InterruptedException {
/* 1851 */     if (this.isAsynchronous) {
/* 1852 */       this.service.call("setFallManagerEnabled", new Object[] { pEnable });
/*      */     } else {
/* 1854 */       this.service.call("setFallManagerEnabled", new Object[] { pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getFallManagerEnabled() throws CallError, InterruptedException {
/* 1864 */     return (Boolean)this.service.call("getFallManagerEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPushRecoveryEnabled(Boolean pEnable) throws CallError, InterruptedException {
/* 1873 */     if (this.isAsynchronous) {
/* 1874 */       this.service.call("setPushRecoveryEnabled", new Object[] { pEnable });
/*      */     } else {
/* 1876 */       this.service.call("setPushRecoveryEnabled", new Object[] { pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setPushRecoveryEnabled(Boolean pEnable) throws CallError, InterruptedException {
/* 1885 */     if (this.isAsynchronous) {
/* 1886 */       this.service.call("_setPushRecoveryEnabled", new Object[] { pEnable });
/*      */     } else {
/* 1888 */       this.service.call("_setPushRecoveryEnabled", new Object[] { pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getPushRecoveryEnabled() throws CallError, InterruptedException {
/* 1898 */     return (Boolean)this.service.call("getPushRecoveryEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSmartStiffnessEnabled(Boolean pEnable) throws CallError, InterruptedException {
/* 1907 */     if (this.isAsynchronous) {
/* 1908 */       this.service.call("setSmartStiffnessEnabled", new Object[] { pEnable });
/*      */     } else {
/* 1910 */       this.service.call("setSmartStiffnessEnabled", new Object[] { pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getSmartStiffnessEnabled() throws CallError, InterruptedException {
/* 1920 */     return (Boolean)this.service.call("getSmartStiffnessEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDiagnosisEffectEnabled(Boolean pEnable) throws CallError, InterruptedException {
/* 1929 */     if (this.isAsynchronous) {
/* 1930 */       this.service.call("setDiagnosisEffectEnabled", new Object[] { pEnable });
/*      */     } else {
/* 1932 */       this.service.call("setDiagnosisEffectEnabled", new Object[] { pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getDiagnosisEffectEnabled() throws CallError, InterruptedException {
/* 1942 */     return (Boolean)this.service.call("getDiagnosisEffectEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getJointNames(String name) throws CallError, InterruptedException {
/* 1952 */     return (List<String>)this.service.call("getJointNames", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getBodyNames(String name) throws CallError, InterruptedException {
/* 1962 */     return (List<String>)this.service.call("getBodyNames", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getSensorNames() throws CallError, InterruptedException {
/* 1971 */     return (List<String>)this.service.call("getSensorNames", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getLimits(String name) throws CallError, InterruptedException {
/* 1981 */     return this.service.call("getLimits", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getFullLimits(String name) throws CallError, InterruptedException {
/* 1991 */     return this.service.call("_getFullLimits", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getMotionCycleTime() throws CallError, InterruptedException {
/* 2000 */     return (Integer)this.service.call("getMotionCycleTime", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getMotionCycleNumber() throws CallError, InterruptedException {
/* 2009 */     return (Integer)this.service.call("_getMotionCycleNumber", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getRobotConfig() throws CallError, InterruptedException {
/* 2018 */     return this.service.call("getRobotConfig", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getSummary() throws CallError, InterruptedException {
/* 2027 */     return (String)this.service.call("getSummary", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getMass(String pName) throws CallError, InterruptedException {
/* 2037 */     return (Float)this.service.call("getMass", new Object[] { pName }).get();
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
/*      */   public List<Float> getCOM(String pName, Integer pSpace, Boolean pUseSensorValues) throws CallError, InterruptedException {
/* 2049 */     return (List<Float>)this.service.call("getCOM", new Object[] { pName, pSpace, pUseSensorValues }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<List<Float>> getSupportPolygon(Integer pSpace, Boolean pUseSensorValues) throws CallError, InterruptedException {
/* 2060 */     return (List<List<Float>>)this.service.call("getSupportPolygon", new Object[] { pSpace, pUseSensorValues }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getTorque(Object names, Boolean useSensor) throws CallError, InterruptedException {
/* 2071 */     return (List<Float>)this.service.call("_getTorque", new Object[] { names, useSensor }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getInertia(String pName) throws CallError, InterruptedException {
/* 2081 */     return (List<Float>)this.service.call("_getInertia", new Object[] { pName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMotionConfig(Object config) throws CallError, InterruptedException {
/* 2090 */     if (this.isAsynchronous) {
/* 2091 */       this.service.call("setMotionConfig", new Object[] { config });
/*      */     } else {
/* 2093 */       this.service.call("setMotionConfig", new Object[] { config }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _naoqiIsReadyCallback() throws CallError, InterruptedException {
/* 2101 */     if (this.isAsynchronous) {
/* 2102 */       this.service.call("_naoqiIsReadyCallback", new Object[0]);
/*      */     } else {
/* 2104 */       this.service.call("_naoqiIsReadyCallback", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _preferenceUpdatedCallback(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 2112 */     if (this.isAsynchronous) {
/* 2113 */       this.service.call("_preferenceUpdatedCallback", new Object[] { param1, param2, param3 });
/*      */     } else {
/* 2115 */       this.service.call("_preferenceUpdatedCallback", new Object[] { param1, param2, param3 }).get();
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
/*      */ 
/*      */   
/*      */   public void updateTrackerTarget(Float pTargetPositionWy, Float pTargetPositionWz, Integer pTimeSinceDetectionMs, Boolean pUseOfWholeBody) throws CallError, InterruptedException {
/* 2129 */     if (this.isAsynchronous) {
/* 2130 */       this.service.call("updateTrackerTarget", new Object[] { pTargetPositionWy, pTargetPositionWz, pTimeSinceDetectionMs, pUseOfWholeBody });
/*      */     } else {
/* 2132 */       this.service.call("updateTrackerTarget", new Object[] { pTargetPositionWy, pTargetPositionWz, pTimeSinceDetectionMs, pUseOfWholeBody }).get();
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
/*      */ 
/*      */ 
/*      */   
/*      */   public void _trackerAnticipation(List<String> pNames, List<Float> pTargetPositions, Integer pTimeSinceDetectionMs, Boolean pUseOfWholeBody, Boolean pIsPointAt) throws CallError, InterruptedException {
/* 2147 */     if (this.isAsynchronous) {
/* 2148 */       this.service.call("_trackerAnticipation", new Object[] { pNames, pTargetPositions, pTimeSinceDetectionMs, pUseOfWholeBody, pIsPointAt });
/*      */     } else {
/* 2150 */       this.service.call("_trackerAnticipation", new Object[] { pNames, pTargetPositions, pTimeSinceDetectionMs, pUseOfWholeBody, pIsPointAt }).get();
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
/*      */ 
/*      */   
/*      */   public void _trackerWithSpeed(List<String> pNames, List<Float> pTargetPositions, List<Float> pTimeSinceDetectionMs, Boolean pMaxSpeedFraction, Boolean pUseOfWholeBody) throws CallError, InterruptedException {
/* 2164 */     if (this.isAsynchronous) {
/* 2165 */       this.service.call("_trackerWithSpeed", new Object[] { pNames, pTargetPositions, pTimeSinceDetectionMs, pMaxSpeedFraction, pUseOfWholeBody });
/*      */     } else {
/* 2167 */       this.service.call("_trackerWithSpeed", new Object[] { pNames, pTargetPositions, pTimeSinceDetectionMs, pMaxSpeedFraction, pUseOfWholeBody }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _lookAt(List<Float> pTargetPosition, Integer pFrame, Float pMaxSpeedFraction) throws CallError, InterruptedException {
/* 2178 */     if (this.isAsynchronous) {
/* 2179 */       this.service.call("_lookAt", new Object[] { pTargetPosition, pFrame, pMaxSpeedFraction });
/*      */     } else {
/* 2181 */       this.service.call("_lookAt", new Object[] { pTargetPosition, pFrame, pMaxSpeedFraction }).get();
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
/*      */   public void _lookAt(List<Float> pTargetPosition, Integer pFrame, Integer pEffectorId, Float pMaxSpeedFraction) throws CallError, InterruptedException {
/* 2193 */     if (this.isAsynchronous) {
/* 2194 */       this.service.call("_lookAt", new Object[] { pTargetPosition, pFrame, pEffectorId, pMaxSpeedFraction });
/*      */     } else {
/* 2196 */       this.service.call("_lookAt", new Object[] { pTargetPosition, pFrame, pEffectorId, pMaxSpeedFraction }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _stopLookAt(Boolean pWithSpeed) throws CallError, InterruptedException {
/* 2207 */     if (this.isAsynchronous) {
/* 2208 */       this.service.call("_stopLookAt", new Object[] { pWithSpeed });
/*      */     } else {
/* 2210 */       this.service.call("_stopLookAt", new Object[] { pWithSpeed }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _stopPointAt(Boolean pWithSpeed) throws CallError, InterruptedException {
/* 2221 */     if (this.isAsynchronous) {
/* 2222 */       this.service.call("_stopPointAt", new Object[] { pWithSpeed });
/*      */     } else {
/* 2224 */       this.service.call("_stopPointAt", new Object[] { pWithSpeed }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _updateObstacles(List<List<Float>> obstacles) throws CallError, InterruptedException {
/* 2233 */     if (this.isAsynchronous) {
/* 2234 */       this.service.call("_updateObstacles", new Object[] { obstacles });
/*      */     } else {
/* 2236 */       this.service.call("_updateObstacles", new Object[] { obstacles }).get();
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
/*      */   public void setBreathEnabled(String pChain, Boolean pIsEnabled) throws CallError, InterruptedException {
/* 2248 */     if (this.isAsynchronous) {
/* 2249 */       this.service.call("setBreathEnabled", new Object[] { pChain, pIsEnabled });
/*      */     } else {
/* 2251 */       this.service.call("setBreathEnabled", new Object[] { pChain, pIsEnabled }).get();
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
/*      */   public Boolean getBreathEnabled(String pChain) throws CallError, InterruptedException {
/* 2263 */     return (Boolean)this.service.call("getBreathEnabled", new Object[] { pChain }).get();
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
/*      */   public void setBreathConfig(Object pConfig) throws CallError, InterruptedException {
/* 2275 */     if (this.isAsynchronous) {
/* 2276 */       this.service.call("setBreathConfig", new Object[] { pConfig });
/*      */     } else {
/* 2278 */       this.service.call("setBreathConfig", new Object[] { pConfig }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getBreathConfig() throws CallError, InterruptedException {
/* 2289 */     return this.service.call("getBreathConfig", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setIdlePostureEnabled(String pChain, Boolean pIsEnabled) throws CallError, InterruptedException {
/* 2300 */     if (this.isAsynchronous) {
/* 2301 */       this.service.call("setIdlePostureEnabled", new Object[] { pChain, pIsEnabled });
/*      */     } else {
/* 2303 */       this.service.call("setIdlePostureEnabled", new Object[] { pChain, pIsEnabled }).get();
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
/*      */   public Boolean getIdlePostureEnabled(String pChain) throws CallError, InterruptedException {
/* 2315 */     return (Boolean)this.service.call("getIdlePostureEnabled", new Object[] { pChain }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getTaskList() throws CallError, InterruptedException {
/* 2324 */     return this.service.call("getTaskList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean areResourcesAvailable(List<String> resourceNames) throws CallError, InterruptedException {
/* 2334 */     return (Boolean)this.service.call("areResourcesAvailable", new Object[] { resourceNames }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean killTask(Integer motionTaskID) throws CallError, InterruptedException {
/* 2344 */     return (Boolean)this.service.call("killTask", new Object[] { motionTaskID }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void killTasksUsingResources(List<String> resourceNames) throws CallError, InterruptedException {
/* 2353 */     if (this.isAsynchronous) {
/* 2354 */       this.service.call("killTasksUsingResources", new Object[] { resourceNames });
/*      */     } else {
/* 2356 */       this.service.call("killTasksUsingResources", new Object[] { resourceNames }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void killWalk() throws CallError, InterruptedException {
/* 2364 */     if (this.isAsynchronous) {
/* 2365 */       this.service.call("killWalk", new Object[0]);
/*      */     } else {
/* 2367 */       this.service.call("killWalk", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void killMove() throws CallError, InterruptedException {
/* 2375 */     if (this.isAsynchronous) {
/* 2376 */       this.service.call("killMove", new Object[0]);
/*      */     } else {
/* 2378 */       this.service.call("killMove", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void killAll() throws CallError, InterruptedException {
/* 2386 */     if (this.isAsynchronous) {
/* 2387 */       this.service.call("killAll", new Object[0]);
/*      */     } else {
/* 2389 */       this.service.call("killAll", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setEnableNotifications(Boolean enable) throws CallError, InterruptedException {
/* 2398 */     if (this.isAsynchronous) {
/* 2399 */       this.service.call("setEnableNotifications", new Object[] { enable });
/*      */     } else {
/* 2401 */       this.service.call("setEnableNotifications", new Object[] { enable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean areNotificationsEnabled() throws CallError, InterruptedException {
/* 2410 */     return (Boolean)this.service.call("areNotificationsEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getGroundCollision() throws CallError, InterruptedException {
/* 2419 */     return this.service.call("_getGroundCollision", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getGroundCollisionForForceContact() throws CallError, InterruptedException {
/* 2428 */     return this.service.call("_getGroundCollisionForForceContact", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getGroundCollisionForFallManager() throws CallError, InterruptedException {
/* 2437 */     return this.service.call("_getGroundCollisionForFallManager", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getGroundPlaneTf() throws CallError, InterruptedException {
/* 2446 */     return (List<Float>)this.service.call("_getGroundPlaneTf", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getNormalForceContact() throws CallError, InterruptedException {
/* 2455 */     return (List<Float>)this.service.call("_getNormalForceContact", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getRealTorsoInWorld() throws CallError, InterruptedException {
/* 2464 */     return (List<Float>)this.service.call("_getRealTorsoInWorld", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getRobotGroundConvexHullDebug() throws CallError, InterruptedException {
/* 2473 */     return this.service.call("_getRobotGroundConvexHullDebug", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getRobotGroundConvexHull() throws CallError, InterruptedException {
/* 2482 */     return this.service.call("_getRobotGroundConvexHull", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Integer> _getJointIsMoving(Boolean useSensors) throws CallError, InterruptedException {
/* 2492 */     return (List<Integer>)this.service.call("_getJointIsMoving", new Object[] { useSensors }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Integer> _getChainIsMoving(Boolean useSensors) throws CallError, InterruptedException {
/* 2502 */     return (List<Integer>)this.service.call("_getChainIsMoving", new Object[] { useSensors }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setAnimationModeEnabled(Boolean pEnable) throws CallError, InterruptedException {
/* 2511 */     if (this.isAsynchronous) {
/* 2512 */       this.service.call("_setAnimationModeEnabled", new Object[] { pEnable });
/*      */     } else {
/* 2514 */       this.service.call("_setAnimationModeEnabled", new Object[] { pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String _getMotionConfig(String pName) throws CallError, InterruptedException {
/* 2524 */     return (String)this.service.call("_getMotionConfig", new Object[] { pName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getSupportPolygon() throws CallError, InterruptedException {
/* 2533 */     return (List<Float>)this.service.call("_getSupportPolygon", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getSupportPolygonCenter() throws CallError, InterruptedException {
/* 2542 */     return (List<Float>)this.service.call("_getSupportPolygonCenter", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getComWorld() throws CallError, InterruptedException {
/* 2551 */     return (List<Float>)this.service.call("_getComWorld", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> _getWorldRotation() throws CallError, InterruptedException {
/* 2560 */     return (List<Float>)this.service.call("_getWorldRotation", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _fall(Float pFallAngle) throws CallError, InterruptedException {
/* 2569 */     if (this.isAsynchronous) {
/* 2570 */       this.service.call("_fall", new Object[] { pFallAngle });
/*      */     } else {
/* 2572 */       this.service.call("_fall", new Object[] { pFallAngle }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _balanceRecovery() throws CallError, InterruptedException {
/* 2580 */     if (this.isAsynchronous) {
/* 2581 */       this.service.call("_balanceRecovery", new Object[0]);
/*      */     } else {
/* 2583 */       this.service.call("_balanceRecovery", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _relaxMotorsWhenSitting() throws CallError, InterruptedException {
/* 2591 */     if (this.isAsynchronous) {
/* 2592 */       this.service.call("_relaxMotorsWhenSitting", new Object[0]);
/*      */     } else {
/* 2594 */       this.service.call("_relaxMotorsWhenSitting", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _relax(String chainName) throws CallError, InterruptedException {
/* 2603 */     if (this.isAsynchronous) {
/* 2604 */       this.service.call("_relax", new Object[] { chainName });
/*      */     } else {
/* 2606 */       this.service.call("_relax", new Object[] { chainName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _resetCartesianUnfeasible() throws CallError, InterruptedException {
/* 2614 */     if (this.isAsynchronous) {
/* 2615 */       this.service.call("_resetCartesianUnfeasible", new Object[0]);
/*      */     } else {
/* 2617 */       this.service.call("_resetCartesianUnfeasible", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setCartesianUnfeasible() throws CallError, InterruptedException {
/* 2625 */     if (this.isAsynchronous) {
/* 2626 */       this.service.call("_setCartesianUnfeasible", new Object[0]);
/*      */     } else {
/* 2628 */       this.service.call("_setCartesianUnfeasible", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getCartesianUnfeasible() throws CallError, InterruptedException {
/* 2637 */     return (Integer)this.service.call("_getCartesianUnfeasible", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _saveWholeBodyDump() throws CallError, InterruptedException {
/* 2645 */     if (this.isAsynchronous) {
/* 2646 */       this.service.call("_saveWholeBodyDump", new Object[0]);
/*      */     } else {
/* 2648 */       this.service.call("_saveWholeBodyDump", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _resetNumJointCommandDiscontinuities() throws CallError, InterruptedException {
/* 2656 */     if (this.isAsynchronous) {
/* 2657 */       this.service.call("_resetNumJointCommandDiscontinuities", new Object[0]);
/*      */     } else {
/* 2659 */       this.service.call("_resetNumJointCommandDiscontinuities", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getNumJointCommandDiscontinuities() throws CallError, InterruptedException {
/* 2668 */     return (Integer)this.service.call("_getNumJointCommandDiscontinuities", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _resetMotionCommandModelToSensors(Object pName) throws CallError, InterruptedException {
/* 2678 */     if (this.isAsynchronous) {
/* 2679 */       this.service.call("_resetMotionCommandModelToSensors", new Object[] { pName });
/*      */     } else {
/* 2681 */       this.service.call("_resetMotionCommandModelToSensors", new Object[] { pName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setSimulationModeEnabled(Boolean pEnable) throws CallError, InterruptedException {
/* 2690 */     if (this.isAsynchronous) {
/* 2691 */       this.service.call("_setSimulationModeEnabled", new Object[] { pEnable });
/*      */     } else {
/* 2693 */       this.service.call("_setSimulationModeEnabled", new Object[] { pEnable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getMotionToDCM() throws CallError, InterruptedException {
/* 2701 */     return this.service.call("_getMotionToDCM", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getBlindZoneOffset(String Name) throws CallError, InterruptedException {
/* 2711 */     return (Float)this.service.call("_getBlindZoneOffset", new Object[] { Name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setBlindZoneOffset(String Name, Float Offset) throws CallError, InterruptedException {
/* 2721 */     if (this.isAsynchronous) {
/* 2722 */       this.service.call("_setBlindZoneOffset", new Object[] { Name, Offset });
/*      */     } else {
/* 2724 */       this.service.call("_setBlindZoneOffset", new Object[] { Name, Offset }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getBlindZoneDistance() throws CallError, InterruptedException {
/* 2733 */     return (Float)this.service.call("_getBlindZoneDistance", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setBlindZoneDistance(Float Distance) throws CallError, InterruptedException {
/* 2742 */     if (this.isAsynchronous) {
/* 2743 */       this.service.call("_setBlindZoneDistance", new Object[] { Distance });
/*      */     } else {
/* 2745 */       this.service.call("_setBlindZoneDistance", new Object[] { Distance }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getBlindZones() throws CallError, InterruptedException {
/* 2754 */     return this.service.call("_getBlindZones", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _getBlindZonesWithNames() throws CallError, InterruptedException {
/* 2763 */     return this.service.call("_getBlindZonesWithNames", new Object[0]).get();
/*      */   }
/*      */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALMotion.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */