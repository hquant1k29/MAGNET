public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
  HashSet<Integer> set = new HashSet<Integer>();
		
  int sum = 0;
		
  for (int i = 0;
		 i <= X;
		 ++i) 
      sum += i;
		
  for (int i = 0;
		 i < A.length;
		 ++i)
      if (set.add(A[i])) 
          if (sum -= A[i] == 0) 
              return i;
		
  return -1;
		

	}


}