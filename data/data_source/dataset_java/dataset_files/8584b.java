public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    for (;
		 N > 0;
		 N /= 2)  {
		
        if (N % 2 == 1)  {
			
            int temp = 0;
				
            while ((N /= 2) > 0 && N % 2 != 1)  {
				
                temp++;
					
            
				}
            result = Math.max(result, temp);
				
        
			}
    
		}
    return result;
		

	}


}