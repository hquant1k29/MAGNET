public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String str = "AAABBBBCC";
		
    int length = str.length ();
		
    StringBuilder sb = new StringBuilder ();
		
    int count = 0;
		
    char ch = ' ';
		
    for (int i = 0;
		 i < length;
		 i ++)  {
		
        if (str.charAt (i) != ch)  {
			
            if (count > 0)
                sb.append (ch + "" + count);
				
            ch = str.charAt (i);
				
            count = 1;
				 
        
			} else  {
			
            count ++;
				
        
			}
        if (i == length - 1)
            sb.append (ch + "" + count);
			
    
		}
    System.out.println (sb.toString ());
		

	}


}