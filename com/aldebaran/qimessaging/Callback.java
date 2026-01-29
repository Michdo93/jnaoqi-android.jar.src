package com.aldebaran.qimessaging;

public interface Callback<T> {
  void onSuccess(Future<T> paramFuture, java.lang.Object[] paramArrayOfObject);
  
  void onFailure(Future<T> paramFuture, java.lang.Object[] paramArrayOfObject);
  
  void onComplete(Future<T> paramFuture, java.lang.Object[] paramArrayOfObject);
}


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\Callback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */