/*      */ package com.aldebaran.qimessaging.helpers.al;
/*      */ 
/*      */ import com.aldebaran.qimessaging.CallError;
/*      */ import com.aldebaran.qimessaging.Session;
/*      */ import com.aldebaran.qimessaging.helpers.ALModule;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ALVideoDevice
/*      */   extends ALModule
/*      */ {
/*      */   public ALVideoDevice(Session session) {
/*   18 */     super(session);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isStatsEnabled() throws CallError, InterruptedException {
/*   26 */     return (Boolean)this.service.call("isStatsEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearStats() throws CallError, InterruptedException {
/*   34 */     if (this.isAsynchronous) {
/*   35 */       this.service.call("clearStats", new Object[0]);
/*      */     } else {
/*   37 */       this.service.call("clearStats", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isTraceEnabled() throws CallError, InterruptedException {
/*   45 */     return (Boolean)this.service.call("isTraceEnabled", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void exit() throws CallError, InterruptedException {
/*   53 */     if (this.isAsynchronous) {
/*   54 */       this.service.call("exit", new Object[0]);
/*      */     } else {
/*   56 */       this.service.call("exit", new Object[0]).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String version() throws CallError, InterruptedException {
/*   65 */     return (String)this.service.call("version", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean ping() throws CallError, InterruptedException {
/*   74 */     return (Boolean)this.service.call("ping", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<String> getMethodList() throws CallError, InterruptedException {
/*   83 */     return (List<String>)this.service.call("getMethodList", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getMethodHelp(String methodName) throws CallError, InterruptedException {
/*   93 */     return this.service.call("getMethodHelp", new Object[] { methodName }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getModuleHelp() throws CallError, InterruptedException {
/*  102 */     return this.service.call("getModuleHelp", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean wait(Integer id, Integer timeoutPeriod) throws CallError, InterruptedException {
/*  113 */     return (Boolean)this.service.call("wait", new Object[] { id, timeoutPeriod }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isRunning(Integer id) throws CallError, InterruptedException {
/*  123 */     return (Boolean)this.service.call("isRunning", new Object[] { id }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stop(Integer id) throws CallError, InterruptedException {
/*  132 */     if (this.isAsynchronous) {
/*  133 */       this.service.call("stop", new Object[] { id });
/*      */     } else {
/*  135 */       this.service.call("stop", new Object[] { id }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBrokerName() throws CallError, InterruptedException {
/*  144 */     return (String)this.service.call("getBrokerName", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUsage(String name) throws CallError, InterruptedException {
/*  154 */     return (String)this.service.call("getUsage", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String subscribeCamera(String name, Integer cameraIndex, Integer resolution, Integer colorSpace, Integer fps) throws CallError, InterruptedException {
/*  168 */     return (String)this.service.call("subscribeCamera", new Object[] { name, cameraIndex, resolution, colorSpace, fps }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String subscribeCameras(String name, Object cameraIndexes, Object resolutions, Object colorSpaces, Integer fps) throws CallError, InterruptedException {
/*  182 */     return (String)this.service.call("subscribeCameras", new Object[] { name, cameraIndexes, resolutions, colorSpaces, fps }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean unsubscribe(String nameId) throws CallError, InterruptedException {
/*  192 */     return (Boolean)this.service.call("unsubscribe", new Object[] { nameId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getSubscribers() throws CallError, InterruptedException {
/*  200 */     return this.service.call("getSubscribers", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getCameraIndexes() throws CallError, InterruptedException {
/*  208 */     return this.service.call("getCameraIndexes", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getActiveCamera() throws CallError, InterruptedException {
/*  217 */     return (Integer)this.service.call("getActiveCamera", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setActiveCamera(Integer activeCamera) throws CallError, InterruptedException {
/*  226 */     return (Boolean)this.service.call("setActiveCamera", new Object[] { activeCamera }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getCameraModel(Integer cameraIndex) throws CallError, InterruptedException {
/*  236 */     return (Integer)this.service.call("getCameraModel", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCameraName(Integer cameraIndex) throws CallError, InterruptedException {
/*  246 */     return (String)this.service.call("getCameraName", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getFrameRate(Integer cameraIndex) throws CallError, InterruptedException {
/*  255 */     return (Integer)this.service.call("getFrameRate", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getResolution(Integer cameraIndex) throws CallError, InterruptedException {
/*  264 */     return (Integer)this.service.call("getResolution", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getColorSpace(Integer cameraIndex) throws CallError, InterruptedException {
/*  273 */     return (Integer)this.service.call("getColorSpace", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getHorizontalFOV(Integer cameraIndex) throws CallError, InterruptedException {
/*  282 */     return (Float)this.service.call("getHorizontalFOV", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getVerticalFOV(Integer cameraIndex) throws CallError, InterruptedException {
/*  291 */     return (Float)this.service.call("getVerticalFOV", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getParameter(Integer cameraIndex, Integer parameterId) throws CallError, InterruptedException {
/*  301 */     return (Integer)this.service.call("getParameter", new Object[] { cameraIndex, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getParameterRange(Integer cameraIndex, Integer parameterId) throws CallError, InterruptedException {
/*  311 */     return this.service.call("getParameterRange", new Object[] { cameraIndex, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getParameterInfo(Integer cameraIndex, Integer parameterId) throws CallError, InterruptedException {
/*  321 */     return this.service.call("getParameterInfo", new Object[] { cameraIndex, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setParameter(Integer cameraIndex, Integer parameterId, Integer value) throws CallError, InterruptedException {
/*  332 */     return (Boolean)this.service.call("setParameter", new Object[] { cameraIndex, parameterId, value }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setParameterToDefault(Integer cameraIndex, Integer parameterId) throws CallError, InterruptedException {
/*  342 */     return (Boolean)this.service.call("setParameterToDefault", new Object[] { cameraIndex, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setAllParametersToDefault(Integer cameraIndex) throws CallError, InterruptedException {
/*  351 */     return (Boolean)this.service.call("setAllParametersToDefault", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean openCamera(Integer param1) throws CallError, InterruptedException {
/*  359 */     return (Boolean)this.service.call("openCamera", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean closeCamera(Integer param1) throws CallError, InterruptedException {
/*  367 */     return (Boolean)this.service.call("closeCamera", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isCameraOpen(Integer param1) throws CallError, InterruptedException {
/*  375 */     return (Boolean)this.service.call("isCameraOpen", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean startCamera(Integer param1) throws CallError, InterruptedException {
/*  383 */     return (Boolean)this.service.call("startCamera", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean stopCamera(Integer param1) throws CallError, InterruptedException {
/*  391 */     return (Boolean)this.service.call("stopCamera", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isCameraStarted(Integer param1) throws CallError, InterruptedException {
/*  399 */     return (Boolean)this.service.call("isCameraStarted", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean resetCamera(Integer param1) throws CallError, InterruptedException {
/*  407 */     return (Boolean)this.service.call("resetCamera", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean startFrameGrabber(Integer cameraIndex) throws CallError, InterruptedException {
/*  416 */     return (Boolean)this.service.call("startFrameGrabber", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean stopFrameGrabber(Integer cameraIndex) throws CallError, InterruptedException {
/*  425 */     return (Boolean)this.service.call("stopFrameGrabber", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean isFrameGrabberOff(Integer cameraIndex) throws CallError, InterruptedException {
/*  434 */     return (Boolean)this.service.call("isFrameGrabberOff", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean hasDepthCamera() throws CallError, InterruptedException {
/*  442 */     return (Boolean)this.service.call("hasDepthCamera", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getFrameRate(String name) throws CallError, InterruptedException {
/*  451 */     return (Integer)this.service.call("getFrameRate", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setFrameRate(String name, Integer frameRate) throws CallError, InterruptedException {
/*  461 */     return (Boolean)this.service.call("setFrameRate", new Object[] { name, frameRate }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getActiveCamera(String name) throws CallError, InterruptedException {
/*  470 */     return (Integer)this.service.call("getActiveCamera", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setActiveCamera(String name, Integer cameraIndex) throws CallError, InterruptedException {
/*  480 */     return (Boolean)this.service.call("setActiveCamera", new Object[] { name, cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getResolution(String name) throws CallError, InterruptedException {
/*  489 */     return (Integer)this.service.call("getResolution", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setResolution(String name, Integer resolution) throws CallError, InterruptedException {
/*  499 */     return (Boolean)this.service.call("setResolution", new Object[] { name, resolution }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getColorSpace(String name) throws CallError, InterruptedException {
/*  508 */     return (Integer)this.service.call("getColorSpace", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setColorSpace(String name, Integer colorSpace) throws CallError, InterruptedException {
/*  518 */     return (Boolean)this.service.call("setColorSpace", new Object[] { name, colorSpace }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getCameraParameter(String name, Integer parameterId) throws CallError, InterruptedException {
/*  528 */     return (Integer)this.service.call("getCameraParameter", new Object[] { name, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getCameraParameterRange(String name, Integer parameterId) throws CallError, InterruptedException {
/*  538 */     return this.service.call("getCameraParameterRange", new Object[] { name, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getCameraParameterInfo(String name, Integer parameterId) throws CallError, InterruptedException {
/*  548 */     return this.service.call("getCameraParameterInfo", new Object[] { name, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setCameraParameter(String name, Integer parameterId, Integer value) throws CallError, InterruptedException {
/*  559 */     return (Boolean)this.service.call("setCameraParameter", new Object[] { name, parameterId, value }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setCameraParameterToDefault(String name, Integer parameterId) throws CallError, InterruptedException {
/*  569 */     return (Boolean)this.service.call("setCameraParameterToDefault", new Object[] { name, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setAllCameraParametersToDefault(String name) throws CallError, InterruptedException {
/*  578 */     return (Boolean)this.service.call("setAllCameraParametersToDefault", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getDirectRawImageLocal(String name) throws CallError, InterruptedException {
/*  592 */     return this.service.call("getDirectRawImageLocal", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getDirectRawImageRemote(String name) throws CallError, InterruptedException {
/*  616 */     return this.service.call("getDirectRawImageRemote", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean releaseDirectRawImage(String name) throws CallError, InterruptedException {
/*  627 */     return (Boolean)this.service.call("releaseDirectRawImage", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getImageLocal(String name) throws CallError, InterruptedException {
/*  639 */     return this.service.call("getImageLocal", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getImageRemote(String name) throws CallError, InterruptedException {
/*  663 */     return this.service.call("getImageRemote", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean releaseImage(String name) throws CallError, InterruptedException {
/*  674 */     return (Boolean)this.service.call("releaseImage", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getActiveCameras(String name) throws CallError, InterruptedException {
/*  683 */     return this.service.call("getActiveCameras", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object setActiveCameras(String name, Object cameraIndexes) throws CallError, InterruptedException {
/*  693 */     return this.service.call("setActiveCameras", new Object[] { name, cameraIndexes }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getResolutions(String name) throws CallError, InterruptedException {
/*  702 */     return this.service.call("getResolutions", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object setResolutions(String name, Object resolutions) throws CallError, InterruptedException {
/*  712 */     return this.service.call("setResolutions", new Object[] { name, resolutions }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getColorSpaces(String name) throws CallError, InterruptedException {
/*  721 */     return this.service.call("getColorSpaces", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object setColorSpaces(String name, Object colorSpaces) throws CallError, InterruptedException {
/*  731 */     return this.service.call("setColorSpaces", new Object[] { name, colorSpaces }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getCamerasParameter(String name, Integer parameterId) throws CallError, InterruptedException {
/*  741 */     return this.service.call("getCamerasParameter", new Object[] { name, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object setCamerasParameter(String name, Integer parameterId, Object values) throws CallError, InterruptedException {
/*  752 */     return this.service.call("setCamerasParameter", new Object[] { name, parameterId, values }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object setCamerasParameterToDefault(String name, Integer parameterId) throws CallError, InterruptedException {
/*  762 */     return this.service.call("setCamerasParameterToDefault", new Object[] { name, parameterId }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getDirectRawImagesLocal(String name) throws CallError, InterruptedException {
/*  776 */     return this.service.call("getDirectRawImagesLocal", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getDirectRawImagesRemote(String name) throws CallError, InterruptedException {
/*  800 */     return this.service.call("getDirectRawImagesRemote", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object releaseDirectRawImages(String name) throws CallError, InterruptedException {
/*  811 */     return this.service.call("releaseDirectRawImages", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getImagesLocal(String name) throws CallError, InterruptedException {
/*  823 */     return this.service.call("getImagesLocal", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getImagesRemote(String name) throws CallError, InterruptedException {
/*  847 */     return this.service.call("getImagesRemote", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object releaseImages(String name) throws CallError, InterruptedException {
/*  858 */     return this.service.call("releaseImages", new Object[] { name }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean recordVideo(String id, String path, Integer totalNumber, Integer period) throws CallError, InterruptedException {
/*  872 */     return (Boolean)this.service.call("recordVideo", new Object[] { id, path, totalNumber, period }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean stopVideo(String id) throws CallError, InterruptedException {
/*  882 */     return (Boolean)this.service.call("stopVideo", new Object[] { id }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getAngularPositionFromImagePosition(Integer param1, List<Float> param2) throws CallError, InterruptedException {
/*  890 */     return (List<Float>)this.service.call("getAngularPositionFromImagePosition", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImagePositionFromAngularPosition(Integer param1, List<Float> param2) throws CallError, InterruptedException {
/*  898 */     return (List<Float>)this.service.call("getImagePositionFromAngularPosition", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getAngularSizeFromImageSize(Integer param1, List<Float> param2) throws CallError, InterruptedException {
/*  906 */     return (List<Float>)this.service.call("getAngularSizeFromImageSize", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImageSizeFromAngularSize(Integer param1, List<Float> param2) throws CallError, InterruptedException {
/*  914 */     return (List<Float>)this.service.call("getImageSizeFromAngularSize", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImageInfoFromAngularInfo(Integer param1, List<Float> param2) throws CallError, InterruptedException {
/*  922 */     return (List<Float>)this.service.call("getImageInfoFromAngularInfo", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImageInfoFromAngularInfoWithResolution(Integer param1, List<Float> param2, Integer param3) throws CallError, InterruptedException {
/*  930 */     return (List<Float>)this.service.call("getImageInfoFromAngularInfoWithResolution", new Object[] { param1, param2, param3 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean putImage(Integer cameraIndex, Integer width, Integer height, Object imageBuffer) throws CallError, InterruptedException {
/*  943 */     return (Boolean)this.service.call("putImage", new Object[] { cameraIndex, width, height, imageBuffer }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getExpectedImageParameters(Integer cameraIndex) throws CallError, InterruptedException {
/*  953 */     return this.service.call("getExpectedImageParameters", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer _getExternalBrightness(Integer cameraIndex) throws CallError, InterruptedException {
/*  963 */     return (Integer)this.service.call("_getExternalBrightness", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onClientDisconnected(String eventName, Object eventContents, String message) throws CallError, InterruptedException {
/*  974 */     if (this.isAsynchronous) {
/*  975 */       this.service.call("onClientDisconnected", new Object[] { eventName, eventContents, message });
/*      */     } else {
/*  977 */       this.service.call("onClientDisconnected", new Object[] { eventName, eventContents, message }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String subscribe(String gvmName, Integer resolution, Integer colorSpace, Integer fps) throws CallError, InterruptedException {
/*  991 */     return (String)this.service.call("subscribe", new Object[] { gvmName, resolution, colorSpace, fps }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unsubscribeAllInstances(String id) throws CallError, InterruptedException {
/* 1000 */     if (this.isAsynchronous) {
/* 1001 */       this.service.call("unsubscribeAllInstances", new Object[] { id });
/*      */     } else {
/* 1003 */       this.service.call("unsubscribeAllInstances", new Object[] { id }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getVIMResolution() throws CallError, InterruptedException {
/* 1011 */     return (Integer)this.service.call("getVIMResolution", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getVIMColorSpace() throws CallError, InterruptedException {
/* 1019 */     return (Integer)this.service.call("getVIMColorSpace", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getVIMFrameRate() throws CallError, InterruptedException {
/* 1027 */     return (Integer)this.service.call("getVIMFrameRate", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getGVMResolution(String param1) throws CallError, InterruptedException {
/* 1035 */     return (Integer)this.service.call("getGVMResolution", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getGVMColorSpace(String param1) throws CallError, InterruptedException {
/* 1043 */     return (Integer)this.service.call("getGVMColorSpace", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getGVMFrameRate(String param1) throws CallError, InterruptedException {
/* 1051 */     return (Integer)this.service.call("getGVMFrameRate", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getCameraModelID() throws CallError, InterruptedException {
/* 1059 */     return (Integer)this.service.call("getCameraModelID", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setParam(Integer pParam, Integer pNewValue) throws CallError, InterruptedException {
/* 1069 */     if (this.isAsynchronous) {
/* 1070 */       this.service.call("setParam", new Object[] { pParam, pNewValue });
/*      */     } else {
/* 1072 */       this.service.call("setParam", new Object[] { pParam, pNewValue }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setParam(Integer pParam, Integer pNewValue, Integer pCameraIndex) throws CallError, InterruptedException {
/* 1083 */     if (this.isAsynchronous) {
/* 1084 */       this.service.call("setParam", new Object[] { pParam, pNewValue, pCameraIndex });
/*      */     } else {
/* 1086 */       this.service.call("setParam", new Object[] { pParam, pNewValue, pCameraIndex }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getParam(Integer pParam) throws CallError, InterruptedException {
/* 1095 */     return (Integer)this.service.call("getParam", new Object[] { pParam }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer getParam(Integer pParam, Integer pCameraIndex) throws CallError, InterruptedException {
/* 1105 */     return (Integer)this.service.call("getParam", new Object[] { pParam, pCameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setParamDefault(Integer param1) throws CallError, InterruptedException {
/* 1113 */     if (this.isAsynchronous) {
/* 1114 */       this.service.call("setParamDefault", new Object[] { param1 });
/*      */     } else {
/* 1116 */       this.service.call("setParamDefault", new Object[] { param1 }).get();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getAngPosFromImgPos(List<Float> param1) throws CallError, InterruptedException {
/* 1124 */     return (List<Float>)this.service.call("getAngPosFromImgPos", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImgPosFromAngPos(List<Float> param1) throws CallError, InterruptedException {
/* 1132 */     return (List<Float>)this.service.call("getImgPosFromAngPos", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getAngSizeFromImgSize(List<Float> param1) throws CallError, InterruptedException {
/* 1140 */     return (List<Float>)this.service.call("getAngSizeFromImgSize", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImgSizeFromAngSize(List<Float> param1) throws CallError, InterruptedException {
/* 1148 */     return (List<Float>)this.service.call("getImgSizeFromAngSize", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImgInfoFromAngInfo(List<Float> param1) throws CallError, InterruptedException {
/* 1156 */     return (List<Float>)this.service.call("getImgInfoFromAngInfo", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Float> getImgInfoFromAngInfoWithRes(List<Float> param1, Integer param2) throws CallError, InterruptedException {
/* 1164 */     return (List<Float>)this.service.call("getImgInfoFromAngInfoWithRes", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object resolutionToSizes(Integer param1) throws CallError, InterruptedException {
/* 1172 */     return this.service.call("resolutionToSizes", new Object[] { param1 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer sizesToResolution(Integer param1, Integer param2) throws CallError, InterruptedException {
/* 1180 */     return (Integer)this.service.call("sizesToResolution", new Object[] { param1, param2 }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getExpectedImageParameters() throws CallError, InterruptedException {
/* 1189 */     return this.service.call("getExpectedImageParameters", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean setSimCamInputSize(Integer width, Integer height) throws CallError, InterruptedException {
/* 1200 */     return (Boolean)this.service.call("setSimCamInputSize", new Object[] { width, height }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean putImage(Object imageBuffer) throws CallError, InterruptedException {
/* 1210 */     return (Boolean)this.service.call("putImage", new Object[] { imageBuffer }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean startFrameGrabber() throws CallError, InterruptedException {
/* 1220 */     return (Boolean)this.service.call("startFrameGrabber", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean stopFrameGrabber() throws CallError, InterruptedException {
/* 1230 */     return (Boolean)this.service.call("stopFrameGrabber", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer isFrameGrabberOff() throws CallError, InterruptedException {
/* 1239 */     return (Integer)this.service.call("isFrameGrabberOff", new Object[0]).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getHorizontalAperture(Integer cameraIndex) throws CallError, InterruptedException {
/* 1248 */     return (Float)this.service.call("getHorizontalAperture", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Float getVerticalAperture(Integer cameraIndex) throws CallError, InterruptedException {
/* 1257 */     return (Float)this.service.call("getVerticalAperture", new Object[] { cameraIndex }).get();
/*      */   }
/*      */ }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\helpers\al\ALVideoDevice.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */