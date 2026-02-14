public class BinaryCombinations {

    public static void binary(String str,int index,String res)
    {
        if(res.length()==4)
        {
            System.out.println(res);
            return;
        }
        else
        {

               if(index<str.length())
               {

                   
                
                   binary(str, index+1, res+str.charAt(index));
            
                    binary(str, index+1,res);
               }

                
               
            
        }
    }
    
    
    


    public static void main(String args[])
    {
        String str="01";
        String res="";
        binary(str, 0,res);

    }
    
}
