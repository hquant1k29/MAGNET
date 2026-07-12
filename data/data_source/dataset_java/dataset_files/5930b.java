public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    int start = 0, end = 0, cnt = 0;
		
    if (f.length == 0)
        return 0;
		
    for (int i = 1;
		 
    i < f.length;
		 i ++)  {
		
        if (f[i - 1] != 0 && f[i] == 0)  {
			
            start = i;
				
        
			} else if (f[i - 1] == 0 && f[i] != 0) {
			
            end = i;
				
        
			}
        if (start > 0 && end > 0)
            cnt += end - start;
			
    
		}
    return cnt;
		

	} 


}