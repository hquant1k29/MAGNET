public class GPTCloneBench  {

public static int solution(int X, int[] A)  {
	
    boolean[] leaves = new boolean[X+1];
		
    int leafCount = 0;
		
    for(int i=0;
		 i<A.length;
		 i++)  {
		
        if(!leaves[A[i]]) {
			
            leaves[A[i]] = true;
				
            leafCount += 1;
				
        
			}
        if(leafCount==X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}