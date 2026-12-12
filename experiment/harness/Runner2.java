import java.lang.reflect.*; import java.util.*;
/** Runs selected JUnit-style @Test methods. Args: Class#method ... ; prints PASS/FAIL per test. */
public class Runner2 { public static void main(String[] a) throws Exception {
  for(String id: a){ String[] p=id.split("#"); Class<?> c=Class.forName(p[0]);
    Method m=c.getDeclaredMethod(p[1]); m.setAccessible(true);
    Constructor<?> k=c.getDeclaredConstructor(); k.setAccessible(true);
    try{ m.invoke(k.newInstance()); System.out.println("PASS\t"+id); }
    catch(InvocationTargetException e){ Throwable t=e.getCause();
      String msg=(t instanceof AssertionError? t.getMessage(): t.getClass().getSimpleName()+": "+t.getMessage());
      System.out.println("FAIL\t"+id+"\t"+String.valueOf(msg).replace('\n',' ')); } } } }
