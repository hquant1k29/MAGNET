public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int result = -1;
		
    boolean[] indices=new boolean[X+1];
		
    int foundXs=0;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(!indices[A[i]]) {
			
            indices[A[i]]=true;
				
            foundXs++;
				
            if(foundXs==X)  {
				
                result=i;
					
                break;
					
            
				}
        
			}
    
		}
    return result;
		

	}


}