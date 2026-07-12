public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
   HashSet<Integer> hashSet = new HashSet<>();
		
   for(int i=0;
		 i<A.length;
		 i++)  {
		
       if(hashSet.add(A[i]) && hashSet.size() == X)  {
			
           return i;
				
       
			}
   
		}
   return -1;
		

	}


}