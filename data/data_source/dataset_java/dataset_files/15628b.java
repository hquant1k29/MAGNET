public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        char ch [] = str.toCharArray ();
			
        int currentIndex = 0;
			
        while (currentIndex < length)  {
			
            int nextIndex = str.indexOf(ch[currentIndex], currentIndex + 1);
				
            int count = 1;
				
            while (nextIndex != -1)  {
				
                count++;
					
                currentIndex = nextIndex;
					
                nextIndex = str.indexOf(ch[currentIndex], nextIndex + 1);
					
            
				}
            System.out.println("Number of Occurrence of '" + ch[currentIndex] + "' is: " + count);
				 
            currentIndex++;
				
        
			}
    
		}

	}


}