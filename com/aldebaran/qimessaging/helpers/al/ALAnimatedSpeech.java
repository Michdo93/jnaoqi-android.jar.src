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
/*     */ public class ALAnimatedSpeech
/*     */   extends ALModule
/*     */ {
/*     */   public ALAnimatedSpeech(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isBodyTalkEnabled() throws CallError, InterruptedException {
/*  27 */     return (Boolean)this.service.call("isBodyTalkEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _mrkpauseCallback(Integer pBookmark) throws CallError, InterruptedException {
/*  36 */     if (this.isAsynchronous) {
/*  37 */       this.service.call("_mrkpauseCallback", new Object[] { pBookmark });
/*     */     } else {
/*  39 */       this.service.call("_mrkpauseCallback", new Object[] { pBookmark }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setCheckExecutionTimes(Boolean pause) throws CallError, InterruptedException {
/*  48 */     if (this.isAsynchronous) {
/*  49 */       this.service.call("_setCheckExecutionTimes", new Object[] { pause });
/*     */     } else {
/*  51 */       this.service.call("_setCheckExecutionTimes", new Object[] { pause }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _postureFamilyChangedCallback(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/*  62 */     if (this.isAsynchronous) {
/*  63 */       this.service.call("_postureFamilyChangedCallback", new Object[] { memoryKey, value, message });
/*     */     } else {
/*  65 */       this.service.call("_postureFamilyChangedCallback", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _updateRepresentations(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/*  76 */     if (this.isAsynchronous) {
/*  77 */       this.service.call("_updateRepresentations", new Object[] { memoryKey, value, message });
/*     */     } else {
/*  79 */       this.service.call("_updateRepresentations", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void declareTagForAnimations(Object tagsToAnimations) throws CallError, InterruptedException {
/*  88 */     if (this.isAsynchronous) {
/*  89 */       this.service.call("declareTagForAnimations", new Object[] { tagsToAnimations });
/*     */     } else {
/*  91 */       this.service.call("declareTagForAnimations", new Object[] { tagsToAnimations }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _diagnosis() throws CallError, InterruptedException {
/*  99 */     if (this.isAsynchronous) {
/* 100 */       this.service.call("_diagnosis", new Object[0]);
/*     */     } else {
/* 102 */       this.service.call("_diagnosis", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isBodyLanguageEnabled() throws CallError, InterruptedException {
/* 111 */     return (Boolean)this.service.call("isBodyLanguageEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _getTagList() throws CallError, InterruptedException {
/* 120 */     return (List<String>)this.service.call("_getTagList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTagsToWords(Object tagsToWords) throws CallError, InterruptedException {
/* 129 */     if (this.isAsynchronous) {
/* 130 */       this.service.call("addTagsToWords", new Object[] { tagsToWords });
/*     */     } else {
/* 132 */       this.service.call("addTagsToWords", new Object[] { tagsToWords }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _getAnimationsByTag(String tag) throws CallError, InterruptedException {
/* 142 */     return (List<String>)this.service.call("_getAnimationsByTag", new Object[] { tag }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _speechBookMarkCallback(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/* 153 */     if (this.isAsynchronous) {
/* 154 */       this.service.call("_speechBookMarkCallback", new Object[] { memoryKey, value, message });
/*     */     } else {
/* 156 */       this.service.call("_speechBookMarkCallback", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _speechStatusCallback(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/* 167 */     if (this.isAsynchronous) {
/* 168 */       this.service.call("_speechStatusCallback", new Object[] { memoryKey, value, message });
/*     */     } else {
/* 170 */       this.service.call("_speechStatusCallback", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _dialogMatchedInputCallback(String memoryKey, Object value, String message) throws CallError, InterruptedException {
/* 181 */     if (this.isAsynchronous) {
/* 182 */       this.service.call("_dialogMatchedInputCallback", new Object[] { memoryKey, value, message });
/*     */     } else {
/* 184 */       this.service.call("_dialogMatchedInputCallback", new Object[] { memoryKey, value, message }).get();
/*     */     } 
/*     */   }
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
/*     */   
/*     */   public void say(String text) throws CallError, InterruptedException {
/* 329 */     if (this.isAsynchronous) {
/* 330 */       this.service.call("say", new Object[] { text });
/*     */     } else {
/* 332 */       this.service.call("say", new Object[] { text }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void say(String text, Object configuration) throws CallError, InterruptedException {
/* 342 */     if (this.isAsynchronous) {
/* 343 */       this.service.call("say", new Object[] { text, configuration });
/*     */     } else {
/* 345 */       this.service.call("say", new Object[] { text, configuration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _reset() throws CallError, InterruptedException {
/* 353 */     if (this.isAsynchronous) {
/* 354 */       this.service.call("_reset", new Object[0]);
/*     */     } else {
/* 356 */       this.service.call("_reset", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _stopAll(Boolean blocking) throws CallError, InterruptedException {
/* 365 */     if (this.isAsynchronous) {
/* 366 */       this.service.call("_stopAll", new Object[] { blocking });
/*     */     } else {
/* 368 */       this.service.call("_stopAll", new Object[] { blocking }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isRunning() throws CallError, InterruptedException {
/* 377 */     return (Boolean)this.service.call("_isRunning", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBodyTalkEnabled(Boolean enable) throws CallError, InterruptedException {
/* 386 */     if (this.isAsynchronous) {
/* 387 */       this.service.call("setBodyTalkEnabled", new Object[] { enable });
/*     */     } else {
/* 389 */       this.service.call("setBodyTalkEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBodyLanguageEnabled(Boolean enable) throws CallError, InterruptedException {
/* 398 */     if (this.isAsynchronous) {
/* 399 */       this.service.call("setBodyLanguageEnabled", new Object[] { enable });
/*     */     } else {
/* 401 */       this.service.call("setBodyLanguageEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBodyLanguageModeFromStr(String stringBodyLanguageMode) throws CallError, InterruptedException {
/* 412 */     if (this.isAsynchronous) {
/* 413 */       this.service.call("setBodyLanguageModeFromStr", new Object[] { stringBodyLanguageMode });
/*     */     } else {
/* 415 */       this.service.call("setBodyLanguageModeFromStr", new Object[] { stringBodyLanguageMode }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBodyLanguageMode(Integer bodyLanguageMode) throws CallError, InterruptedException {
/* 426 */     if (this.isAsynchronous) {
/* 427 */       this.service.call("setBodyLanguageMode", new Object[] { bodyLanguageMode });
/*     */     } else {
/* 429 */       this.service.call("setBodyLanguageMode", new Object[] { bodyLanguageMode }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBodyLanguageModeToStr() throws CallError, InterruptedException {
/* 440 */     return (String)this.service.call("getBodyLanguageModeToStr", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getBodyLanguageMode() throws CallError, InterruptedException {
/* 451 */     return (Integer)this.service.call("getBodyLanguageMode", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void declareAnimationsPackage(String animationsPackage) throws CallError, InterruptedException {
/* 460 */     if (this.isAsynchronous) {
/* 461 */       this.service.call("declareAnimationsPackage", new Object[] { animationsPackage });
/*     */     } else {
/* 463 */       this.service.call("declareAnimationsPackage", new Object[] { animationsPackage }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setMSPauseBeforeSpeech(Integer pause) throws CallError, InterruptedException {
/* 472 */     if (this.isAsynchronous) {
/* 473 */       this.service.call("_setMSPauseBeforeSpeech", new Object[] { pause });
/*     */     } else {
/* 475 */       this.service.call("_setMSPauseBeforeSpeech", new Object[] { pause }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getMSPauseBeforeSpeech() throws CallError, InterruptedException {
/* 484 */     return (Integer)this.service.call("_getMSPauseBeforeSpeech", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isCheckExecutionTimesEnabled() throws CallError, InterruptedException {
/* 493 */     return (Boolean)this.service.call("_isCheckExecutionTimesEnabled", new Object[0]).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALAnimatedSpeech.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */