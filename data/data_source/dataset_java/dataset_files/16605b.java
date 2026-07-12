public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        char ch [] = str.toCharArray ();
			
        int[] charCount = new int[256];
			 
  
        for (int i = 0;
			 i < length;
			 i++)  {
			
            charCount[ch[i]]++;
				 
        
			}
            for (int i = 0;
			 i < 256;
			 i++)  {
			 
            if (charCount[i] != 0)  {
				 
                System.out.println("Number of Occurrence of " + (char)i +  
                        " is " + charCount[i]);
					 
            
				} 
        
			}
    
		}

	}


}