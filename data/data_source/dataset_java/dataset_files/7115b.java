public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> set = new HashSet<>();
		 
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		 i <= X;
		 i ++)  {
		
        sum1 += i;
			
    
		}
    for (int value : A)  {
		
        if (set.contains (value)) continue;
			
        set.add (value);
			
        sum2 += value;
			
        if (sum1 == sum2) return value;
			
    
		}
    return - 1;
		

	}


}