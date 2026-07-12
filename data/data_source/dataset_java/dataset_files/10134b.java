public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sum1 = 0;
		
    for (int i = 0;
		 i <= X;
		 i++)  {
		
        if (!set.add(A[i])) continue;
			
        sum1 += i;
			
        if (set.size() == X && sum1 == (X * (X + 1) / 2)) return i;
			
    
		}
    return -1;
		

	}


}