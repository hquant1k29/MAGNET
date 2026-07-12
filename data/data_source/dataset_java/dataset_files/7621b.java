public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A [c];
		  
    int pos = c;
		
    for ( ;
		c < A.length;
		 c++)  {
		
        if (A[c]<x)  {
			
            x = A[c];
				
            pos=c;
				
        
			}
    
		}
    return pos;
		

	}


}