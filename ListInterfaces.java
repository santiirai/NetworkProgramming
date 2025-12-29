// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.net.NetworkInterface;
import java.util.Enumeration;

public class ListInterfaces {
   public ListInterfaces() {
   }

   public static void main(String[] var0) throws Exception {
      Enumeration var1 = NetworkInterface.getNetworkInterfaces();

      while(var1.hasMoreElements()) {
         NetworkInterface var2 = (NetworkInterface)var1.nextElement();
         System.out.println("Interface: " + var2.getName());
      }

   }
}
