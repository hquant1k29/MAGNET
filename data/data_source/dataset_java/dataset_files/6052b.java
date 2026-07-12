public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Hashtable<Integer, Integer> htbl = new Hashtable<Integer, Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X) htbl.put(A[i], A[i]);
			
        if (htbl.size() == X) return i;
			
    
		}
    return -1;
		

	}


}