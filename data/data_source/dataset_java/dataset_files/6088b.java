public class GPTCloneBench  {

int findMIN (int [] A, int c)  {
	
    int position = c;
		
    int x = A [c];
		
    for (c;
		 c < A.length;
		 c++)  {
		
        if (x > A [c])  {
			 
            x = A [c];
				
            position = c;
				
        
			}
    
		}
    return position;
		 

	}


}