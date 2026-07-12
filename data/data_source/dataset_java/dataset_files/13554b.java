public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new LinkedHashSet<>();
		
    int sum1 = 0, sum2 = X * (X + 1) / 2;
		
    for (int i = 0;
		 i <= X;
		 i++)  {
		
        sum1 += i;
			
    
		}
    for (int i : A)  {
		
        if (!set.add(i))  {
			
            continue;
				
        
			}
        sum1 -= i;
			
        if (sum1 == 0)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}