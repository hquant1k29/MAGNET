public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    SortedSet<Integer> set = new TreeSet<>();
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 1;
		 i <= X;
		 i++)  {
		
        sum1 += i;
			
        if (set.add(A[i - 1])) sum2 += A[i - 1];
			
        if (sum1 == sum2) return i;
			
    
		}
    return -1;
		

	}


}