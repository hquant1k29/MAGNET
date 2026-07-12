public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    int [] num = new int [X + 1];
		
    int total = 0;
		
    for (int cnt = 0;
		 cnt < A.length;
		 cnt ++)  {
		
        if (num[A[cnt]] == 0)  {
			
            num[A[cnt]] = 1;
				
            total++;
				
            if (total == X) return cnt;
				
        
			}
    
		}
    return -1;
		

	}


}