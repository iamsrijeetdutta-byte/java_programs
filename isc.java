import java.util.*;
class abd
{
    public static void main(String Arrs[])
    {
        Scanner sc= new Scanner (System.in);
        char ch=' ';
        String s,st1="",st2="",st3="",st;
        System.out.println("Enter the String");
        s =sc.nextLine();
        int i,t;
        t=s.length();
        if (t%2==0)
        {
          for (i=0;i<t/2;i++)      
            {
            ch=s.charAt(i);
                st1=  ch + st1 ;
            }
            for(i=t/2;i<t;i++)
            {
                ch=s.charAt(i);
                st2=  ch + st2 ; 
            }
        }
        else
        {
          for (i=0;i<(t/2);i++)      
                {
                ch=s.charAt(i);
                    st1=   ch + st1;
                }
        
        for(i=(t/2)+1;i<t;i++)
         {
             ch=s.charAt(i);
         st2=  ch + st2 ;
         }
         /*for(i=0;i< t;i++)
         {
            if (i==t/2);
            ch=s.charAt(i);
            st3= ch + st3;
         }*/
        st3= s.substring (t/2,t/2+1);
        }
         st= st1 +st3+ st2;
         System.out.println(st);
    }
}
