public class GPTCloneBench  {

 public static int solution(int X, int [] A)  {
	
   int ans = -1;
		
   Set<Integer> s = new HashSet<>();
		
   for(int i=0;
		 i<A.length;
		 i++)  {
		
       if (!s.contains(A[i]))
           s.add(A[i]);
			
       if (s.size() == X)
           return i;
			
   
		}
   return ans;
		   

	}


}