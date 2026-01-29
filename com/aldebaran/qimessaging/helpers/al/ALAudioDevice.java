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
/*     */ public class ALAudioDevice
/*     */   extends ALModule
/*     */ {
/*     */   public ALAudioDevice(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _output(Integer index) throws CallError, InterruptedException {
/*  28 */     return this.service.call("_output", new Object[] { index }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _defaultInput() throws CallError, InterruptedException {
/*  37 */     return (Integer)this.service.call("_defaultInput", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flushAudioOutputs() throws CallError, InterruptedException {
/*  45 */     if (this.isAsynchronous) {
/*  46 */       this.service.call("flushAudioOutputs", new Object[0]);
/*     */     } else {
/*  48 */       this.service.call("flushAudioOutputs", new Object[0]).get();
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
/*     */   public void playSine(Integer frequence, Integer gain, Integer pan, Float duration) throws CallError, InterruptedException {
/*  60 */     if (this.isAsynchronous) {
/*  61 */       this.service.call("playSine", new Object[] { frequence, gain, pan, duration });
/*     */     } else {
/*  63 */       this.service.call("playSine", new Object[] { frequence, gain, pan, duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableEnergyComputation() throws CallError, InterruptedException {
/*  71 */     if (this.isAsynchronous) {
/*  72 */       this.service.call("enableEnergyComputation", new Object[0]);
/*     */     } else {
/*  74 */       this.service.call("enableEnergyComputation", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isInputClosed() throws CallError, InterruptedException {
/*  83 */     return (Boolean)this.service.call("isInputClosed", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getLeftMicEnergy() throws CallError, InterruptedException {
/*  92 */     return (Float)this.service.call("getLeftMicEnergy", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getRightMicEnergy() throws CallError, InterruptedException {
/* 101 */     return (Float)this.service.call("getRightMicEnergy", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getFrontMicEnergy() throws CallError, InterruptedException {
/* 110 */     return (Float)this.service.call("getFrontMicEnergy", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getRearMicEnergy() throws CallError, InterruptedException {
/* 119 */     return (Float)this.service.call("getRearMicEnergy", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setInputVolume(Integer volume) throws CallError, InterruptedException {
/* 128 */     if (this.isAsynchronous) {
/* 129 */       this.service.call("_setInputVolume", new Object[] { volume });
/*     */     } else {
/* 131 */       this.service.call("_setInputVolume", new Object[] { volume }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _listOutputs() throws CallError, InterruptedException {
/* 140 */     return this.service.call("_listOutputs", new Object[0]).get();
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
/*     */   public void setClientPreferences(String name, Integer sampleRate, Object channelsVector, Integer deinterleaved, Integer timeStamp) throws CallError, InterruptedException {
/* 153 */     if (this.isAsynchronous) {
/* 154 */       this.service.call("setClientPreferences", new Object[] { name, sampleRate, channelsVector, deinterleaved, timeStamp });
/*     */     } else {
/* 156 */       this.service.call("setClientPreferences", new Object[] { name, sampleRate, channelsVector, deinterleaved, timeStamp }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void muteAudioOut(Boolean param1) throws CallError, InterruptedException {
/* 164 */     if (this.isAsynchronous) {
/* 165 */       this.service.call("muteAudioOut", new Object[] { param1 });
/*     */     } else {
/* 167 */       this.service.call("muteAudioOut", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _muteAudioIn(Boolean param1) throws CallError, InterruptedException {
/* 175 */     if (this.isAsynchronous) {
/* 176 */       this.service.call("_muteAudioIn", new Object[] { param1 });
/*     */     } else {
/* 178 */       this.service.call("_muteAudioIn", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isAudioOutMuted() throws CallError, InterruptedException {
/* 187 */     return (Boolean)this.service.call("isAudioOutMuted", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _getNbOfMicrophones() throws CallError, InterruptedException {
/* 195 */     return (Integer)this.service.call("_getNbOfMicrophones", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer _defaultOutput() throws CallError, InterruptedException {
/* 204 */     return (Integer)this.service.call("_defaultOutput", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setDefaultOutput(Integer index) throws CallError, InterruptedException {
/* 213 */     if (this.isAsynchronous) {
/* 214 */       this.service.call("_setDefaultOutput", new Object[] { index });
/*     */     } else {
/* 216 */       this.service.call("_setDefaultOutput", new Object[] { index }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isOutputClosed() throws CallError, InterruptedException {
/* 225 */     return (Boolean)this.service.call("isOutputClosed", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _listInputs() throws CallError, InterruptedException {
/* 234 */     return this.service.call("_listInputs", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object _input(Integer index) throws CallError, InterruptedException {
/* 244 */     return this.service.call("_input", new Object[] { index }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setDefaultInput(Integer index) throws CallError, InterruptedException {
/* 253 */     if (this.isAsynchronous) {
/* 254 */       this.service.call("_setDefaultInput", new Object[] { index });
/*     */     } else {
/* 256 */       this.service.call("_setDefaultInput", new Object[] { index }).get();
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
/*     */   public void setClientPreferences(String name, Integer sampleRate, Integer channelsConfiguration, Integer deinterleaved) throws CallError, InterruptedException {
/* 268 */     if (this.isAsynchronous) {
/* 269 */       this.service.call("setClientPreferences", new Object[] { name, sampleRate, channelsConfiguration, deinterleaved });
/*     */     } else {
/* 271 */       this.service.call("setClientPreferences", new Object[] { name, sampleRate, channelsConfiguration, deinterleaved }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disableEnergyComputation() throws CallError, InterruptedException {
/* 279 */     if (this.isAsynchronous) {
/* 280 */       this.service.call("disableEnergyComputation", new Object[0]);
/*     */     } else {
/* 282 */       this.service.call("disableEnergyComputation", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/* 290 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/* 298 */     if (this.isAsynchronous) {
/* 299 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/* 301 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/* 309 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/* 317 */     if (this.isAsynchronous) {
/* 318 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/* 320 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/* 329 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 338 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 347 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 357 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 366 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 377 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 387 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 396 */     if (this.isAsynchronous) {
/* 397 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 399 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 408 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 418 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void subscribe(String pModule) throws CallError, InterruptedException {
/* 427 */     if (this.isAsynchronous) {
/* 428 */       this.service.call("subscribe", new Object[] { pModule });
/*     */     } else {
/* 430 */       this.service.call("subscribe", new Object[] { pModule }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsubscribe(String pModule) throws CallError, InterruptedException {
/* 439 */     if (this.isAsynchronous) {
/* 440 */       this.service.call("unsubscribe", new Object[] { pModule });
/*     */     } else {
/* 442 */       this.service.call("unsubscribe", new Object[] { pModule }).get();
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
/*     */   public Boolean sendLocalBufferToOutput(Integer nbOfFrames, Integer pBuffer) throws CallError, InterruptedException {
/* 454 */     return (Boolean)this.service.call("sendLocalBufferToOutput", new Object[] { nbOfFrames, pBuffer }).get();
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
/*     */   public Boolean sendRemoteBufferToOutput(Integer nbOfFrames, Object pBuffer) throws CallError, InterruptedException {
/* 466 */     return (Boolean)this.service.call("sendRemoteBufferToOutput", new Object[] { nbOfFrames, pBuffer }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFileAsInput(String pFileName) throws CallError, InterruptedException {
/* 475 */     if (this.isAsynchronous) {
/* 476 */       this.service.call("setFileAsInput", new Object[] { pFileName });
/*     */     } else {
/* 478 */       this.service.call("setFileAsInput", new Object[] { pFileName }).get();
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
/*     */   public void setParameter(String pParamName, Integer pParamValue) throws CallError, InterruptedException {
/* 490 */     if (this.isAsynchronous) {
/* 491 */       this.service.call("setParameter", new Object[] { pParamName, pParamValue });
/*     */     } else {
/* 493 */       this.service.call("setParameter", new Object[] { pParamName, pParamValue }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getParameter(String pParamName) throws CallError, InterruptedException {
/* 503 */     return (Integer)this.service.call("getParameter", new Object[] { pParamName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startMicrophonesRecording(String pFileName) throws CallError, InterruptedException {
/* 512 */     if (this.isAsynchronous) {
/* 513 */       this.service.call("startMicrophonesRecording", new Object[] { pFileName });
/*     */     } else {
/* 515 */       this.service.call("startMicrophonesRecording", new Object[] { pFileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopMicrophonesRecording() throws CallError, InterruptedException {
/* 523 */     if (this.isAsynchronous) {
/* 524 */       this.service.call("stopMicrophonesRecording", new Object[0]);
/*     */     } else {
/* 526 */       this.service.call("stopMicrophonesRecording", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOutputVolume(Integer volume) throws CallError, InterruptedException {
/* 535 */     if (this.isAsynchronous) {
/* 536 */       this.service.call("setOutputVolume", new Object[] { volume });
/*     */     } else {
/* 538 */       this.service.call("setOutputVolume", new Object[] { volume }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getOutputVolume() throws CallError, InterruptedException {
/* 547 */     return (Integer)this.service.call("getOutputVolume", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void openAudioInputs() throws CallError, InterruptedException {
/* 555 */     if (this.isAsynchronous) {
/* 556 */       this.service.call("openAudioInputs", new Object[0]);
/*     */     } else {
/* 558 */       this.service.call("openAudioInputs", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void openAudioOutputs() throws CallError, InterruptedException {
/* 566 */     if (this.isAsynchronous) {
/* 567 */       this.service.call("openAudioOutputs", new Object[0]);
/*     */     } else {
/* 569 */       this.service.call("openAudioOutputs", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeAudioInputs() throws CallError, InterruptedException {
/* 577 */     if (this.isAsynchronous) {
/* 578 */       this.service.call("closeAudioInputs", new Object[0]);
/*     */     } else {
/* 580 */       this.service.call("closeAudioInputs", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeAudioOutputs() throws CallError, InterruptedException {
/* 588 */     if (this.isAsynchronous) {
/* 589 */       this.service.call("closeAudioOutputs", new Object[0]);
/*     */     } else {
/* 591 */       this.service.call("closeAudioOutputs", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALAudioDevice.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */