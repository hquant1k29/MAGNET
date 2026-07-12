public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int min=A[c];
		
    int position = c;
		
    for(int i=c+1;
		 i<A.length;
		 i++) {
		
        if (A[i] < min) {
			
            min = A[i];
				
            position = i;
				
        
			}
    
		}
    return position;
		

	}


}