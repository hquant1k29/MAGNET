public class GPTCloneBench  {

public int solution (int X, int[] A)  {
	
    int chk = 0;
		
    int[] flag = new int[X+1];
		
    for(int i=0 ;
		 i<A.length ;
		 i++) {
		
        if(flag[A[i]] == 0) {
			
            flag[A[i]]++;
				
            chk++;
				
        
			}
        if(chk == X) return i;
			
    
		}
    return -1;
		

	}


}