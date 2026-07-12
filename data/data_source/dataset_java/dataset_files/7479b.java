public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A[c];
		
    int position = c;
		
    for (int i = c;
		 i < A.length;
		 i++)  {
		
        if (x > A[i] && i != A.length)  {
			
            x = A[i];
				
            position = i;
				
        
			}
    
		}
    return position;
		

	}


}