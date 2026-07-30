
import java.io.*;
  class music
{
   void words_1() throws InterruptedException
   {
        System.out.println("\n");
      String[] music_line_1={"Ganga"," ke"," Kinare"," Beth"," Ke"};
       for(int i=0;i<=music_line_1.length-1;i++)
       {
         char[] sound_1=music_line_1[i].toCharArray();
           for(char music_words_1:sound_1)
           {
             System.out.print(music_words_1);
              Thread.sleep(100);
           }
       }
   }
     void words_2() throws InterruptedException
    {
      System.out.println("\n");
       String[] music_line_2={"     Kyo"," Roye"," Har"," Bat"," Me"," Bandeya"," Kya"," Laya"
                             ," Tha"," Sath"," Me"," Bandeya"," Jane"," Jo"," Chala"," Gya",
                              " Hai"," Kuch"," Nhi"," Tere"," Hath"," Me"," Bandeya"};
         for(int i=0;i<music_line_2.length;i++)
         {
           char[] sound_2= music_line_2[i].toCharArray();
           for(char music_words_2 : sound_2)
          {
           System.out.print(music_words_2);
           Thread.sleep(120);
        } 
     }
   }
      void words_3() throws InterruptedException
    {
       String[] music_line_3={"Kyo"," Roye"," Har"," Bat"," Me"," Bandeya"," Kya"," Laya"
                             ," Tha"," Sath"," Me"," Bandeya"," Jane"," Jo"," Chala"," Gya",
                              " Hai"," Kuch"," Nhi"," Tere"," Hath"," Me"," Bandeya"};
            System.out.println("\n");
         for(int i=0;i<music_line_3.length;i++)
         {
           char[] sound_3= music_line_3[i].toCharArray();
           for(char music_words_3 : sound_3)
          {
           System.out.print(music_words_3);
           Thread.sleep(160);
        } 
     }
     System.out.println("\n \n");
   }
  }

  public class music_1
{
  public static void main(String[] args)  throws InterruptedException
    
  
  {
     music mc=new music();
         mc.words_1();
         mc.words_2(); 
         mc.words_3(); 
  } 
}
