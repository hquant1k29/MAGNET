public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A[c];
		
    int position = c;
		
    while (c < A.length)  {
		
        if (x > A[c+1])  {
			
            x = A[c+1];
				
            position = c+1;
				
        
			}
        c++;
			
    
		}
    return position;
		

	}


}