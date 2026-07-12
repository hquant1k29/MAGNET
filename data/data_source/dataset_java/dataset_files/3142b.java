public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<Integer>();
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		 i <= X;
		 i++)  {
		
        sum1 += Math.pow(i, 3);
			
    
		}
    for (int i = 0;
		 i <A.length;
		 i++)  {
		
        if (set.contains(A[i]))continue;
			
        set.add(A[i]);
			
        sum2 += Math.pow(A[i], 3);
			
        if (sum1 == sum2) return i;
			
    
		}
    return -1;
		

	}


}