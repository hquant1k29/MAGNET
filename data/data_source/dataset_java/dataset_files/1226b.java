public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A[c];
		
    int position = c;
		
    for (int idx = c;
		 idx < A.length;
		 idx++)  {
		
        if (x > A[idx])  {
			
            x = A[idx];
				
            position = idx;
				
        
			}
    
		}
    return position;
		

	}


}