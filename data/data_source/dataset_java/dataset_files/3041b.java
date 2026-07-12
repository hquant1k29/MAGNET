public class GPTCloneBench  {

 static int findMIN (int [] A, int c)  {
	
    int x = A [c];
		
    int position = c;
		
    for (int i=A.length-1;
		 i>=c;
		 i--) {
		
        if (x > A [i])  {
			
            x = A [i];
				
            position = i;
				
        
			}
    
		}
    return position;
		

	}


}