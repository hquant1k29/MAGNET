public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A [c];
		
    int position = c;
		
    for (int i=c;
		 i<A.length;
		i++) {
		
        if (x > A [i])  {
			
            x = A [i];
				
            position = i;
				
        
			}
        if (i == A.length - 1)
          break;
			
    
		}
    return position;
		

	}


}