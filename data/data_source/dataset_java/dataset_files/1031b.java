public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
	int N = a.length;
		
	for (int i = 0;
		 i < N;
		 i++)  {
		
		int r = i + (int) (Math.random() * (N - i));
			
		Object swap = a[r];
			
		a[r] = a[i];
			
		a[i] = swap;
			
	
		}

	}


}