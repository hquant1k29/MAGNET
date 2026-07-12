public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        char ch [] = str.toCharArray ();
			
        Arrays.sort (ch);
			
        int i = 0;
			
        while (i < length)  {
			 
            int count = 1;
				
            while (i < length - 1 && ch[i] == ch[i+1]) 
             {
				 
                count++;
					 
                i++;
					 
            
				}
            System.out.println("Number of Occurrence of '" + ch[i] + "' is: " + count);
				 
            i++;
				 
        
			}
  
    
		}

	}


}