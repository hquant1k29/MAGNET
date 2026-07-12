public class GPTCloneBench  {

public int maxBlock(String str)
 {
	
    int max = 0, count=0;
		
    char currChar =' ';
		
    int len = str.length();
		
    for(int i = 0;
		 i < len;
		 i++)
     {
		
        if(currChar == str.charAt(i))
         {
			
            count++;
				
            max = Math.max(count, max);
				
        
			}
        else
         {
			
            count = 1;
				
            currChar = str.charAt(i);
				
        
			}
    
		}
    return max;
		

	}


}