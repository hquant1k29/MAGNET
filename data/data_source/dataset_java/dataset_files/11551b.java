public class GPTCloneBench  {

public static int solution(int X, int [] A) {
	
    int [] counter = new int[X+1];
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        counter[A[i]]++;
			
        if (counter[A[i]] == 1 && --X == 0)
            return i;
			
    
		}
    return -1;
		

	}


}