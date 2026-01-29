/* 1 */ package com.aldebaran.qimessaging;public class Tuple2<T0, T1> extends Tuple { public T0 var0 = null; public T1 var1 = null;
/*   */   public Tuple2() {}
/*   */   public <T> T get(int i) throws IndexOutOfBoundsException, ClassCastException, IllegalArgumentException, IllegalAccessException {
/* 4 */     return super.get(i);
/*   */   }
/*   */   public Tuple2(T0 arg0, T1 arg1) {}
/*   */   
/*   */   public <T> void set(int index, T value) throws IllegalArgumentException, IllegalAccessException {
/* 9 */     super.set(index, value);
/*   */   } }


/* Location:              D:\SDKs\jnaoqi-android.jar!\com\aldebaran\qimessaging\Tuple2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */