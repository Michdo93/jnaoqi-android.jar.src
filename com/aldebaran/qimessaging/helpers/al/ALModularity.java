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
/*     */ public class ALModularity
/*     */   extends ALModule
/*     */ {
/*     */   public ALModularity(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcesses(String name) throws CallError, InterruptedException {
/*  27 */     return (Boolean)this.service.call("isProcesses", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getProcessPriority(String name) throws CallError, InterruptedException {
/*  36 */     return (Integer)this.service.call("getProcessPriority", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean deleteSource(String name) throws CallError, InterruptedException {
/*  45 */     return (Boolean)this.service.call("deleteSource", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setProcessPriority(String name, Integer priority) throws CallError, InterruptedException {
/*  55 */     return (Boolean)this.service.call("setProcessPriority", new Object[] { name, priority }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setProcessFrequency(String name, Float priority) throws CallError, InterruptedException {
/*  65 */     return (Boolean)this.service.call("setProcessFrequency", new Object[] { name, priority }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean setRobotHeightOffset(Float heightOffset) throws CallError, InterruptedException {
/*  74 */     return (Boolean)this.service.call("setRobotHeightOffset", new Object[] { heightOffset }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcessEnable(String name) throws CallError, InterruptedException {
/*  83 */     return (Boolean)this.service.call("isProcessEnable", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isProcessZombie(String name) throws CallError, InterruptedException {
/*  92 */     return (Boolean)this.service.call("isProcessZombie", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean enableProcess(String name) throws CallError, InterruptedException {
/* 101 */     return (Boolean)this.service.call("enableProcess", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean disableProcess(String name) throws CallError, InterruptedException {
/* 110 */     return (Boolean)this.service.call("disableProcess", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean deleteProcess(String name) throws CallError, InterruptedException {
/* 119 */     return (Boolean)this.service.call("deleteProcess", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getProcesses() throws CallError, InterruptedException {
/* 127 */     return (List<String>)this.service.call("getProcesses", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean startScheduler() throws CallError, InterruptedException {
/* 135 */     return (Boolean)this.service.call("startScheduler", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean stopScheduler() throws CallError, InterruptedException {
/* 143 */     return (Boolean)this.service.call("stopScheduler", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getInstrumentationResult() throws CallError, InterruptedException {
/* 151 */     return (String)this.service.call("getInstrumentationResult", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getDotGraph(String filter, Integer level) throws CallError, InterruptedException {
/* 161 */     return this.service.call("getDotGraph", new Object[] { filter, level }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProcessDescription(String name) throws CallError, InterruptedException {
/* 170 */     return (String)this.service.call("getProcessDescription", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getProcessSources(String name) throws CallError, InterruptedException {
/* 179 */     return (List<String>)this.service.call("getProcessSources", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getRobotHeightOffset() throws CallError, InterruptedException {
/* 187 */     return (Float)this.service.call("getRobotHeightOffset", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getProcessSinks(String name) throws CallError, InterruptedException {
/* 196 */     return (List<String>)this.service.call("getProcessSinks", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getProcessAggregatedSinks(String name) throws CallError, InterruptedException {
/* 205 */     return (List<String>)this.service.call("getProcessAggregatedSinks", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getProcessFrequency(String name) throws CallError, InterruptedException {
/* 214 */     return (Float)this.service.call("getProcessFrequency", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getScheduledJobs() throws CallError, InterruptedException {
/* 222 */     return (List<String>)this.service.call("getScheduledJobs", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean resetProcess(String name) throws CallError, InterruptedException {
/* 231 */     return (Boolean)this.service.call("resetProcess", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 239 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 247 */     if (this.isAsynchronous) {
/* 248 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 250 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 258 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 266 */     if (this.isAsynchronous) {
/* 267 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 269 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 278 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 287 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 296 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 306 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 315 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 326 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 336 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 345 */     if (this.isAsynchronous) {
/* 346 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 348 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 357 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 367 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModularity() throws CallError, InterruptedException {
/* 375 */     return this.service.call("getModularity", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean loadProgram(String program) throws CallError, InterruptedException {
/* 384 */     return (Boolean)this.service.call("loadProgram", new Object[] { program }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean loadProgramFromFile(String param1) throws CallError, InterruptedException {
/* 392 */     return (Boolean)this.service.call("loadProgramFromFile", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getData(String sink) throws CallError, InterruptedException {
/* 401 */     return this.service.call("getData", new Object[] { sink }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getLastData(String sink) throws CallError, InterruptedException {
/* 410 */     return this.service.call("getLastData", new Object[] { sink }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getImageLocal(String sink) throws CallError, InterruptedException {
/* 419 */     return this.service.call("getImageLocal", new Object[] { sink }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getImageRemote(String sink) throws CallError, InterruptedException {
/* 428 */     return this.service.call("getImageRemote", new Object[] { sink }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getFilters() throws CallError, InterruptedException {
/* 436 */     return this.service.call("getFilters", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFilterDescription(String name) throws CallError, InterruptedException {
/* 445 */     return (String)this.service.call("getFilterDescription", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getFilterInputs(String name) throws CallError, InterruptedException {
/* 454 */     return this.service.call("getFilterInputs", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getFilterOutputs(String name) throws CallError, InterruptedException {
/* 463 */     return this.service.call("getFilterOutputs", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean deleteFilter(String name) throws CallError, InterruptedException {
/* 472 */     return (Boolean)this.service.call("deleteFilter", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getSources() throws CallError, InterruptedException {
/* 480 */     return (List<String>)this.service.call("getSources", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isSourceBinded(String name) throws CallError, InterruptedException {
/* 489 */     return (Boolean)this.service.call("isSourceBinded", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getSourceFrequency(String name) throws CallError, InterruptedException {
/* 498 */     return (Float)this.service.call("getSourceFrequency", new Object[] { name }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALModularity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */