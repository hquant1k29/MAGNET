public class GPTCloneBench  {

public static int solution(int X, int[] A)  {
	
    int[] count = new int[X];
		
    try  {
		
        for (int i = 0;
			 i < A.length;
			 i++)  {
			
            count[A[i] - 1]++;
				
            if (i >= X - 1)  {
				
                for (int j = 0;
					 j < count.length;
					 j++)  {
					
                    if (count[j] == 0) break;
						
                    if (j == count.length - 1) return i;
						
                
					}
            
				}
        
			}
    
		} catch (ArrayIndexOutOfBoundsException e)  {
		
    
		}
    return -1;
		

	}


}