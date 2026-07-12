public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        char ch [] = str.toCharArray ();
			 
        Arrays.sort(ch);
			
        int i = 0;
			
        int start = 0;
			
        int counter = 0;
			
        while (i < length)  {
			 
            if (i < length - 1 && ch[i] == ch[i + 1]) 
             {
				 
                counter++;
					 
            
				} 
            else  {
				 
                System.out.println("Number of Occurrence of '" + ch[i] + "' is: " + (counter+1));
					 
  
                start = i + 1;
					 
                counter = 0;
					 
            
				} 
            i++;
				
        
			}
  
    
		}

	}


}