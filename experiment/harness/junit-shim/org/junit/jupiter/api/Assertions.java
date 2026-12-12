package org.junit.jupiter.api;
import org.junit.jupiter.api.function.Executable;
import java.util.Objects;
public final class Assertions {
  static void fail(String m){ throw new AssertionError(m); }
  public static void assertEquals(double e,double a,double d){ if(!(Double.compare(e,a)==0 || Math.abs(e-a)<=d)) fail("expected "+e+" but was "+a); }
  public static void assertEquals(double e,double a,double d,String m){ assertEquals(e,a,d); }
  public static void assertEquals(double e,double a){ if(Double.compare(e,a)!=0) fail("expected "+e+" but was "+a); }
  public static void assertEquals(double e,double a,String m){ assertEquals(e,a); }
  public static void assertEquals(Object e,Object a){ if(!Objects.equals(e,a)) fail("expected "+e+" but was "+a); }
  public static void assertEquals(Object e,Object a,String m){ assertEquals(e,a); }
  public static void assertEquals(long e,long a){ if(e!=a) fail("expected "+e+" but was "+a); }
  public static void assertArrayEquals(double[] e,double[] a,double d){ if(e==null||a==null){ if(e!=a) fail("null"); return;} if(e.length!=a.length) fail("length "+e.length+" vs "+a.length); for(int i=0;i<e.length;i++) assertEquals(e[i],a[i],d); }
  public static void assertArrayEquals(double[] e,double[] a){ assertArrayEquals(e,a,0.0); }
  public static <T extends Throwable> T assertThrows(Class<T> t, Executable x){ try{ x.execute(); }catch(Throwable th){ if(t.isInstance(th)) return t.cast(th); fail("expected "+t.getSimpleName()+" but got "+th); } fail("expected "+t.getSimpleName()+" but nothing thrown"); return null; }
  public static <T extends Throwable> T assertThrows(Class<T> t, Executable x,String m){ return assertThrows(t,x); }
}
