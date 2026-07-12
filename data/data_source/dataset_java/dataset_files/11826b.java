public class GPTCloneBench  {

 public int solution (int [] A) {
	
    int min = Integer.MAX_VALUE, sum = 0, temp1 = 0, temp2 = 0;
		
    for(int j : A) sum+=j;
		
    for(int i = 0;
		 i < A.length - 1;
		 i++) {
		
        temp1 += A[i];
			
        temp2 = sum - temp1;
			
        min = Math.min(min, Math.abs(temp1-temp2));
			
    
		}
    return min;
		

	}


}