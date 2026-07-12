public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int size = A.length;
		
    Boolean[] check = new Boolean[X];
		
    int counter = 0;
		
    int result =-1;
		    for (int j = 0;
		 j < size;
		 j++)  {
		
        int tempElement = A[j];
			
        if (tempElement <= X && check[tempElement-1] == false)  {
			
            counter++;
				
            check[tempElement-1] = true;
				
            if (counter == X)  {
				
                result = j;
					
                break;
					
            
				}
        
			}
    
		}
    return result;
		

	}


}