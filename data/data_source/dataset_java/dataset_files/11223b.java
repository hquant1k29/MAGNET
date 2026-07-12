public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    int found = 0;
		
    for (int i = 0;
		
        i < A.length;
		 i ++) 
            if(A[i] <= X && ++found == X) return i;
		
    return -1;
		

	}


}