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
/*     */ public class ALBattery
/*     */   extends ALModule
/*     */ {
/*     */   public ALBattery(Session session) {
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
/*     */   public void enablePowerMonitoring(Boolean Enable) throws CallError, InterruptedException {
/* 163 */     if (this.isAsynchronous) {
/* 164 */       this.service.call("enablePowerMonitoring", new Object[] { Enable });
/*     */     } else {
/* 166 */       this.service.call("enablePowerMonitoring", new Object[] { Enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getBatteryCharge() throws CallError, InterruptedException {
/* 175 */     return (Integer)this.service.call("getBatteryCharge", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setFirstWarningPercent(Integer Percent) throws CallError, InterruptedException {
/* 184 */     if (this.isAsynchronous) {
/* 185 */       this.service.call("_setFirstWarningPercent", new Object[] { Percent });
/*     */     } else {
/* 187 */       this.service.call("_setFirstWarningPercent", new Object[] { Percent }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setWarningPercent(Integer Percent) throws CallError, InterruptedException {
/* 196 */     if (this.isAsynchronous) {
/* 197 */       this.service.call("_setWarningPercent", new Object[] { Percent });
/*     */     } else {
/* 199 */       this.service.call("_setWarningPercent", new Object[] { Percent }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setLastWarningPercent(Integer Percent) throws CallError, InterruptedException {
/* 208 */     if (this.isAsynchronous) {
/* 209 */       this.service.call("_setLastWarningPercent", new Object[] { Percent });
/*     */     } else {
/* 211 */       this.service.call("_setLastWarningPercent", new Object[] { Percent }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _hasBattery() throws CallError, InterruptedException {
/* 220 */     return (Boolean)this.service.call("_hasBattery", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getBatteryMode() throws CallError, InterruptedException {
/* 229 */     return (Integer)this.service.call("_getBatteryMode", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getFullyChargedThreshold() throws CallError, InterruptedException {
/* 238 */     return (Integer)this.service.call("_getFullyChargedThreshold", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setFullyChargedThreshold(Integer threshold) throws CallError, InterruptedException {
/* 247 */     if (this.isAsynchronous) {
/* 248 */       this.service.call("_setFullyChargedThreshold", new Object[] { threshold });
/*     */     } else {
/* 250 */       this.service.call("_setFullyChargedThreshold", new Object[] { threshold }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setModeSlave(Boolean status) throws CallError, InterruptedException {
/* 259 */     if (this.isAsynchronous) {
/* 260 */       this.service.call("_setModeSlave", new Object[] { status });
/*     */     } else {
/* 262 */       this.service.call("_setModeSlave", new Object[] { status }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALBattery.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */