public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int[] record = new int[X];
		
    int expectedSum = (1+X) * X / 2;
		
    int sum = 0;
		
    for(int sec = 0;
		 sec < A.length;
		 sec++) {
		
        int pos = A[sec];
			
        if (pos <= X && record[pos-1] == 0) {
			
            record[pos-1] = pos;
				
            sum += pos;
				
            if(sum == expectedSum) return sec;
				
        
			}
    
		}
    return -1;
		

	}


}