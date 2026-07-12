public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A [c];
		
    int position = c;
		
    for (;
		 c<A.length;
		c++) {
		
        if (x > A [c])  {
			
            x = A [c];
				
            position = c;
				
        
			}
    
		}
    return position;
		

	}


}