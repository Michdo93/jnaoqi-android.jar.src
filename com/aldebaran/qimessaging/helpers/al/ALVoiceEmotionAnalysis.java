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
/*     */ public class ALVoiceEmotionAnalysis
/*     */   extends ALModule
/*     */ {
/*     */   public ALVoiceEmotionAnalysis(Session session) {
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
/*     */   
/*     */   public void subscribe(String name, Integer period, Float precision) throws CallError, InterruptedException {
/* 165 */     if (this.isAsynchronous) {
/* 166 */       this.service.call("subscribe", new Object[] { name, period, precision });
/*     */     } else {
/* 168 */       this.service.call("subscribe", new Object[] { name, period, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String name) throws CallError, InterruptedException {
/* 177 */     if (this.isAsynchronous) {
/* 178 */       this.service.call("subscribe", new Object[] { name });
/*     */     } else {
/* 180 */       this.service.call("subscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String name) throws CallError, InterruptedException {
/* 189 */     if (this.isAsynchronous) {
/* 190 */       this.service.call("unsubscribe", new Object[] { name });
/*     */     } else {
/* 192 */       this.service.call("unsubscribe", new Object[] { name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePeriod(String name, Integer period) throws CallError, InterruptedException {
/* 202 */     if (this.isAsynchronous) {
/* 203 */       this.service.call("updatePeriod", new Object[] { name, period });
/*     */     } else {
/* 205 */       this.service.call("updatePeriod", new Object[] { name, period }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePrecision(String name, Float precision) throws CallError, InterruptedException {
/* 215 */     if (this.isAsynchronous) {
/* 216 */       this.service.call("updatePrecision", new Object[] { name, precision });
/*     */     } else {
/* 218 */       this.service.call("updatePrecision", new Object[] { name, precision }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCurrentPeriod() throws CallError, InterruptedException {
/* 227 */     return (Integer)this.service.call("getCurrentPeriod", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPrecision() throws CallError, InterruptedException {
/* 236 */     return (Float)this.service.call("getCurrentPrecision", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMyPeriod(String name) throws CallError, InterruptedException {
/* 246 */     return (Integer)this.service.call("getMyPeriod", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMyPrecision(String name) throws CallError, InterruptedException {
/* 256 */     return (Float)this.service.call("getMyPrecision", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getSubscribersInfo() throws CallError, InterruptedException {
/* 265 */     return this.service.call("getSubscribersInfo", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getOutputNames() throws CallError, InterruptedException {
/* 274 */     return (List<String>)this.service.call("getOutputNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getEventList() throws CallError, InterruptedException {
/* 283 */     return (List<String>)this.service.call("getEventList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMemoryKeyList() throws CallError, InterruptedException {
/* 292 */     return (List<String>)this.service.call("getMemoryKeyList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _onSpeechDetected(String key, Object value) throws CallError, InterruptedException {
/* 302 */     if (this.isAsynchronous) {
/* 303 */       this.service.call("_onSpeechDetected", new Object[] { key, value });
/*     */     } else {
/* 305 */       this.service.call("_onSpeechDetected", new Object[] { key, value }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String parameter, Object value) throws CallError, InterruptedException {
/* 315 */     if (this.isAsynchronous) {
/* 316 */       this.service.call("setParameter", new Object[] { parameter, value });
/*     */     } else {
/* 318 */       this.service.call("setParameter", new Object[] { parameter, value }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALVoiceEmotionAnalysis.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */