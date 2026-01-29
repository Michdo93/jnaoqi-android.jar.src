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
/*     */ public class ALWorldRepresentation
/*     */   extends ALModule
/*     */ {
/*     */   public ALWorldRepresentation(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> getPosition6D(String param1, String param2) throws CallError, InterruptedException {
/*  26 */     return (List<Float>)this.service.call("getPosition6D", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object selectWithOrder(String param1, String param2, String param3, String param4, String param5) throws CallError, InterruptedException {
/*  34 */     return this.service.call("selectWithOrder", new Object[] { param1, param2, param3, param4, param5 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getObjectParentName(String param1) throws CallError, InterruptedException {
/*  42 */     return (String)this.service.call("getObjectParentName", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer storeObjectWithReference(String param1, String param2, String param3, List<Float> param4, String param5, Object param6) throws CallError, InterruptedException {
/*  50 */     return (Integer)this.service.call("storeObjectWithReference", new Object[] { param1, param2, param3, param4, param5, param6 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer storeObjectAttribute(String param1, String param2, Object param3) throws CallError, InterruptedException {
/*  58 */     return (Integer)this.service.call("storeObjectAttribute", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getObjectCategory(String param1) throws CallError, InterruptedException {
/*  66 */     return (String)this.service.call("getObjectCategory", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer updatePositionWithReference(String param1, String param2, List<Float> param3, Boolean param4) throws CallError, InterruptedException {
/*  74 */     return (Integer)this.service.call("updatePositionWithReference", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer updateAttribute(String param1, String param2, String param3, Object param4) throws CallError, InterruptedException {
/*  82 */     return (Integer)this.service.call("updateAttribute", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _startMemoryCheck(Integer param1) throws CallError, InterruptedException {
/*  90 */     if (this.isAsynchronous) {
/*  91 */       this.service.call("_startMemoryCheck", new Object[] { param1 });
/*     */     } else {
/*  93 */       this.service.call("_startMemoryCheck", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopMemoryCheck() throws CallError, InterruptedException {
/* 101 */     if (this.isAsynchronous) {
/* 102 */       this.service.call("_stopMemoryCheck", new Object[0]);
/*     */     } else {
/* 104 */       this.service.call("_stopMemoryCheck", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _beginTransaction(String param1) throws CallError, InterruptedException {
/* 112 */     return (Integer)this.service.call("_beginTransaction", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getPosition(String param1, String param2) throws CallError, InterruptedException {
/* 120 */     return this.service.call("getPosition", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Float> getPosition6DAtTime(String param1, String param2, Integer param3, Integer param4) throws CallError, InterruptedException {
/* 128 */     return (List<Float>)this.service.call("getPosition6DAtTime", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRootName() throws CallError, InterruptedException {
/* 136 */     return (String)this.service.call("getRootName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getObjectsInCategory(String param1) throws CallError, InterruptedException {
/* 144 */     return (List<String>)this.service.call("getObjectsInCategory", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer save() throws CallError, InterruptedException {
/* 152 */     return (Integer)this.service.call("save", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object select(String param1, String param2, String param3, String param4) throws CallError, InterruptedException {
/* 160 */     return this.service.call("select", new Object[] { param1, param2, param3, param4 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer storeObject(String param1, String param2, List<Float> param3, String param4, Object param5) throws CallError, InterruptedException {
/* 168 */     return (Integer)this.service.call("storeObject", new Object[] { param1, param2, param3, param4, param5 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _endTransaction(String param1) throws CallError, InterruptedException {
/* 176 */     return (Integer)this.service.call("_endTransaction", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer updatePosition(String param1, List<Float> param2, Boolean param3) throws CallError, InterruptedException {
/* 184 */     return (Integer)this.service.call("updatePosition", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 192 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 200 */     if (this.isAsynchronous) {
/* 201 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 203 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 211 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 219 */     if (this.isAsynchronous) {
/* 220 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 222 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 231 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 240 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 249 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 259 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 268 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 279 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 289 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 298 */     if (this.isAsynchronous) {
/* 299 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 301 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 310 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 320 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer addAttributeToCategory(String param1, String param2, Object param3) throws CallError, InterruptedException {
/* 328 */     return (Integer)this.service.call("addAttributeToCategory", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer clearObject(String param1) throws CallError, InterruptedException {
/* 336 */     return (Integer)this.service.call("clearObject", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer clearOldPositions(String param1, Integer param2) throws CallError, InterruptedException {
/* 344 */     return (Integer)this.service.call("clearOldPositions", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer createObjectCategory(String param1, Boolean param2) throws CallError, InterruptedException {
/* 352 */     return (Integer)this.service.call("createObjectCategory", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer removeObjectCategory(String param1) throws CallError, InterruptedException {
/* 360 */     return (Integer)this.service.call("removeObjectCategory", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean objectCategoryExists(String param1) throws CallError, InterruptedException {
/* 368 */     return (Boolean)this.service.call("objectCategoryExists", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer deleteObjectAttribute(String param1, String param2, String param3) throws CallError, InterruptedException {
/* 376 */     return (Integer)this.service.call("deleteObjectAttribute", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean findObject(String param1) throws CallError, InterruptedException {
/* 384 */     return (Boolean)this.service.call("findObject", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer load() throws CallError, InterruptedException {
/* 392 */     return (Integer)this.service.call("load", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getAttributesFromCategory(String param1) throws CallError, InterruptedException {
/* 400 */     return this.service.call("getAttributesFromCategory", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getChildrenNames(String param1) throws CallError, InterruptedException {
/* 408 */     return (List<String>)this.service.call("getChildrenNames", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getObjectNames() throws CallError, InterruptedException {
/* 416 */     return (List<String>)this.service.call("getObjectNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObjectAttributes(String param1) throws CallError, InterruptedException {
/* 424 */     return this.service.call("getObjectAttributes", new Object[] { param1 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObjectAttributeValues(String param1, String param2, Integer param3) throws CallError, InterruptedException {
/* 432 */     return this.service.call("getObjectAttributeValues", new Object[] { param1, param2, param3 }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObjectLatestAttributes(String param1, Integer param2) throws CallError, InterruptedException {
/* 440 */     return this.service.call("getObjectLatestAttributes", new Object[] { param1, param2 }).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALWorldRepresentation.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */