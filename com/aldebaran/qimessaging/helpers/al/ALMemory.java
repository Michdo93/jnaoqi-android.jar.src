/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Object;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALMemory
/*     */   extends ALModule
/*     */ {
/*     */   public ALMemory(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertData(String key, String value) throws CallError, InterruptedException {
/*  28 */     if (this.isAsynchronous) {
/*  29 */       this.service.call("insertData", new Object[] { key, value });
/*     */     } else {
/*  31 */       this.service.call("insertData", new Object[] { key, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeData(String key) throws CallError, InterruptedException {
/*  40 */     if (this.isAsynchronous) {
/*  41 */       this.service.call("removeData", new Object[] { key });
/*     */     } else {
/*  43 */       this.service.call("removeData", new Object[] { key }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getSubscribers(String name) throws CallError, InterruptedException {
/*  53 */     return (List<String>)this.service.call("getSubscribers", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeMicroEvent(String name) throws CallError, InterruptedException {
/*  62 */     if (this.isAsynchronous) {
/*  63 */       this.service.call("removeMicroEvent", new Object[] { name });
/*     */     } else {
/*  65 */       this.service.call("removeMicroEvent", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribeToEvent(String name, String callbackModule, String callbackMethod) throws CallError, InterruptedException {
/*  76 */     if (this.isAsynchronous) {
/*  77 */       this.service.call("subscribeToEvent", new Object[] { name, callbackModule, callbackMethod });
/*     */     } else {
/*  79 */       this.service.call("subscribeToEvent", new Object[] { name, callbackModule, callbackMethod }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertData(String key, Integer value) throws CallError, InterruptedException {
/*  89 */     if (this.isAsynchronous) {
/*  90 */       this.service.call("insertData", new Object[] { key, value });
/*     */     } else {
/*  92 */       this.service.call("insertData", new Object[] { key, value }).get();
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
/*     */   public void subscribeToMicroEvent(String name, String callbackModule, String callbackMessage, String callbackMethod) throws CallError, InterruptedException {
/* 104 */     if (this.isAsynchronous) {
/* 105 */       this.service.call("subscribeToMicroEvent", new Object[] { name, callbackModule, callbackMessage, callbackMethod });
/*     */     } else {
/* 107 */       this.service.call("subscribeToMicroEvent", new Object[] { name, callbackModule, callbackMessage, callbackMethod }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterModuleReference(String moduleName) throws CallError, InterruptedException {
/* 116 */     if (this.isAsynchronous) {
/* 117 */       this.service.call("unregisterModuleReference", new Object[] { moduleName });
/*     */     } else {
/* 119 */       this.service.call("unregisterModuleReference", new Object[] { moduleName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _perf() throws CallError, InterruptedException {
/* 127 */     if (this.isAsynchronous) {
/* 128 */       this.service.call("_perf", new Object[0]);
/*     */     } else {
/* 130 */       this.service.call("_perf", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribeToEvent(String name, String callbackModule) throws CallError, InterruptedException {
/* 140 */     if (this.isAsynchronous) {
/* 141 */       this.service.call("unsubscribeToEvent", new Object[] { name, callbackModule });
/*     */     } else {
/* 143 */       this.service.call("unsubscribeToEvent", new Object[] { name, callbackModule }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribeToMicroEvent(String name, String callbackModule) throws CallError, InterruptedException {
/* 153 */     if (this.isAsynchronous) {
/* 154 */       this.service.call("unsubscribeToMicroEvent", new Object[] { name, callbackModule });
/*     */     } else {
/* 156 */       this.service.call("unsubscribeToMicroEvent", new Object[] { name, callbackModule }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertData(String key, Float value) throws CallError, InterruptedException {
/* 166 */     if (this.isAsynchronous) {
/* 167 */       this.service.call("insertData", new Object[] { key, value });
/*     */     } else {
/* 169 */       this.service.call("insertData", new Object[] { key, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _subscribeOnDataSetTimePolicy(String name, String callbackModule, Integer nTimePolicy) throws CallError, InterruptedException {
/* 180 */     if (this.isAsynchronous) {
/* 181 */       this.service.call("_subscribeOnDataSetTimePolicy", new Object[] { name, callbackModule, nTimePolicy });
/*     */     } else {
/* 183 */       this.service.call("_subscribeOnDataSetTimePolicy", new Object[] { name, callbackModule, nTimePolicy }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _subscribeOnDataSetSynchronizeResponse(String name, String callbackModule, Boolean synchronizedResponse) throws CallError, InterruptedException {
/* 194 */     if (this.isAsynchronous) {
/* 195 */       this.service.call("_subscribeOnDataSetSynchronizeResponse", new Object[] { name, callbackModule, synchronizedResponse });
/*     */     } else {
/* 197 */       this.service.call("_subscribeOnDataSetSynchronizeResponse", new Object[] { name, callbackModule, synchronizedResponse }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescription(String name, String description) throws CallError, InterruptedException {
/* 207 */     if (this.isAsynchronous) {
/* 208 */       this.service.call("setDescription", new Object[] { name, description });
/*     */     } else {
/* 210 */       this.service.call("setDescription", new Object[] { name, description }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getDescriptionList(List<String> keylist) throws CallError, InterruptedException {
/* 220 */     return this.service.call("getDescriptionList", new Object[] { keylist }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMapping(String serviceName, String signal, String event) throws CallError, InterruptedException {
/* 231 */     if (this.isAsynchronous) {
/* 232 */       this.service.call("addMapping", new Object[] { serviceName, signal, event });
/*     */     } else {
/* 234 */       this.service.call("addMapping", new Object[] { serviceName, signal, event }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMapping(String serviceName, Map<String, String> signalEvent) throws CallError, InterruptedException {
/* 244 */     if (this.isAsynchronous) {
/* 245 */       this.service.call("addMapping", new Object[] { serviceName, signalEvent });
/*     */     } else {
/* 247 */       this.service.call("addMapping", new Object[] { serviceName, signalEvent }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertData(String key, Object data) throws CallError, InterruptedException {
/* 257 */     if (this.isAsynchronous) {
/* 258 */       this.service.call("insertData", new Object[] { key, data });
/*     */     } else {
/* 260 */       this.service.call("insertData", new Object[] { key, data }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertListData(Object list) throws CallError, InterruptedException {
/* 269 */     if (this.isAsynchronous) {
/* 270 */       this.service.call("insertListData", new Object[] { list });
/*     */     } else {
/* 272 */       this.service.call("insertListData", new Object[] { list }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getType(String key) throws CallError, InterruptedException {
/* 282 */     return (String)this.service.call("getType", new Object[] { key }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void raiseEvent(String name, Object value) throws CallError, InterruptedException {
/* 292 */     if (this.isAsynchronous) {
/* 293 */       this.service.call("raiseEvent", new Object[] { name, value });
/*     */     } else {
/* 295 */       this.service.call("raiseEvent", new Object[] { name, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void raiseMicroEvent(String name, Object value) throws CallError, InterruptedException {
/* 305 */     if (this.isAsynchronous) {
/* 306 */       this.service.call("raiseMicroEvent", new Object[] { name, value });
/*     */     } else {
/* 308 */       this.service.call("raiseMicroEvent", new Object[] { name, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeEvent(String name) throws CallError, InterruptedException {
/* 317 */     if (this.isAsynchronous) {
/* 318 */       this.service.call("removeEvent", new Object[] { name });
/*     */     } else {
/* 320 */       this.service.call("removeEvent", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _insertObject(String name, Object buffer, Integer bufferSize) throws CallError, InterruptedException {
/* 331 */     if (this.isAsynchronous) {
/* 332 */       this.service.call("_insertObject", new Object[] { name, buffer, bufferSize });
/*     */     } else {
/* 334 */       this.service.call("_insertObject", new Object[] { name, buffer, bufferSize }).get();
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
/*     */   public void subscribeToEvent(String name, String callbackModule, String callbackMessage, String callbacMethod) throws CallError, InterruptedException {
/* 346 */     if (this.isAsynchronous) {
/* 347 */       this.service.call("subscribeToEvent", new Object[] { name, callbackModule, callbackMessage, callbacMethod });
/*     */     } else {
/* 349 */       this.service.call("subscribeToEvent", new Object[] { name, callbackModule, callbackMessage, callbacMethod }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 357 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 365 */     if (this.isAsynchronous) {
/* 366 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 368 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 376 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 384 */     if (this.isAsynchronous) {
/* 385 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 387 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 396 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 405 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 414 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 424 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 433 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 444 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 454 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 463 */     if (this.isAsynchronous) {
/* 464 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 466 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 475 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 485 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void declareEvent(String eventName) throws CallError, InterruptedException {
/* 494 */     if (this.isAsynchronous) {
/* 495 */       this.service.call("declareEvent", new Object[] { eventName });
/*     */     } else {
/* 497 */       this.service.call("declareEvent", new Object[] { eventName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void declareEvent(String eventName, String extractorName) throws CallError, InterruptedException {
/* 507 */     if (this.isAsynchronous) {
/* 508 */       this.service.call("declareEvent", new Object[] { eventName, extractorName });
/*     */     } else {
/* 510 */       this.service.call("declareEvent", new Object[] { eventName, extractorName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getData(String key) throws CallError, InterruptedException {
/* 520 */     return this.service.call("getData", new Object[] { key }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getData(String key, Integer deprecatedParameter) throws CallError, InterruptedException {
/* 531 */     return this.service.call("getData", new Object[] { key, deprecatedParameter }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object subscriber(String eventName) throws CallError, InterruptedException {
/* 541 */     return (Object)this.service.call("subscriber", new Object[] { eventName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getTimestamp(String key) throws CallError, InterruptedException {
/* 551 */     return this.service.call("getTimestamp", new Object[] { key }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getEventHistory(String key) throws CallError, InterruptedException {
/* 561 */     return this.service.call("getEventHistory", new Object[] { key }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getDataList(String filter) throws CallError, InterruptedException {
/* 571 */     return (List<String>)this.service.call("getDataList", new Object[] { filter }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getDataListName() throws CallError, InterruptedException {
/* 580 */     return (List<String>)this.service.call("getDataListName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getDataOnChange(String key, Integer deprecatedParameter) throws CallError, InterruptedException {
/* 591 */     return this.service.call("getDataOnChange", new Object[] { key, deprecatedParameter }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getDataPtr(String key) throws CallError, InterruptedException {
/* 601 */     return this.service.call("getDataPtr", new Object[] { key }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 610 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getExtractorEvent(String extractorName) throws CallError, InterruptedException {
/* 620 */     return (List<String>)this.service.call("getExtractorEvent", new Object[] { extractorName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getListData(Object keyList) throws CallError, InterruptedException {
/* 630 */     return this.service.call("getListData", new Object[] { keyList }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMicroEventList() throws CallError, InterruptedException {
/* 639 */     return (List<String>)this.service.call("getMicroEventList", new Object[0]).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALMemory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */