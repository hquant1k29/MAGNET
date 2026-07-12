public class GPTCloneBench  {

public static int solution(int X, int [] A)  {
	
    int answer = -1;
		
    ArrayList<Integer> arrayList = new ArrayList<>();
		
    for(int i = 0;
		 i < A.length;
		 i ++) {
		
        if(!arrayList.contains(A[i])) {
			
            arrayList.add(A[i]);
				
            if(arrayList.size() == X)
                return i;
				
        
			}
    
		}
    return answer;
		

	}


}