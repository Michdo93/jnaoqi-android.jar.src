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
/*      */ public class ALDialog
/*      */   extends ALModule
/*      */ {
/*      */   public ALDialog(Session session) {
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
/*      */   
/*      */   public void subscribe(String name, Integer period, Float precision) throws CallError, InterruptedException {
/*  165 */     if (this.isAsynchronous) {
/*  166 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*      */     } else {
/*  168 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void subscribe(String name) throws CallError, InterruptedException {
/*  177 */     if (this.isAsynchronous) {
/*  178 */       this.service.call("subscribe", new Object[] { name });
/*      */     } else {
/*  180 */       this.service.call("subscribe", new Object[] { name }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unsubscribe(String name) throws CallError, InterruptedException {
/*  189 */     if (this.isAsynchronous) {
/*  190 */       this.service.call("unsubscribe", new Object[] { name });
/*      */     } else {
/*  192 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/*  202 */     if (this.isAsynchronous) {
/*  203 */       this.service.call("updatePeriod", new Object[] { name, period });
/*      */     } else {
/*  205 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/*  215 */     if (this.isAsynchronous) {
/*  216 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*      */     } else {
/*  218 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/*  227 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/*  236 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/*  246 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/*  256 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/*  265 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getOutputNames() throws CallError, InterruptedException {
/*  274 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getEventList() throws CallError, InterruptedException {
/*  283 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/*  292 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wordRecognized(String unsuned, Object value, String message) throws CallError, InterruptedException {
/*  303 */     if (this.isAsynchronous) {
/*  304 */       this.service.call("wordRecognized", new Object[] { unsuned, value, message });
/*      */     } else {
/*  306 */       this.service.call("wordRecognized", new Object[] { unsuned, value, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addBlockingEvent(String eventName) throws CallError, InterruptedException {
/*  315 */     if (this.isAsynchronous) {
/*  316 */       this.service.call("addBlockingEvent", new Object[] { eventName });
/*      */     } else {
/*  318 */       this.service.call("addBlockingEvent", new Object[] { eventName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wordsRecognizedCallback(Object grammar, Integer utteranceSize) throws CallError, InterruptedException {
/*  328 */     if (this.isAsynchronous) {
/*  329 */       this.service.call("wordsRecognizedCallback", new Object[] { grammar, utteranceSize });
/*      */     } else {
/*  331 */       this.service.call("wordsRecognizedCallback", new Object[] { grammar, utteranceSize }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean endOfUtteranceCallback() throws CallError, InterruptedException {
/*  340 */     return (Boolean)this.service.call("endOfUtteranceCallback", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void releaseEngine() throws CallError, InterruptedException {
/*  348 */     if (this.isAsynchronous) {
/*  349 */       this.service.call("releaseEngine", new Object[0]);
/*      */     } else {
/*  351 */       this.service.call("releaseEngine", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> controlEngine(String topicName, String tagName) throws CallError, InterruptedException {
/*  362 */     return (List<String>)this.service.call("controlEngine", new Object[] { topicName, tagName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _hasPreference() throws CallError, InterruptedException {
/*  371 */     return (Boolean)this.service.call("_hasPreference", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void eventReceived(String eventName, Object eventValue, String message) throws CallError, InterruptedException {
/*  382 */     if (this.isAsynchronous) {
/*  383 */       this.service.call("eventReceived", new Object[] { eventName, eventValue, message });
/*      */     } else {
/*  385 */       this.service.call("eventReceived", new Object[] { eventName, eventValue, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void statusChanged(String internalCallBackEvent, Object internalCallbackValue, String message) throws CallError, InterruptedException {
/*  396 */     if (this.isAsynchronous) {
/*  397 */       this.service.call("statusChanged", new Object[] { internalCallBackEvent, internalCallbackValue, message });
/*      */     } else {
/*  399 */       this.service.call("statusChanged", new Object[] { internalCallBackEvent, internalCallbackValue, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void gotoTag(String topicName, String tagName) throws CallError, InterruptedException {
/*  409 */     if (this.isAsynchronous) {
/*  410 */       this.service.call("gotoTag", new Object[] { topicName, tagName });
/*      */     } else {
/*  412 */       this.service.call("gotoTag", new Object[] { topicName, tagName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void noPick(String topicName) throws CallError, InterruptedException {
/*  421 */     if (this.isAsynchronous) {
/*  422 */       this.service.call("noPick", new Object[] { topicName });
/*      */     } else {
/*  424 */       this.service.call("noPick", new Object[] { topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void connectionChanged(String internalCallBackEvent, Object internalCallbackValue, String message) throws CallError, InterruptedException {
/*  435 */     if (this.isAsynchronous) {
/*  436 */       this.service.call("connectionChanged", new Object[] { internalCallBackEvent, internalCallbackValue, message });
/*      */     } else {
/*  438 */       this.service.call("connectionChanged", new Object[] { internalCallBackEvent, internalCallbackValue, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void compileAll() throws CallError, InterruptedException {
/*  446 */     if (this.isAsynchronous) {
/*  447 */       this.service.call("compileAll", new Object[0]);
/*      */     } else {
/*  449 */       this.service.call("compileAll", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String loadTopic(String topicPath) throws CallError, InterruptedException {
/*  459 */     return (String)this.service.call("loadTopic", new Object[] { topicPath }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void deactivateTopic(String topicName) throws CallError, InterruptedException {
/*  468 */     if (this.isAsynchronous) {
/*  469 */       this.service.call("deactivateTopic", new Object[] { topicName });
/*      */     } else {
/*  471 */       this.service.call("deactivateTopic", new Object[] { topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void activateTopic(String topicName) throws CallError, InterruptedException {
/*  480 */     if (this.isAsynchronous) {
/*  481 */       this.service.call("activateTopic", new Object[] { topicName });
/*      */     } else {
/*  483 */       this.service.call("activateTopic", new Object[] { topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unloadTopic(String topicName) throws CallError, InterruptedException {
/*  492 */     if (this.isAsynchronous) {
/*  493 */       this.service.call("unloadTopic", new Object[] { topicName });
/*      */     } else {
/*  495 */       this.service.call("unloadTopic", new Object[] { topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void forceOutput() throws CallError, InterruptedException {
/*  503 */     if (this.isAsynchronous) {
/*  504 */       this.service.call("forceOutput", new Object[0]);
/*      */     } else {
/*  506 */       this.service.call("forceOutput", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void forceInput(String input) throws CallError, InterruptedException {
/*  515 */     if (this.isAsynchronous) {
/*  516 */       this.service.call("forceInput", new Object[] { input });
/*      */     } else {
/*  518 */       this.service.call("forceInput", new Object[] { input }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void tell(String input) throws CallError, InterruptedException {
/*  527 */     if (this.isAsynchronous) {
/*  528 */       this.service.call("tell", new Object[] { input });
/*      */     } else {
/*  530 */       this.service.call("tell", new Object[] { input }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setASRConfidenceThreshold(Float threshold) throws CallError, InterruptedException {
/*  539 */     if (this.isAsynchronous) {
/*  540 */       this.service.call("setASRConfidenceThreshold", new Object[] { threshold });
/*      */     } else {
/*  542 */       this.service.call("setASRConfidenceThreshold", new Object[] { threshold }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getASRConfidenceThreshold() throws CallError, InterruptedException {
/*  551 */     return (Float)this.service.call("getASRConfidenceThreshold", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setConfidence(String strategy, Float threshold) throws CallError, InterruptedException {
/*  561 */     if (this.isAsynchronous) {
/*  562 */       this.service.call("_setConfidence", new Object[] { strategy, threshold });
/*      */     } else {
/*  564 */       this.service.call("_setConfidence", new Object[] { strategy, threshold }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float _getConfidence(String strategy) throws CallError, InterruptedException {
/*  574 */     return (Float)this.service.call("_getConfidence", new Object[] { strategy }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableStrategy(String strategy) throws CallError, InterruptedException {
/*  583 */     if (this.isAsynchronous) {
/*  584 */       this.service.call("_enableStrategy", new Object[] { strategy });
/*      */     } else {
/*  586 */       this.service.call("_enableStrategy", new Object[] { strategy }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void openSession(Integer id) throws CallError, InterruptedException {
/*  595 */     if (this.isAsynchronous) {
/*  596 */       this.service.call("openSession", new Object[] { id });
/*      */     } else {
/*  598 */       this.service.call("openSession", new Object[] { id }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void closeSession() throws CallError, InterruptedException {
/*  606 */     if (this.isAsynchronous) {
/*  607 */       this.service.call("closeSession", new Object[0]);
/*      */     } else {
/*  609 */       this.service.call("closeSession", new Object[0]).get();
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
/*      */   public void _generateBNF(String name, String topic, String language, String destination) throws CallError, InterruptedException {
/*  621 */     if (this.isAsynchronous) {
/*  622 */       this.service.call("_generateBNF", new Object[] { name, topic, language, destination });
/*      */     } else {
/*  624 */       this.service.call("_generateBNF", new Object[] { name, topic, language, destination }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDelay(String eventName, Integer Delay) throws CallError, InterruptedException {
/*  634 */     if (this.isAsynchronous) {
/*  635 */       this.service.call("setDelay", new Object[] { eventName, Delay });
/*      */     } else {
/*  637 */       this.service.call("setDelay", new Object[] { eventName, Delay }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNumberOfScopes(Integer numberOfScope) throws CallError, InterruptedException {
/*  646 */     if (this.isAsynchronous) {
/*  647 */       this.service.call("setNumberOfScopes", new Object[] { numberOfScope });
/*      */     } else {
/*  649 */       this.service.call("setNumberOfScopes", new Object[] { numberOfScope }).get();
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
/*      */   public void setConcept(String conceptName, String language, List<String> content) throws CallError, InterruptedException {
/*  661 */     if (this.isAsynchronous) {
/*  662 */       this.service.call("setConcept", new Object[] { conceptName, language, content });
/*      */     } else {
/*  664 */       this.service.call("setConcept", new Object[] { conceptName, language, content }).get();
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
/*      */   public void setConcept(String conceptName, String language, List<String> content, Boolean store) throws CallError, InterruptedException {
/*  676 */     if (this.isAsynchronous) {
/*  677 */       this.service.call("setConcept", new Object[] { conceptName, language, content, store });
/*      */     } else {
/*  679 */       this.service.call("setConcept", new Object[] { conceptName, language, content, store }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void resetKnowledge() throws CallError, InterruptedException {
/*  687 */     if (this.isAsynchronous) {
/*  688 */       this.service.call("resetKnowledge", new Object[0]);
/*      */     } else {
/*  690 */       this.service.call("resetKnowledge", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setConceptKeepInCache(String conceptName, String language, List<String> content) throws CallError, InterruptedException {
/*  701 */     if (this.isAsynchronous) {
/*  702 */       this.service.call("setConceptKeepInCache", new Object[] { conceptName, language, content });
/*      */     } else {
/*  704 */       this.service.call("setConceptKeepInCache", new Object[] { conceptName, language, content }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPushMode(Integer pushMode) throws CallError, InterruptedException {
/*  713 */     if (this.isAsynchronous) {
/*  714 */       this.service.call("setPushMode", new Object[] { pushMode });
/*      */     } else {
/*  716 */       this.service.call("setPushMode", new Object[] { pushMode }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void enableTriggerSentences(Boolean enableTriggerSentences) throws CallError, InterruptedException {
/*  725 */     if (this.isAsynchronous) {
/*  726 */       this.service.call("enableTriggerSentences", new Object[] { enableTriggerSentences });
/*      */     } else {
/*  728 */       this.service.call("enableTriggerSentences", new Object[] { enableTriggerSentences }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void enableCategory(Boolean enableCategory) throws CallError, InterruptedException {
/*  737 */     if (this.isAsynchronous) {
/*  738 */       this.service.call("enableCategory", new Object[] { enableCategory });
/*      */     } else {
/*  740 */       this.service.call("enableCategory", new Object[] { enableCategory }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void startPush() throws CallError, InterruptedException {
/*  748 */     if (this.isAsynchronous) {
/*  749 */       this.service.call("startPush", new Object[0]);
/*      */     } else {
/*  751 */       this.service.call("startPush", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stopPush() throws CallError, InterruptedException {
/*  759 */     if (this.isAsynchronous) {
/*  760 */       this.service.call("stopPush", new Object[0]);
/*      */     } else {
/*  762 */       this.service.call("stopPush", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAnimatedSpeechConfiguration(Object animatedSpeechConfiguration) throws CallError, InterruptedException {
/*  771 */     if (this.isAsynchronous) {
/*  772 */       this.service.call("setAnimatedSpeechConfiguration", new Object[] { animatedSpeechConfiguration });
/*      */     } else {
/*  774 */       this.service.call("setAnimatedSpeechConfiguration", new Object[] { animatedSpeechConfiguration }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void applicationBlackList(List<String> applicationList) throws CallError, InterruptedException {
/*  783 */     if (this.isAsynchronous) {
/*  784 */       this.service.call("applicationBlackList", new Object[] { applicationList });
/*      */     } else {
/*  786 */       this.service.call("applicationBlackList", new Object[] { applicationList }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isContentNeedsUpdate() throws CallError, InterruptedException {
/*  795 */     return (Boolean)this.service.call("isContentNeedsUpdate", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String _addDialogFromTopicBox(String topicPathName, String includeDirectory) throws CallError, InterruptedException {
/*  806 */     return (String)this.service.call("_addDialogFromTopicBox", new Object[] { topicPathName, includeDirectory }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _cleanEventStack() throws CallError, InterruptedException {
/*  814 */     if (this.isAsynchronous) {
/*  815 */       this.service.call("_cleanEventStack", new Object[0]);
/*      */     } else {
/*  817 */       this.service.call("_cleanEventStack", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _updateAIClient(String libraryPath) throws CallError, InterruptedException {
/*  826 */     if (this.isAsynchronous) {
/*  827 */       this.service.call("_updateAIClient", new Object[] { libraryPath });
/*      */     } else {
/*  829 */       this.service.call("_updateAIClient", new Object[] { libraryPath }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _addTopicsInGroup(String groupName, List<String> topicNameList) throws CallError, InterruptedException {
/*  839 */     if (this.isAsynchronous) {
/*  840 */       this.service.call("_addTopicsInGroup", new Object[] { groupName, topicNameList });
/*      */     } else {
/*  842 */       this.service.call("_addTopicsInGroup", new Object[] { groupName, topicNameList }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _activateGroup(String groupName) throws CallError, InterruptedException {
/*  851 */     if (this.isAsynchronous) {
/*  852 */       this.service.call("_activateGroup", new Object[] { groupName });
/*      */     } else {
/*  854 */       this.service.call("_activateGroup", new Object[] { groupName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _deactivateGroup(String groupName) throws CallError, InterruptedException {
/*  863 */     if (this.isAsynchronous) {
/*  864 */       this.service.call("_deactivateGroup", new Object[] { groupName });
/*      */     } else {
/*  866 */       this.service.call("_deactivateGroup", new Object[] { groupName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _suggestNextTopic(String topicName, Integer suggestionValidity) throws CallError, InterruptedException {
/*  876 */     if (this.isAsynchronous) {
/*  877 */       this.service.call("_suggestNextTopic", new Object[] { topicName, suggestionValidity });
/*      */     } else {
/*  879 */       this.service.call("_suggestNextTopic", new Object[] { topicName, suggestionValidity }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _suggestUserNextTopic(String topicName, Integer suggestionValidity, Integer userID) throws CallError, InterruptedException {
/*  890 */     if (this.isAsynchronous) {
/*  891 */       this.service.call("_suggestUserNextTopic", new Object[] { topicName, suggestionValidity, userID });
/*      */     } else {
/*  893 */       this.service.call("_suggestUserNextTopic", new Object[] { topicName, suggestionValidity, userID }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _suggestNextTopicNoPause(String topicName, Integer suggestionValidity) throws CallError, InterruptedException {
/*  903 */     if (this.isAsynchronous) {
/*  904 */       this.service.call("_suggestNextTopicNoPause", new Object[] { topicName, suggestionValidity });
/*      */     } else {
/*  906 */       this.service.call("_suggestNextTopicNoPause", new Object[] { topicName, suggestionValidity }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _preloadMain() throws CallError, InterruptedException {
/*  914 */     if (this.isAsynchronous) {
/*  915 */       this.service.call("_preloadMain", new Object[0]);
/*      */     } else {
/*  917 */       this.service.call("_preloadMain", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _mainLanguage(String languageName) throws CallError, InterruptedException {
/*  926 */     if (this.isAsynchronous) {
/*  927 */       this.service.call("_mainLanguage", new Object[] { languageName });
/*      */     } else {
/*  929 */       this.service.call("_mainLanguage", new Object[] { languageName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _runMainNoActivation() throws CallError, InterruptedException {
/*  937 */     if (this.isAsynchronous) {
/*  938 */       this.service.call("_runMainNoActivation", new Object[0]);
/*      */     } else {
/*  940 */       this.service.call("_runMainNoActivation", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _runMain() throws CallError, InterruptedException {
/*  948 */     if (this.isAsynchronous) {
/*  949 */       this.service.call("_runMain", new Object[0]);
/*      */     } else {
/*  951 */       this.service.call("_runMain", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _startDialog(String engagementMode) throws CallError, InterruptedException {
/*  960 */     if (this.isAsynchronous) {
/*  961 */       this.service.call("_startDialog", new Object[] { engagementMode });
/*      */     } else {
/*  963 */       this.service.call("_startDialog", new Object[] { engagementMode }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setEngagementMode(String engagementMode) throws CallError, InterruptedException {
/*  972 */     if (this.isAsynchronous) {
/*  973 */       this.service.call("_setEngagementMode", new Object[] { engagementMode });
/*      */     } else {
/*  975 */       this.service.call("_setEngagementMode", new Object[] { engagementMode }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void pause() throws CallError, InterruptedException {
/*  983 */     if (this.isAsynchronous) {
/*  984 */       this.service.call("pause", new Object[0]);
/*      */     } else {
/*  986 */       this.service.call("pause", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void endPause() throws CallError, InterruptedException {
/*  994 */     if (this.isAsynchronous) {
/*  995 */       this.service.call("endPause", new Object[0]);
/*      */     } else {
/*  997 */       this.service.call("endPause", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void runDialog() throws CallError, InterruptedException {
/* 1005 */     if (this.isAsynchronous) {
/* 1006 */       this.service.call("runDialog", new Object[0]);
/*      */     } else {
/* 1008 */       this.service.call("runDialog", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _resetPreload() throws CallError, InterruptedException {
/* 1016 */     if (this.isAsynchronous) {
/* 1017 */       this.service.call("_resetPreload", new Object[0]);
/*      */     } else {
/* 1019 */       this.service.call("_resetPreload", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _stopMain() throws CallError, InterruptedException {
/* 1027 */     if (this.isAsynchronous) {
/* 1028 */       this.service.call("_stopMain", new Object[0]);
/*      */     } else {
/* 1030 */       this.service.call("_stopMain", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stopDialog() throws CallError, InterruptedException {
/* 1038 */     if (this.isAsynchronous) {
/* 1039 */       this.service.call("stopDialog", new Object[0]);
/*      */     } else {
/* 1041 */       this.service.call("stopDialog", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _loadStrategyConfiguration(String strategyFile) throws CallError, InterruptedException {
/* 1050 */     if (this.isAsynchronous) {
/* 1051 */       this.service.call("_loadStrategyConfiguration", new Object[] { strategyFile });
/*      */     } else {
/* 1053 */       this.service.call("_loadStrategyConfiguration", new Object[] { strategyFile }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVariablePath(String topic, String event, String path) throws CallError, InterruptedException {
/* 1064 */     if (this.isAsynchronous) {
/* 1065 */       this.service.call("setVariablePath", new Object[] { topic, event, path });
/*      */     } else {
/* 1067 */       this.service.call("setVariablePath", new Object[] { topic, event, path }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLanguage(String Language) throws CallError, InterruptedException {
/* 1076 */     if (this.isAsynchronous) {
/* 1077 */       this.service.call("setLanguage", new Object[] { Language });
/*      */     } else {
/* 1079 */       this.service.call("setLanguage", new Object[] { Language }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void startUpdate(String variableName, Object variableValue, String message) throws CallError, InterruptedException {
/* 1090 */     if (this.isAsynchronous) {
/* 1091 */       this.service.call("startUpdate", new Object[] { variableName, variableValue, message });
/*      */     } else {
/* 1093 */       this.service.call("startUpdate", new Object[] { variableName, variableValue, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void startApp(String variableName, Object variableValue, String message) throws CallError, InterruptedException {
/* 1104 */     if (this.isAsynchronous) {
/* 1105 */       this.service.call("startApp", new Object[] { variableName, variableValue, message });
/*      */     } else {
/* 1107 */       this.service.call("startApp", new Object[] { variableName, variableValue, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void packageInstalled(String variableName, Object variableValue, String message) throws CallError, InterruptedException {
/* 1118 */     if (this.isAsynchronous) {
/* 1119 */       this.service.call("packageInstalled", new Object[] { variableName, variableValue, message });
/*      */     } else {
/* 1121 */       this.service.call("packageInstalled", new Object[] { variableName, variableValue, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void compilationFinished(String variableName, Object variableValue, String message) throws CallError, InterruptedException {
/* 1132 */     if (this.isAsynchronous) {
/* 1133 */       this.service.call("compilationFinished", new Object[] { variableName, variableValue, message });
/*      */     } else {
/* 1135 */       this.service.call("compilationFinished", new Object[] { variableName, variableValue, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFocus(String topicName) throws CallError, InterruptedException {
/* 1144 */     if (this.isAsynchronous) {
/* 1145 */       this.service.call("setFocus", new Object[] { topicName });
/*      */     } else {
/* 1147 */       this.service.call("setFocus", new Object[] { topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getFocus() throws CallError, InterruptedException {
/* 1156 */     return (String)this.service.call("getFocus", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void gotoTopic(String topicName) throws CallError, InterruptedException {
/* 1165 */     if (this.isAsynchronous) {
/* 1166 */       this.service.call("gotoTopic", new Object[] { topicName });
/*      */     } else {
/* 1168 */       this.service.call("gotoTopic", new Object[] { topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableOneBNFActivated(Boolean enableFullBNF) throws CallError, InterruptedException {
/* 1177 */     if (this.isAsynchronous) {
/* 1178 */       this.service.call("_enableOneBNFActivated", new Object[] { enableFullBNF });
/*      */     } else {
/* 1180 */       this.service.call("_enableOneBNFActivated", new Object[] { enableFullBNF }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableAISystem(Boolean enableAISystem) throws CallError, InterruptedException {
/* 1189 */     if (this.isAsynchronous) {
/* 1190 */       this.service.call("_enableAISystem", new Object[] { enableAISystem });
/*      */     } else {
/* 1192 */       this.service.call("_enableAISystem", new Object[] { enableAISystem }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableStrategySwitch(Boolean enableSwitch) throws CallError, InterruptedException {
/* 1201 */     if (this.isAsynchronous) {
/* 1202 */       this.service.call("_enableStrategySwitch", new Object[] { enableSwitch });
/*      */     } else {
/* 1204 */       this.service.call("_enableStrategySwitch", new Object[] { enableSwitch }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _loadPrecompiledFile(String filepath, String bundleName, String language) throws CallError, InterruptedException {
/* 1215 */     if (this.isAsynchronous) {
/* 1216 */       this.service.call("_loadPrecompiledFile", new Object[] { filepath, bundleName, language });
/*      */     } else {
/* 1218 */       this.service.call("_loadPrecompiledFile", new Object[] { filepath, bundleName, language }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _loadSLM(String SLMFile, String language) throws CallError, InterruptedException {
/* 1228 */     if (this.isAsynchronous) {
/* 1229 */       this.service.call("_loadSLM", new Object[] { SLMFile, language });
/*      */     } else {
/* 1231 */       this.service.call("_loadSLM", new Object[] { SLMFile, language }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getLoadedTopics(String language) throws CallError, InterruptedException {
/* 1241 */     return (List<String>)this.service.call("getLoadedTopics", new Object[] { language }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getAllLoadedTopics() throws CallError, InterruptedException {
/* 1250 */     return (List<String>)this.service.call("getAllLoadedTopics", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getActivatedTopics() throws CallError, InterruptedException {
/* 1259 */     return (List<String>)this.service.call("getActivatedTopics", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setBehaviorEvent(String Event) throws CallError, InterruptedException {
/* 1268 */     if (this.isAsynchronous) {
/* 1269 */       this.service.call("_setBehaviorEvent", new Object[] { Event });
/*      */     } else {
/* 1271 */       this.service.call("_setBehaviorEvent", new Object[] { Event }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _fastModelActivation(Boolean enable) throws CallError, InterruptedException {
/* 1280 */     if (this.isAsynchronous) {
/* 1281 */       this.service.call("_fastModelActivation", new Object[] { enable });
/*      */     } else {
/* 1283 */       this.service.call("_fastModelActivation", new Object[] { enable }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _byPassFastApproximateMatching(Boolean fastApproximative) throws CallError, InterruptedException {
/* 1292 */     if (this.isAsynchronous) {
/* 1293 */       this.service.call("_byPassFastApproximateMatching", new Object[] { fastApproximative });
/*      */     } else {
/* 1295 */       this.service.call("_byPassFastApproximateMatching", new Object[] { fastApproximative }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void activateTag(String tagName, String topicName) throws CallError, InterruptedException {
/* 1305 */     if (this.isAsynchronous) {
/* 1306 */       this.service.call("activateTag", new Object[] { tagName, topicName });
/*      */     } else {
/* 1308 */       this.service.call("activateTag", new Object[] { tagName, topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void deactivateTag(String tagName, String topicName) throws CallError, InterruptedException {
/* 1318 */     if (this.isAsynchronous) {
/* 1319 */       this.service.call("deactivateTag", new Object[] { tagName, topicName });
/*      */     } else {
/* 1321 */       this.service.call("deactivateTag", new Object[] { tagName, topicName }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String _fallback(String Question, String Language) throws CallError, InterruptedException {
/* 1331 */     return (String)this.service.call("_fallback", new Object[] { Question, Language }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void resetAll() throws CallError, InterruptedException {
/* 1339 */     if (this.isAsynchronous) {
/* 1340 */       this.service.call("resetAll", new Object[0]);
/*      */     } else {
/* 1342 */       this.service.call("resetAll", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void insertUserData(String variableName, String variableValue, Integer UserID) throws CallError, InterruptedException {
/* 1353 */     if (this.isAsynchronous) {
/* 1354 */       this.service.call("insertUserData", new Object[] { variableName, variableValue, UserID });
/*      */     } else {
/* 1356 */       this.service.call("insertUserData", new Object[] { variableName, variableValue, UserID }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUserData(String variableName, Integer UserID) throws CallError, InterruptedException {
/* 1367 */     return (String)this.service.call("getUserData", new Object[] { variableName, UserID }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getUserDataList(Integer UserID) throws CallError, InterruptedException {
/* 1377 */     return (List<String>)this.service.call("getUserDataList", new Object[] { UserID }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Integer> getUserList() throws CallError, InterruptedException {
/* 1386 */     return (List<Integer>)this.service.call("getUserList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeUserData(Integer UserID) throws CallError, InterruptedException {
/* 1395 */     if (this.isAsynchronous) {
/* 1396 */       this.service.call("removeUserData", new Object[] { UserID });
/*      */     } else {
/* 1398 */       this.service.call("removeUserData", new Object[] { UserID }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearConcepts() throws CallError, InterruptedException {
/* 1406 */     if (this.isAsynchronous) {
/* 1407 */       this.service.call("clearConcepts", new Object[0]);
/*      */     } else {
/* 1409 */       this.service.call("clearConcepts", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void enableSendingLogToCloud(Boolean EnableLog) throws CallError, InterruptedException {
/* 1418 */     if (this.isAsynchronous) {
/* 1419 */       this.service.call("enableSendingLogToCloud", new Object[] { EnableLog });
/*      */     } else {
/* 1421 */       this.service.call("enableSendingLogToCloud", new Object[] { EnableLog }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _encryptLog(Boolean EnableLog) throws CallError, InterruptedException {
/* 1430 */     if (this.isAsynchronous) {
/* 1431 */       this.service.call("_encryptLog", new Object[] { EnableLog });
/*      */     } else {
/* 1433 */       this.service.call("_encryptLog", new Object[] { EnableLog }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isSendingLogToCloud() throws CallError, InterruptedException {
/* 1442 */     return (Boolean)this.service.call("isSendingLogToCloud", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _isEncryptingLog() throws CallError, InterruptedException {
/* 1451 */     return (Boolean)this.service.call("_isEncryptingLog", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void enableLogAudio(Boolean param1) throws CallError, InterruptedException {
/* 1459 */     if (this.isAsynchronous) {
/* 1460 */       this.service.call("enableLogAudio", new Object[] { param1 });
/*      */     } else {
/* 1462 */       this.service.call("enableLogAudio", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setDeletionCost(Float MatchingDeletionCost) throws CallError, InterruptedException {
/* 1471 */     if (this.isAsynchronous) {
/* 1472 */       this.service.call("_setDeletionCost", new Object[] { MatchingDeletionCost });
/*      */     } else {
/* 1474 */       this.service.call("_setDeletionCost", new Object[] { MatchingDeletionCost }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setInsertionCost(Float MatchingInsertCost) throws CallError, InterruptedException {
/* 1483 */     if (this.isAsynchronous) {
/* 1484 */       this.service.call("_setInsertionCost", new Object[] { MatchingInsertCost });
/*      */     } else {
/* 1486 */       this.service.call("_setInsertionCost", new Object[] { MatchingInsertCost }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setSubstitutionCost(Float MatchingSubstitutionCost) throws CallError, InterruptedException {
/* 1495 */     if (this.isAsynchronous) {
/* 1496 */       this.service.call("_setSubstitutionCost", new Object[] { MatchingSubstitutionCost });
/*      */     } else {
/* 1498 */       this.service.call("_setSubstitutionCost", new Object[] { MatchingSubstitutionCost }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setStarCost(Float MatchingStarCost) throws CallError, InterruptedException {
/* 1507 */     if (this.isAsynchronous) {
/* 1508 */       this.service.call("_setStarCost", new Object[] { MatchingStarCost });
/*      */     } else {
/* 1510 */       this.service.call("_setStarCost", new Object[] { MatchingStarCost }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setApproximateMatchingThreshold(Float MatchingThreshold) throws CallError, InterruptedException {
/* 1519 */     if (this.isAsynchronous) {
/* 1520 */       this.service.call("_setApproximateMatchingThreshold", new Object[] { MatchingThreshold });
/*      */     } else {
/* 1522 */       this.service.call("_setApproximateMatchingThreshold", new Object[] { MatchingThreshold }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _useAcrobaticMatching(Boolean EnableAccrobatic) throws CallError, InterruptedException {
/* 1531 */     if (this.isAsynchronous) {
/* 1532 */       this.service.call("_useAcrobaticMatching", new Object[] { EnableAccrobatic });
/*      */     } else {
/* 1534 */       this.service.call("_useAcrobaticMatching", new Object[] { EnableAccrobatic }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableStatisticalMatching(Boolean EnableSemantic) throws CallError, InterruptedException {
/* 1543 */     if (this.isAsynchronous) {
/* 1544 */       this.service.call("_enableStatisticalMatching", new Object[] { EnableSemantic });
/*      */     } else {
/* 1546 */       this.service.call("_enableStatisticalMatching", new Object[] { EnableSemantic }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enablePhoneticMatching(Boolean EnablePhonetic) throws CallError, InterruptedException {
/* 1555 */     if (this.isAsynchronous) {
/* 1556 */       this.service.call("_enablePhoneticMatching", new Object[] { EnablePhonetic });
/*      */     } else {
/* 1558 */       this.service.call("_enablePhoneticMatching", new Object[] { EnablePhonetic }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setSemanticModel(String semanticPath, String param1) throws CallError, InterruptedException {
/* 1567 */     if (this.isAsynchronous) {
/* 1568 */       this.service.call("_setSemanticModel", new Object[] { semanticPath, param1 });
/*      */     } else {
/* 1570 */       this.service.call("_setSemanticModel", new Object[] { semanticPath, param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _isOnePassEnabled() throws CallError, InterruptedException {
/* 1579 */     return (Boolean)this.service.call("_isOnePassEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setSLMUpperThreshold(Float SLMUpper) throws CallError, InterruptedException {
/* 1588 */     if (this.isAsynchronous) {
/* 1589 */       this.service.call("_setSLMUpperThreshold", new Object[] { SLMUpper });
/*      */     } else {
/* 1591 */       this.service.call("_setSLMUpperThreshold", new Object[] { SLMUpper }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _enableSerialization(Boolean enableSerialization) throws CallError, InterruptedException {
/* 1600 */     if (this.isAsynchronous) {
/* 1601 */       this.service.call("_enableSerialization", new Object[] { enableSerialization });
/*      */     } else {
/* 1603 */       this.service.call("_enableSerialization", new Object[] { enableSerialization }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void deleteSerializationFiles() throws CallError, InterruptedException {
/* 1611 */     if (this.isAsynchronous) {
/* 1612 */       this.service.call("deleteSerializationFiles", new Object[0]);
/*      */     } else {
/* 1614 */       this.service.call("deleteSerializationFiles", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _copyInputConcepts(Boolean copyInput) throws CallError, InterruptedException {
/* 1623 */     if (this.isAsynchronous) {
/* 1624 */       this.service.call("_copyInputConcepts", new Object[] { copyInput });
/*      */     } else {
/* 1626 */       this.service.call("_copyInputConcepts", new Object[] { copyInput }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _copyOutputConcepts(Boolean copyOutput) throws CallError, InterruptedException {
/* 1635 */     if (this.isAsynchronous) {
/* 1636 */       this.service.call("_copyOutputConcepts", new Object[] { copyOutput });
/*      */     } else {
/* 1638 */       this.service.call("_copyOutputConcepts", new Object[] { copyOutput }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void generateSentences(String destination, String topic, String language) throws CallError, InterruptedException {
/* 1649 */     if (this.isAsynchronous) {
/* 1650 */       this.service.call("generateSentences", new Object[] { destination, topic, language });
/*      */     } else {
/* 1652 */       this.service.call("generateSentences", new Object[] { destination, topic, language }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setLengthForAfterStarOptimization(Integer length) throws CallError, InterruptedException {
/* 1661 */     if (this.isAsynchronous) {
/* 1662 */       this.service.call("_setLengthForAfterStarOptimization", new Object[] { length });
/*      */     } else {
/* 1664 */       this.service.call("_setLengthForAfterStarOptimization", new Object[] { length }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setLengthForBeforeStarOptimization(Integer length) throws CallError, InterruptedException {
/* 1673 */     if (this.isAsynchronous) {
/* 1674 */       this.service.call("_setLengthForBeforeStarOptimization", new Object[] { length });
/*      */     } else {
/* 1676 */       this.service.call("_setLengthForBeforeStarOptimization", new Object[] { length }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _onUserSessionFocused(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 1687 */     if (this.isAsynchronous) {
/* 1688 */       this.service.call("_onUserSessionFocused", new Object[] { param1, param2, param3 });
/*      */     } else {
/* 1690 */       this.service.call("_onUserSessionFocused", new Object[] { param1, param2, param3 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object _us_getUserData(String param1, String param2, String param3) throws CallError, InterruptedException {
/* 1701 */     return this.service.call("_us_getUserData", new Object[] { param1, param2, param3 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void _setUserSessionObeyed(Boolean is_obeyed) throws CallError, InterruptedException {
/* 1710 */     if (this.isAsynchronous) {
/* 1711 */       this.service.call("_setUserSessionObeyed", new Object[] { is_obeyed });
/*      */     } else {
/* 1713 */       this.service.call("_setUserSessionObeyed", new Object[] { is_obeyed }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean _isUserSessionObeyed() throws CallError, InterruptedException {
/* 1722 */     return (Boolean)this.service.call("_isUserSessionObeyed", new Object[0]).get();
/*      */   }
/*      */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALDialog.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */