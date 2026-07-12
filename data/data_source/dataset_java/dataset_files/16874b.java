public class GPTCloneBench  {

 public int solution(int X, int[] A) {
	
    int N = A.length;
		
    boolean[] boolArr = new boolean[X + 1];
		// boolArr[0] won't be used 
    int time = -1;
		
    int i = 0;
		
    while (i < N)  {
		
        int v = A[i];
			
        if (v <= X && boolArr[v] == false)  {
			
            boolArr[v] = true;
				
            X--;
				
        
			}
        if (X == 0) time = i;
			 
        i++;
			
    
		}
    return time;
		

	}


}