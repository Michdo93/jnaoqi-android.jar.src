/*     */ package com.aldebaran.qimessaging.helpers.al;
/*     */ 
/*     */ import com.aldebaran.qimessaging.CallError;
/*     */ import com.aldebaran.qimessaging.Session;
/*     */ import com.aldebaran.qimessaging.helpers.ALModule;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALUserSession
/*     */   extends ALModule
/*     */ {
/*     */   public ALUserSession(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _registerUserDataSource(String source_name, String proxy_name) throws CallError, InterruptedException {
/*  28 */     if (this.isAsynchronous) {
/*  29 */       this.service.call("_registerUserDataSource", new Object[] { source_name, proxy_name });
/*     */     } else {
/*  31 */       this.service.call("_registerUserDataSource", new Object[] { source_name, proxy_name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, Object> getUserData(Integer uid, String data_name) throws CallError, InterruptedException {
/*  42 */     return (Map<String, Object>)this.service.call("getUserData", new Object[] { uid, data_name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _unbindUser(Integer uid, String binding_name) throws CallError, InterruptedException {
/*  52 */     if (this.isAsynchronous) {
/*  53 */       this.service.call("_unbindUser", new Object[] { uid, binding_name });
/*     */     } else {
/*  55 */       this.service.call("_unbindUser", new Object[] { uid, binding_name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUserBinding(Integer uid, String binding_name) throws CallError, InterruptedException {
/*  66 */     return (String)this.service.call("getUserBinding", new Object[] { uid, binding_name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> findUsersWithBinding(String binding_name, String binding_value) throws CallError, InterruptedException {
/*  77 */     return (List<Integer>)this.service.call("findUsersWithBinding", new Object[] { binding_name, binding_value }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _unregisterUserDataSource(String source_name) throws CallError, InterruptedException {
/*  86 */     if (this.isAsynchronous) {
/*  87 */       this.service.call("_unregisterUserDataSource", new Object[] { source_name });
/*     */     } else {
/*  89 */       this.service.call("_unregisterUserDataSource", new Object[] { source_name }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean doesUserDataSourceExist(String source_name) throws CallError, InterruptedException {
/*  99 */     return (Boolean)this.service.call("doesUserDataSourceExist", new Object[] { source_name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, String> getUserBindings(Integer uid) throws CallError, InterruptedException {
/* 109 */     return (Map<String, String>)this.service.call("getUserBindings", new Object[] { uid }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getUserDataSources() throws CallError, InterruptedException {
/* 118 */     return (List<String>)this.service.call("getUserDataSources", new Object[0]).get();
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
/*     */   public Object getUserData(Integer uid, String data_name, String source_name) throws CallError, InterruptedException {
/* 130 */     return this.service.call("getUserData", new Object[] { uid, data_name, source_name }).get();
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
/*     */   public void setUserData(Integer uid, String data_name, String source_name, Object data) throws CallError, InterruptedException {
/* 142 */     if (this.isAsynchronous) {
/* 143 */       this.service.call("setUserData", new Object[] { uid, data_name, source_name, data });
/*     */     } else {
/* 145 */       this.service.call("setUserData", new Object[] { uid, data_name, source_name, data }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 153 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 161 */     if (this.isAsynchronous) {
/* 162 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 164 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 172 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 180 */     if (this.isAsynchronous) {
/* 181 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 183 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 192 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 201 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 210 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 220 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 229 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 240 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 250 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 259 */     if (this.isAsynchronous) {
/* 260 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 262 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 271 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 281 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getDatabaseVersion() throws CallError, InterruptedException {
/* 290 */     return (Integer)this.service.call("_getDatabaseVersion", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> _createUsers(Integer num_users) throws CallError, InterruptedException {
/* 300 */     return (List<Integer>)this.service.call("_createUsers", new Object[] { num_users }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _deleteUsers(List<Integer> user_list) throws CallError, InterruptedException {
/* 309 */     if (this.isAsynchronous) {
/* 310 */       this.service.call("_deleteUsers", new Object[] { user_list });
/*     */     } else {
/* 312 */       this.service.call("_deleteUsers", new Object[] { user_list }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean doUsersExist(List<Integer> user_list) throws CallError, InterruptedException {
/* 322 */     return (Boolean)this.service.call("doUsersExist", new Object[] { user_list }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> getUserList() throws CallError, InterruptedException {
/* 331 */     return (List<Integer>)this.service.call("getUserList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getNumUsers() throws CallError, InterruptedException {
/* 340 */     return (Integer)this.service.call("getNumUsers", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getFocusedUser() throws CallError, InterruptedException {
/* 349 */     return (Integer)this.service.call("getFocusedUser", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setFocusedUser(Integer focused_user) throws CallError, InterruptedException {
/* 358 */     if (this.isAsynchronous) {
/* 359 */       this.service.call("_setFocusedUser", new Object[] { focused_user });
/*     */     } else {
/* 361 */       this.service.call("_setFocusedUser", new Object[] { focused_user }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> getOpenUserSessions() throws CallError, InterruptedException {
/* 370 */     return (List<Integer>)this.service.call("getOpenUserSessions", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean areUserSessionsOpen(List<Integer> user_list) throws CallError, InterruptedException {
/* 380 */     return (Boolean)this.service.call("areUserSessionsOpen", new Object[] { user_list }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> _openUserSessions(List<Integer> user_list) throws CallError, InterruptedException {
/* 390 */     return (List<Integer>)this.service.call("_openUserSessions", new Object[] { user_list }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> _closeUserSessions(List<Integer> user_list) throws CallError, InterruptedException {
/* 400 */     return (List<Integer>)this.service.call("_closeUserSessions", new Object[] { user_list }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getBindingSources() throws CallError, InterruptedException {
/* 409 */     return (List<String>)this.service.call("getBindingSources", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean doesBindingSourceExist(String binding_name) throws CallError, InterruptedException {
/* 419 */     return (Boolean)this.service.call("doesBindingSourceExist", new Object[] { binding_name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _bindUser(Integer uid, String binding_name, String binding_value) throws CallError, InterruptedException {
/* 430 */     if (this.isAsynchronous) {
/* 431 */       this.service.call("_bindUser", new Object[] { uid, binding_name, binding_value });
/*     */     } else {
/* 433 */       this.service.call("_bindUser", new Object[] { uid, binding_name, binding_value }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALUserSession.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */