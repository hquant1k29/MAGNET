public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	 
    int x = A [c];
		
    int position = c;
		
    for (int i = c + 1;
		 i < A.length;
		 i++)  {
		 
        if (x > A [i])  {
			 
            x = A [i];
				
            position = i;
				 
        
			}
    
		}
    return position;
		 

	}


}