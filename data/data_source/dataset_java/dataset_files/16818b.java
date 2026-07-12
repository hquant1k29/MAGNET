public class GPTCloneBench  {

  public int solution(int X, int[] A)  {
	
    int wait = X;
		
    int[] arr = new int[X+1];
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(arr[A[i]]== 0)  {
			
            arr[A[i]]++;
				
            wait--;
				
        
			}
        if(wait == 0) return i;
			
    
		}
    return -1;
		

	}


}