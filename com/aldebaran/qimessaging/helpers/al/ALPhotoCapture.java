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
/*     */ public class ALPhotoCapture
/*     */   extends ALModule
/*     */ {
/*     */   public ALPhotoCapture(Session session) {
/*  18 */     super(session);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPictureFormat() throws CallError, InterruptedException {
/*  27 */     return (String)this.service.call("getPictureFormat", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isHalfPressed() throws CallError, InterruptedException {
/*  36 */     return (Boolean)this.service.call("isHalfPressed", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isHalfPressEnabled() throws CallError, InterruptedException {
/*  45 */     return (Boolean)this.service.call("isHalfPressEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*  53 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearStats() throws CallError, InterruptedException {
/*  61 */     if (this.isAsynchronous) {
/*  62 */       this.service.call("clearStats", new Object[0]);
/*     */     } else {
/*  64 */       this.service.call("clearStats", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*  72 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit() throws CallError, InterruptedException {
/*  80 */     if (this.isAsynchronous) {
/*  81 */       this.service.call("exit", new Object[0]);
/*     */     } else {
/*  83 */       this.service.call("exit", new Object[0]).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String version() throws CallError, InterruptedException {
/*  92 */     return (String)this.service.call("version", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean ping() throws CallError, InterruptedException {
/* 101 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getMethodList() throws CallError, InterruptedException {
/* 110 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/* 120 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getModuleHelp() throws CallError, InterruptedException {
/* 129 */     return this.service.call("getModuleHelp", new Object[0]).get();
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
/* 140 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/* 150 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(Integer id) throws CallError, InterruptedException {
/* 159 */     if (this.isAsynchronous) {
/* 160 */       this.service.call("stop", new Object[] { id });
/*     */     } else {
/* 162 */       this.service.call("stop", new Object[] { id }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBrokerName() throws CallError, InterruptedException {
/* 171 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsage(String name) throws CallError, InterruptedException {
/* 181 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHalfPressEnabled(Boolean enable) throws CallError, InterruptedException {
/* 190 */     if (this.isAsynchronous) {
/* 191 */       this.service.call("setHalfPressEnabled", new Object[] { enable });
/*     */     } else {
/* 193 */       this.service.call("setHalfPressEnabled", new Object[] { enable }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean halfPress() throws CallError, InterruptedException {
/* 202 */     return (Boolean)this.service.call("halfPress", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object takePicture(String folderPath, String fileName) throws CallError, InterruptedException {
/* 213 */     return this.service.call("takePicture", new Object[] { folderPath, fileName }).get();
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
/*     */   public Object takePicture(String folderPath, String fileName, Boolean overwrite) throws CallError, InterruptedException {
/* 225 */     return this.service.call("takePicture", new Object[] { folderPath, fileName, overwrite }).get();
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
/*     */   public Object takePictures(Integer numberOfPictures, String folderPath, String fileName) throws CallError, InterruptedException {
/* 237 */     return this.service.call("takePictures", new Object[] { numberOfPictures, folderPath, fileName }).get();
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
/*     */   public Object takePictures(Integer numberOfPictures, String folderPath, String fileName, Boolean overwrite) throws CallError, InterruptedException {
/* 250 */     return this.service.call("takePictures", new Object[] { numberOfPictures, folderPath, fileName, overwrite }).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCameraID(Integer cameraID) throws CallError, InterruptedException {
/* 259 */     if (this.isAsynchronous) {
/* 260 */       this.service.call("setCameraID", new Object[] { cameraID });
/*     */     } else {
/* 262 */       this.service.call("setCameraID", new Object[] { cameraID }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setResolution(Integer resolution) throws CallError, InterruptedException {
/* 271 */     if (this.isAsynchronous) {
/* 272 */       this.service.call("setResolution", new Object[] { resolution });
/*     */     } else {
/* 274 */       this.service.call("setResolution", new Object[] { resolution }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColorSpace(Integer colorSpace) throws CallError, InterruptedException {
/* 283 */     if (this.isAsynchronous) {
/* 284 */       this.service.call("setColorSpace", new Object[] { colorSpace });
/*     */     } else {
/* 286 */       this.service.call("setColorSpace", new Object[] { colorSpace }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCaptureInterval(Integer captureInterval) throws CallError, InterruptedException {
/* 295 */     if (this.isAsynchronous) {
/* 296 */       this.service.call("setCaptureInterval", new Object[] { captureInterval });
/*     */     } else {
/* 298 */       this.service.call("setCaptureInterval", new Object[] { captureInterval }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPictureFormat(String pictureFormat) throws CallError, InterruptedException {
/* 307 */     if (this.isAsynchronous) {
/* 308 */       this.service.call("setPictureFormat", new Object[] { pictureFormat });
/*     */     } else {
/* 310 */       this.service.call("setPictureFormat", new Object[] { pictureFormat }).get();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCameraID() throws CallError, InterruptedException {
/* 319 */     return (Integer)this.service.call("getCameraID", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getResolution() throws CallError, InterruptedException {
/* 328 */     return (Integer)this.service.call("getResolution", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getColorSpace() throws CallError, InterruptedException {
/* 337 */     return (Integer)this.service.call("getColorSpace", new Object[0]).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getCaptureInterval() throws CallError, InterruptedException {
/* 346 */     return (Integer)this.service.call("getCaptureInterval", new Object[0]).get();
/*     */   }
/*     */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALPhotoCapture.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */