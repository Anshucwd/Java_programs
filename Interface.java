// interface Anshu
// {
//     public static void yadav()
//     {
//         System.out.println("Anshu yadav");
//     }
//     public static void Ashu()
//     {
//    System.out.println("Ashu yadav");
//     }
//     public static void Amit()
//     {
//         System.out.println("Amit yadav");
//     }
// }

// public class Interface implements Anshu
// {
//     public static void main(String... args)
//     {
//         Anshu.yadav();
//         Anshu.Ashu();       
//         Anshu.Amit();
//     }
// }



// Serializable marker interface



// import java.io.Serializable;
// class Anshu_Family implements Serializable
// {
//     String f_name="Shyam veer";
//     String M_name="Ravita devi";
//     String B_name="Harish and GunGun";
//     String S_name="Arna and Sushma";
// }
// public class Interface
// {
//     public static void main(String... args)
//     {
//        Anshu_Family af=new Anshu_Family();
//        System.out.println("\nFather name="+af.f_name+"\nMummy name="+af.M_name+"\nBhaiya and Bhabhi="+af.B_name+"\nSister="+af.S_name);
//     }
// }



// Cloneable



// import java.lang.Cloneable;
// class Home_key implements Cloneable
// {
//    String key_Compnay="Pinky";
//    public Object clone() throws CloneNotSupportedException  
// {
//     return super.clone();   
// }
// }
// public class Interface 
// {
//  public static void main(String... args) throws CloneNotSupportedException
      
//   {
//      Home_key hk_1=new Home_key();
//      Home_key hk_2=(Home_key)hk_1.clone();
//      System.out.println(hk_2.key_Compnay);
//   }
// }



// RandomAccess

// import java.util.*;
// public class Interface implements RandomAccess
// {
//  public static void main(String... args)
//    {
//      ArrayList<Integer> list=new ArrayList<>(); 
//      list.add(10);
//      list.add(20);
//      list.add(30);
//      list.add(40);
//      list.add(50);
//      list.add(60);
//      list.add(70);
//      System.out.println(list.get(2));
//    }
// }



 //Adapter class
 interface Anshu
 {
    public void self();
    public void Amit();
    public void Ashu();
    public void munna();
    public void pk();
 }
 class AnshuAdapter implements Anshu
 {  
    public void self(){}
    public void Amit(){}
    public void Ashu(){}
    public void munna(){}
    public void pk(){}
 }
 class  AnshuAdapter_1 extends AnshuAdapter
 {
public void self()
{
 System.out.println("Anshu yadav");
}
  public void Amit()
  {
   System.out.println("Amit yadav");
  }
 }

public class Interface extends  AnshuAdapter_1
{
public static void main(String...args)
{
    AnshuAdapter_1 a= new  AnshuAdapter_1();
   a.self();
   a.Amit();
}
}

