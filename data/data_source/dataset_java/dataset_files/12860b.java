public class GPTCloneBench  {

 public static int solution(int X, int [] A)  {
	
   int ans = -1;
		
   Set<Integer> set = new HashSet<>();
		
   for(int i=0;
		 i<A.length;
		 i++)  {
		
       if (!set.contains(A[i]))
           set.add(A[i]);
			
       if (set.size() == X)
           return i;
			
   
		}
   return ans;
		

	}


}