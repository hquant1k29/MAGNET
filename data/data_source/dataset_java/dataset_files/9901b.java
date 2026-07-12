public class GPTCloneBench  {

int findMIN (int [] A, int c)  {
	
    int position = c;
		
    int x = A [c];
		
    for (int i=c;
		 i<A.length;
		 i++)  {
		
        if (A [i] < x)  {
			
            x = A [i];
				
            position = i;
				
        
			}
    
		}
    return position;
		

	}


}