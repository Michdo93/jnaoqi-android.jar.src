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
/*     */ public class ALTelepathe
/*     */   extends ALModule
/*     */ {
/*     */   public ALTelepathe(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void connectNetwork() throws CallError, InterruptedException {
/*  27 */     if (this.isAsynchronous) {
/*  28 */       this.service.call("connectNetwork", new Object[0]);
/*     */     } else {
/*  30 */       this.service.call("connectNetwork", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onConnectivityChanged(String param1, Object param2, String param3) throws CallError, InterruptedException {
/*  41 */     if (this.isAsynchronous) {
/*  42 */       this.service.call("_onConnectivityChanged", new Object[] { param1, param2, param3 });
/*     */     } else {
/*  44 */       this.service.call("_onConnectivityChanged", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void processSoundRemote(Integer nbOfChannels, Integer nbOfSamplesByChannel, Object buffer) throws CallError, InterruptedException {
/*  55 */     if (this.isAsynchronous) {
/*  56 */       this.service.call("processSoundRemote", new Object[] { nbOfChannels, nbOfSamplesByChannel, buffer });
/*     */     } else {
/*  58 */       this.service.call("processSoundRemote", new Object[] { nbOfChannels, nbOfSamplesByChannel, buffer }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableRPC(Boolean enabled) throws CallError, InterruptedException {
/*  67 */     if (this.isAsynchronous) {
/*  68 */       this.service.call("enableRPC", new Object[] { enabled });
/*     */     } else {
/*  70 */       this.service.call("enableRPC", new Object[] { enabled }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRPCEnabled() throws CallError, InterruptedException {
/*  79 */     return (Boolean)this.service.call("isRPCEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void associateUser(String login, String password) throws CallError, InterruptedException {
/*  90 */     if (this.isAsynchronous) {
/*  91 */       this.service.call("associateUser", new Object[] { login, password });
/*     */     } else {
/*  93 */       this.service.call("associateUser", new Object[] { login, password }).get();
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
/*     */   public Object sendRPC(String destination, String module, String method, Object args, Integer timeout) throws CallError, InterruptedException {
/* 108 */     return this.service.call("sendRPC", new Object[] { destination, module, method, args, timeout }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _rpcCallback(String key, Object data, String message) throws CallError, InterruptedException {
/* 119 */     if (this.isAsynchronous) {
/* 120 */       this.service.call("_rpcCallback", new Object[] { key, data, message });
/*     */     } else {
/* 122 */       this.service.call("_rpcCallback", new Object[] { key, data, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startCall(String contact, Boolean audio, Boolean video) throws CallError, InterruptedException {
/* 133 */     if (this.isAsynchronous) {
/* 134 */       this.service.call("startCall", new Object[] { contact, audio, video });
/*     */     } else {
/* 136 */       this.service.call("startCall", new Object[] { contact, audio, video }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopCall() throws CallError, InterruptedException {
/* 144 */     if (this.isAsynchronous) {
/* 145 */       this.service.call("stopCall", new Object[0]);
/*     */     } else {
/* 147 */       this.service.call("stopCall", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isCalling() throws CallError, InterruptedException {
/* 156 */     return (Boolean)this.service.call("isCalling", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dissociateUser() throws CallError, InterruptedException {
/* 164 */     if (this.isAsynchronous) {
/* 165 */       this.service.call("dissociateUser", new Object[0]);
/*     */     } else {
/* 167 */       this.service.call("dissociateUser", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopLocalStreaming() throws CallError, InterruptedException {
/* 175 */     if (this.isAsynchronous) {
/* 176 */       this.service.call("_stopLocalStreaming", new Object[0]);
/*     */     } else {
/* 178 */       this.service.call("_stopLocalStreaming", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disconnectNetwork() throws CallError, InterruptedException {
/* 187 */     if (this.isAsynchronous) {
/* 188 */       this.service.call("disconnectNetwork", new Object[0]);
/*     */     } else {
/* 190 */       this.service.call("disconnectNetwork", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isConnected() throws CallError, InterruptedException {
/* 200 */     return (Boolean)this.service.call("isConnected", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String associatedUser() throws CallError, InterruptedException {
/* 210 */     return (String)this.service.call("associatedUser", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableAutoconnection(Boolean enabled) throws CallError, InterruptedException {
/* 220 */     if (this.isAsynchronous) {
/* 221 */       this.service.call("enableAutoconnection", new Object[] { enabled });
/*     */     } else {
/* 223 */       this.service.call("enableAutoconnection", new Object[] { enabled }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isAutoconnectionEnabled() throws CallError, InterruptedException {
/* 232 */     return (Boolean)this.service.call("isAutoconnectionEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendMessage(String destination, String message) throws CallError, InterruptedException {
/* 242 */     if (this.isAsynchronous) {
/* 243 */       this.service.call("sendMessage", new Object[] { destination, message });
/*     */     } else {
/* 245 */       this.service.call("sendMessage", new Object[] { destination, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _startLocalStreaming() throws CallError, InterruptedException {
/* 253 */     if (this.isAsynchronous) {
/* 254 */       this.service.call("_startLocalStreaming", new Object[0]);
/*     */     } else {
/* 256 */       this.service.call("_startLocalStreaming", new Object[0]).get();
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
/*     */   public Object sendRPC(String destination, String module, String method, Object args) throws CallError, InterruptedException {
/* 270 */     return this.service.call("sendRPC", new Object[] { destination, module, method, args }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 278 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 286 */     if (this.isAsynchronous) {
/* 287 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 289 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 297 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 305 */     if (this.isAsynchronous) {
/* 306 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 308 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 317 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 326 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 335 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 345 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 354 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 365 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 375 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 384 */     if (this.isAsynchronous) {
/* 385 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 387 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 396 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 406 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name, Integer period, Float precision) throws CallError, InterruptedException {
/* 417 */     if (this.isAsynchronous) {
/* 418 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 420 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 429 */     if (this.isAsynchronous) {
/* 430 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 432 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 441 */     if (this.isAsynchronous) {
/* 442 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 444 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 454 */     if (this.isAsynchronous) {
/* 455 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 457 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 467 */     if (this.isAsynchronous) {
/* 468 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 470 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 479 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 488 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 498 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 508 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 517 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 526 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 535 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 544 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDebugMode(Boolean bSetOrUnset) throws CallError, InterruptedException {
/* 553 */     if (this.isAsynchronous) {
/* 554 */       this.service.call("setDebugMode", new Object[] { bSetOrUnset });
/*     */     } else {
/* 556 */       this.service.call("setDebugMode", new Object[] { bSetOrUnset }).get();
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
/*     */   public void processRemote(Integer nbOfChannels, Integer nbOfSamplesByChannel, Object timestamp, Object buffer) throws CallError, InterruptedException {
/* 568 */     if (this.isAsynchronous) {
/* 569 */       this.service.call("processRemote", new Object[] { nbOfChannels, nbOfSamplesByChannel, timestamp, buffer });
/*     */     } else {
/* 571 */       this.service.call("processRemote", new Object[] { nbOfChannels, nbOfSamplesByChannel, timestamp, buffer }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALTelepathe.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */