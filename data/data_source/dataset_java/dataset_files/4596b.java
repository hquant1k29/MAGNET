public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A[c];
		
    int position = c;
		
    for (int i = c;
		 i < A.length-1;
		 i++)  {
		
        if (x > A[i])  {
			
            x = A[i];
				
            position = i;
				
        
			}
    
		}
    return position;
		

	}


}