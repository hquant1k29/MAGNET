public class GPTCloneBench  {

public int solution (int N)  {
	
    int binary = Integer.parseInt (Integer.toString (N, 2));
		
    int largestGap = 0;
		
    for (int i = 1, gap = 0;
		
    i < bin.length ();
		 i ++)  {
		
        while (i < bin.length () && bin.charAt (i) == '0')  {
			
            i ++;
				
            gap ++;
				
        
			}
        if (gap > largestGap && i < bin.length ())  {
			
            largestGap = gap;
				
        
			}
        gap = 0;
			
    
		}
    return largestGap;
		

	}


}