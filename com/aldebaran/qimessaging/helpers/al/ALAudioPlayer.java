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
/*     */ public class ALAudioPlayer
/*     */   extends ALModule
/*     */ {
/*     */   public ALAudioPlayer(Session session) {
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
/*     */   public void playFile(String fileName) throws CallError, InterruptedException {
/* 163 */     if (this.isAsynchronous) {
/* 164 */       this.service.call("playFile", new Object[] { fileName });
/*     */     } else {
/* 166 */       this.service.call("playFile", new Object[] { fileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playFile(String fileName, Float volume, Float pan) throws CallError, InterruptedException {
/* 177 */     if (this.isAsynchronous) {
/* 178 */       this.service.call("playFile", new Object[] { fileName, volume, pan });
/*     */     } else {
/* 180 */       this.service.call("playFile", new Object[] { fileName, volume, pan }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _playSoundSetFile(String fileName) throws CallError, InterruptedException {
/* 189 */     if (this.isAsynchronous) {
/* 190 */       this.service.call("_playSoundSetFile", new Object[] { fileName });
/*     */     } else {
/* 192 */       this.service.call("_playSoundSetFile", new Object[] { fileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playSoundSetFile(String fileName) throws CallError, InterruptedException {
/* 201 */     if (this.isAsynchronous) {
/* 202 */       this.service.call("playSoundSetFile", new Object[] { fileName });
/*     */     } else {
/* 204 */       this.service.call("playSoundSetFile", new Object[] { fileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _playSystemSoundSetFile(String fileName) throws CallError, InterruptedException {
/* 213 */     if (this.isAsynchronous) {
/* 214 */       this.service.call("_playSystemSoundSetFile", new Object[] { fileName });
/*     */     } else {
/* 216 */       this.service.call("_playSystemSoundSetFile", new Object[] { fileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _playSoundSetFile(String soundSetName, String fileName) throws CallError, InterruptedException {
/* 226 */     if (this.isAsynchronous) {
/* 227 */       this.service.call("_playSoundSetFile", new Object[] { soundSetName, fileName });
/*     */     } else {
/* 229 */       this.service.call("_playSoundSetFile", new Object[] { soundSetName, fileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playSoundSetFile(String soundSetName, String fileName) throws CallError, InterruptedException {
/* 239 */     if (this.isAsynchronous) {
/* 240 */       this.service.call("playSoundSetFile", new Object[] { soundSetName, fileName });
/*     */     } else {
/* 242 */       this.service.call("playSoundSetFile", new Object[] { soundSetName, fileName }).get();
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
/*     */   public void _playSoundSetFile(String soundSetName, String fileName, Float position, Float volume, Float pan, Boolean loop) throws CallError, InterruptedException {
/* 256 */     if (this.isAsynchronous) {
/* 257 */       this.service.call("_playSoundSetFile", new Object[] { soundSetName, fileName, position, volume, pan, loop });
/*     */     } else {
/* 259 */       this.service.call("_playSoundSetFile", new Object[] { soundSetName, fileName, position, volume, pan, loop }).get();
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
/*     */   public void playSoundSetFile(String soundSetName, String fileName, Float position, Float volume, Float pan, Boolean loop) throws CallError, InterruptedException {
/* 273 */     if (this.isAsynchronous) {
/* 274 */       this.service.call("playSoundSetFile", new Object[] { soundSetName, fileName, position, volume, pan, loop });
/*     */     } else {
/* 276 */       this.service.call("playSoundSetFile", new Object[] { soundSetName, fileName, position, volume, pan, loop }).get();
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
/*     */   public void _playSoundSetFile(String fileName, Float position, Float volume, Float pan, Boolean loop) throws CallError, InterruptedException {
/* 289 */     if (this.isAsynchronous) {
/* 290 */       this.service.call("_playSoundSetFile", new Object[] { fileName, position, volume, pan, loop });
/*     */     } else {
/* 292 */       this.service.call("_playSoundSetFile", new Object[] { fileName, position, volume, pan, loop }).get();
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
/*     */   public void playSoundSetFile(String fileName, Float position, Float volume, Float pan, Boolean loop) throws CallError, InterruptedException {
/* 305 */     if (this.isAsynchronous) {
/* 306 */       this.service.call("playSoundSetFile", new Object[] { fileName, position, volume, pan, loop });
/*     */     } else {
/* 308 */       this.service.call("playSoundSetFile", new Object[] { fileName, position, volume, pan, loop }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _loadSoundSet(String setName) throws CallError, InterruptedException {
/* 317 */     if (this.isAsynchronous) {
/* 318 */       this.service.call("_loadSoundSet", new Object[] { setName });
/*     */     } else {
/* 320 */       this.service.call("_loadSoundSet", new Object[] { setName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadSoundSet(String setName) throws CallError, InterruptedException {
/* 329 */     if (this.isAsynchronous) {
/* 330 */       this.service.call("loadSoundSet", new Object[] { setName });
/*     */     } else {
/* 332 */       this.service.call("loadSoundSet", new Object[] { setName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _unloadSoundSet(String setName) throws CallError, InterruptedException {
/* 341 */     if (this.isAsynchronous) {
/* 342 */       this.service.call("_unloadSoundSet", new Object[] { setName });
/*     */     } else {
/* 344 */       this.service.call("_unloadSoundSet", new Object[] { setName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unloadSoundSet(String setName) throws CallError, InterruptedException {
/* 353 */     if (this.isAsynchronous) {
/* 354 */       this.service.call("unloadSoundSet", new Object[] { setName });
/*     */     } else {
/* 356 */       this.service.call("unloadSoundSet", new Object[] { setName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _loadSystemSoundSet(String setName) throws CallError, InterruptedException {
/* 365 */     if (this.isAsynchronous) {
/* 366 */       this.service.call("_loadSystemSoundSet", new Object[] { setName });
/*     */     } else {
/* 368 */       this.service.call("_loadSystemSoundSet", new Object[] { setName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _setDefaultSystemSoundSet(String setName) throws CallError, InterruptedException {
/* 377 */     if (this.isAsynchronous) {
/* 378 */       this.service.call("_setDefaultSystemSoundSet", new Object[] { setName });
/*     */     } else {
/* 380 */       this.service.call("_setDefaultSystemSoundSet", new Object[] { setName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _getSoundSetFileNames(String setName) throws CallError, InterruptedException {
/* 389 */     return (List<String>)this.service.call("_getSoundSetFileNames", new Object[] { setName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getSoundSetFileNames(String setName) throws CallError, InterruptedException {
/* 398 */     return (List<String>)this.service.call("getSoundSetFileNames", new Object[] { setName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getCurrentSystemSoundSet() throws CallError, InterruptedException {
/* 406 */     return (String)this.service.call("_getCurrentSystemSoundSet", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _getLoadedSoundSetsList() throws CallError, InterruptedException {
/* 414 */     return (List<String>)this.service.call("_getLoadedSoundSetsList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getLoadedSoundSetsList() throws CallError, InterruptedException {
/* 422 */     return (List<String>)this.service.call("getLoadedSoundSetsList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> _getInstalledSoundSetsList() throws CallError, InterruptedException {
/* 430 */     return (List<String>)this.service.call("_getInstalledSoundSetsList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getInstalledSoundSetsList() throws CallError, InterruptedException {
/* 438 */     return (List<String>)this.service.call("getInstalledSoundSetsList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isSoundSetInstalled(String setName) throws CallError, InterruptedException {
/* 447 */     return (Boolean)this.service.call("_isSoundSetInstalled", new Object[] { setName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isSoundSetInstalled(String setName) throws CallError, InterruptedException {
/* 456 */     return (Boolean)this.service.call("isSoundSetInstalled", new Object[] { setName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isSoundSetFileInstalled(String setName, String soundName) throws CallError, InterruptedException {
/* 466 */     return (Boolean)this.service.call("_isSoundSetFileInstalled", new Object[] { setName, soundName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isSoundSetFileInstalled(String setName, String soundName) throws CallError, InterruptedException {
/* 476 */     return (Boolean)this.service.call("isSoundSetFileInstalled", new Object[] { setName, soundName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float _getSystemSoundSetFileDuration(String soundName) throws CallError, InterruptedException {
/* 485 */     return (Float)this.service.call("_getSystemSoundSetFileDuration", new Object[] { soundName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String _getSystemSoundSetFilePath(String soundName) throws CallError, InterruptedException {
/* 494 */     return (String)this.service.call("_getSystemSoundSetFilePath", new Object[] { soundName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playFileInLoop(String fileName) throws CallError, InterruptedException {
/* 503 */     if (this.isAsynchronous) {
/* 504 */       this.service.call("playFileInLoop", new Object[] { fileName });
/*     */     } else {
/* 506 */       this.service.call("playFileInLoop", new Object[] { fileName }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playFileInLoop(String fileName, Float volume, Float pan) throws CallError, InterruptedException {
/* 517 */     if (this.isAsynchronous) {
/* 518 */       this.service.call("playFileInLoop", new Object[] { fileName, volume, pan });
/*     */     } else {
/* 520 */       this.service.call("playFileInLoop", new Object[] { fileName, volume, pan }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playFileFromPosition(String fileName, Float position) throws CallError, InterruptedException {
/* 530 */     if (this.isAsynchronous) {
/* 531 */       this.service.call("playFileFromPosition", new Object[] { fileName, position });
/*     */     } else {
/* 533 */       this.service.call("playFileFromPosition", new Object[] { fileName, position }).get();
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
/*     */   public void playFileFromPosition(String fileName, Float position, Float volume, Float pan) throws CallError, InterruptedException {
/* 545 */     if (this.isAsynchronous) {
/* 546 */       this.service.call("playFileFromPosition", new Object[] { fileName, position, volume, pan });
/*     */     } else {
/* 548 */       this.service.call("playFileFromPosition", new Object[] { fileName, position, volume, pan }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void goTo(Integer playId, Float position) throws CallError, InterruptedException {
/* 558 */     if (this.isAsynchronous) {
/* 559 */       this.service.call("goTo", new Object[] { playId, position });
/*     */     } else {
/* 561 */       this.service.call("goTo", new Object[] { playId, position }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAll() throws CallError, InterruptedException {
/* 569 */     if (this.isAsynchronous) {
/* 570 */       this.service.call("stopAll", new Object[0]);
/*     */     } else {
/* 572 */       this.service.call("stopAll", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pause(Integer id) throws CallError, InterruptedException {
/* 581 */     if (this.isAsynchronous) {
/* 582 */       this.service.call("pause", new Object[] { id });
/*     */     } else {
/* 584 */       this.service.call("pause", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVolume(Integer id, Float volume) throws CallError, InterruptedException {
/* 594 */     if (this.isAsynchronous) {
/* 595 */       this.service.call("setVolume", new Object[] { id, volume });
/*     */     } else {
/* 597 */       this.service.call("setVolume", new Object[] { id, volume }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMasterVolume(Float volume) throws CallError, InterruptedException {
/* 606 */     if (this.isAsynchronous) {
/* 607 */       this.service.call("setMasterVolume", new Object[] { volume });
/*     */     } else {
/* 609 */       this.service.call("setMasterVolume", new Object[] { volume }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getVolume(Integer playId) throws CallError, InterruptedException {
/* 619 */     return (Float)this.service.call("getVolume", new Object[] { playId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getMasterVolume() throws CallError, InterruptedException {
/* 628 */     return (Float)this.service.call("getMasterVolume", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPanorama(Float param1) throws CallError, InterruptedException {
/* 636 */     if (this.isAsynchronous) {
/* 637 */       this.service.call("setPanorama", new Object[] { param1 });
/*     */     } else {
/* 639 */       this.service.call("setPanorama", new Object[] { param1 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer loadFile(String fileName) throws CallError, InterruptedException {
/* 649 */     return (Integer)this.service.call("loadFile", new Object[] { fileName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unloadFile(Integer id) throws CallError, InterruptedException {
/* 658 */     if (this.isAsynchronous) {
/* 659 */       this.service.call("unloadFile", new Object[] { id });
/*     */     } else {
/* 661 */       this.service.call("unloadFile", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unloadAllFiles() throws CallError, InterruptedException {
/* 669 */     if (this.isAsynchronous) {
/* 670 */       this.service.call("unloadAllFiles", new Object[0]);
/*     */     } else {
/* 672 */       this.service.call("unloadAllFiles", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getLoadedFilesNames() throws CallError, InterruptedException {
/* 681 */     return (List<String>)this.service.call("getLoadedFilesNames", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getLoadedFilesIds() throws CallError, InterruptedException {
/* 690 */     return (List<String>)this.service.call("getLoadedFilesIds", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void play(Integer id) throws CallError, InterruptedException {
/* 699 */     if (this.isAsynchronous) {
/* 700 */       this.service.call("play", new Object[] { id });
/*     */     } else {
/* 702 */       this.service.call("play", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void play(Integer id, Float volume, Float pan) throws CallError, InterruptedException {
/* 713 */     if (this.isAsynchronous) {
/* 714 */       this.service.call("play", new Object[] { id, volume, pan });
/*     */     } else {
/* 716 */       this.service.call("play", new Object[] { id, volume, pan }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playInLoop(Integer id) throws CallError, InterruptedException {
/* 725 */     if (this.isAsynchronous) {
/* 726 */       this.service.call("playInLoop", new Object[] { id });
/*     */     } else {
/* 728 */       this.service.call("playInLoop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playInLoop(Integer id, Float volume, Float pan) throws CallError, InterruptedException {
/* 739 */     if (this.isAsynchronous) {
/* 740 */       this.service.call("playInLoop", new Object[] { id, volume, pan });
/*     */     } else {
/* 742 */       this.service.call("playInLoop", new Object[] { id, volume, pan }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playWebStream(String streamName, Float param1, Float param2) throws CallError, InterruptedException {
/* 751 */     if (this.isAsynchronous) {
/* 752 */       this.service.call("playWebStream", new Object[] { streamName, param1, param2 });
/*     */     } else {
/* 754 */       this.service.call("playWebStream", new Object[] { streamName, param1, param2 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getFileLength(Integer playId) throws CallError, InterruptedException {
/* 764 */     return (Float)this.service.call("getFileLength", new Object[] { playId }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Float getCurrentPosition(Integer playId) throws CallError, InterruptedException {
/* 774 */     return (Float)this.service.call("getCurrentPosition", new Object[] { playId }).get();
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
/*     */   public void playSine(Integer frequence, Integer gain, Integer pan, Float duration) throws CallError, InterruptedException {
/* 786 */     if (this.isAsynchronous) {
/* 787 */       this.service.call("playSine", new Object[] { frequence, gain, pan, duration });
/*     */     } else {
/* 789 */       this.service.call("playSine", new Object[] { frequence, gain, pan, duration }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _launchSinePlaying(Integer param1, Integer param2, Integer param3, Float param4) throws CallError, InterruptedException {
/* 797 */     if (this.isAsynchronous) {
/* 798 */       this.service.call("_launchSinePlaying", new Object[] { param1, param2, param3, param4 });
/*     */     } else {
/* 800 */       this.service.call("_launchSinePlaying", new Object[] { param1, param2, param3, param4 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean _isPlayingThisFile(String fileName) throws CallError, InterruptedException {
/* 810 */     return (Boolean)this.service.call("_isPlayingThisFile", new Object[] { fileName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _saySOSIP() throws CallError, InterruptedException {
/* 818 */     if (this.isAsynchronous) {
/* 819 */       this.service.call("_saySOSIP", new Object[0]);
/*     */     } else {
/* 821 */       this.service.call("_saySOSIP", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _applicationInstalled(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 829 */     if (this.isAsynchronous) {
/* 830 */       this.service.call("_applicationInstalled", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 832 */       this.service.call("_applicationInstalled", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void _applicationUninstalled(String param1, Object param2, String param3) throws CallError, InterruptedException {
/* 840 */     if (this.isAsynchronous) {
/* 841 */       this.service.call("_applicationUninstalled", new Object[] { param1, param2, param3 });
/*     */     } else {
/* 843 */       this.service.call("_applicationUninstalled", new Object[] { param1, param2, param3 }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disablePitch(Integer id) throws CallError, InterruptedException {
/* 852 */     if (this.isAsynchronous) {
/* 853 */       this.service.call("disablePitch", new Object[] { id });
/*     */     } else {
/* 855 */       this.service.call("disablePitch", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPitch(Integer id, Float level) throws CallError, InterruptedException {
/* 865 */     if (this.isAsynchronous) {
/* 866 */       this.service.call("setPitch", new Object[] { id, level });
/*     */     } else {
/* 868 */       this.service.call("setPitch", new Object[] { id, level }).get();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALAudioPlayer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */