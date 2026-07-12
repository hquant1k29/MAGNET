public class GPTCloneBench  {

 
public int solution (int N)  {
	
    int bNum = Integer.parseInt (Integer.toString (N, 2));
		
    int largestGap = 0;
		
    for (int pos = 1, gap = 0;
		
    pos < bNum.length ();
		 pos ++)  {
		
        while (pos < bNum.length () && bNum.charAt (pos) == '0')  {
			
            pos ++;
				
            gap ++;
				
        
			}
        if (gap > largestGap && pos < bNum.length ())  {
			
            largestGap = gap;
				
        
			}
        gap = 0;
			
    
		}
    return largestGap;
		

	}


}