public class GPTCloneBench  {

 
public int solution ( final int X, final int [] A )  {
	
    int emptyIndexCount = 0;
		
    for ( int i = 0;
		 i <A.length;
		i ++ )  {
		
        if (A[i]<=X)  {
			
            if ( A [i] == emptyIndexCount + 1 )  {
				
                emptyIndexCount ++;
					
            
				}
            if ( emptyIndexCount == X )  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}