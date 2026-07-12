public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
      int[] check = new int[X];
		
      int counter = 0;
		
      for(int i = 0;
		 i < A.length;
		 i++)  {
		
        int temp = A[i];
			
        if (temp <= X && check[temp - 1] == 0)  {
			
          check[temp - 1] = 1;
				
          counter++;
				
        
			}
        if(counter == X) return i;
			
      
		}
      return -1;
		

	}


}