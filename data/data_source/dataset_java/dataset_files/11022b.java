public class GPTCloneBench  {

public static int solution(int X, int[] A)  {
	
    int sum = 0, index = -1;
		
    int[] check = new int[100001];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (check[A[i] - 1] == 0)  {
			
            check[A[i] - 1] = 1;
				
            sum++;
				
        
			}
        if (sum == X)  {
			
            index = i;
				
            break;
				
        
			}
    
		}
    return index;
		

	}


}