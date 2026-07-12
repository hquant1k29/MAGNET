public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    java.util.Set<Integer> values = java.util.concurrent.ConcurrentHashMap.newKeySet();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (values.add(A[i])) --X;
			
        if (X == 0) return i;
			
    
		}
    return -1;
		

	}


}