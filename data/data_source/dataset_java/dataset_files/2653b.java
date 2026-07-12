public class GPTCloneBench  {

 
public int solution (int N)  {
	
    String binStr = Integer.toString (N, 2);
		
    int largestGap = 0;
		
    for (int i = 1, gap = 0;
		
    i < binStr.length ();
		 i ++)  {
		
        while (i < binStr.length () && binStr.charAt (i) == '0')  {
			
            gap ++;
				
            i ++;
				
        
			}
        if (gap > largestGap && i < binStr.length ())  {
			
            largestGap = gap;
				
        
			}
        gap = 0;
			
    
		}
    return largestGap;
		

	}


}