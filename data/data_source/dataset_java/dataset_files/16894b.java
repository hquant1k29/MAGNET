public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    int [] counter = new int [X + 1];
		
    int ans = -1;
		
    for(int i = 0;
		 i < A.length && ans == -1;
		 i++) {
		
        if(counter[A[i]]++ == 0 && --X == 0) ans = i;
			
    
		}
    return ans;
		

	}


}