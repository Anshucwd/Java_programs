 import java.util.*;
 import java.io.*;

 //CHILD CLASS
class Bank_detail implements Serializable 
{
   int account_number=60881;
 transient int UPI_password =336699;
  int Account_login_password=123456;
  int acc_num;
  int Acc_login_password;

 void bank_dtaile()
  {
  
    if(acc_num==account_number)
    {
      
        if(Account_login_password==Acc_login_password)
         {
            System.out.println("....Welcome to Our Profile....");
            System.out.println("....Your Information....");
            System.out.println("Your-Name=->Anshu Yadav");
            System.out.println("Your-Father's name->=Shyamveer");
            System.out.println("Your-Mother's name->=Rativa Devi");
            System.out.println("Your-Addresh->=N.S.K Firozabad");
            System.out.println("Your-Phone_Number-> 9259145932");
            System.out.println("Your-Gmail->=anshucwd@gmail.com");
            System.out.println("Your-UPI Password->=" + UPI_password);   
            System.out.println("Your-Account_login_Password->=" + Account_login_password);   
        }
        else 
        {
          System.out.println("Your Password is Incorrect");
        }
    }
   else
    {
      System.out.println("Account Number is Incorrect");
    }

  }
}

class Asnh
{
   int acc_num;
  int Acc_login_password;
  void xyr()
  {
    System.out.println("Enter starting 5 digit of your Account Number");
    Scanner input=new Scanner(System.in);
    int acc_num=input.nextInt();   
    System.out.println("Enter Account login password");
    int Acc_login_password=input.nextInt(); 
       
      
  }
} 

// MAIN CLASS 
public class Bank_Info 
{
  public static void main(String... args)
  {   
    Asnh a=new Asnh();
    a.xyr();
     try
     { 
       Bank_detail BD= new Bank_detail();
       FileOutputStream fos=new FileOutputStream("ABC.txt");
       ObjectOutputStream oos=new ObjectOutputStream(fos); 
       oos.writeObject(BD);
       fos.close();
       oos.close();
       FileInputStream fis=new FileInputStream("ABC.txt");
       ObjectInputStream ois= new ObjectInputStream(fis);
       Bank_detail BD2 = (Bank_detail)ois.readObject();
       fis.close();
       ois.close();
       Thread.sleep(5000);  // 5 seconds delay code  
       BD2.bank_dtaile();
     }

      catch(FileNotFoundException e){}
      catch(IOException e){}
      catch(ClassNotFoundException e){}
      catch(InterruptedException e){}
    
   }

}
