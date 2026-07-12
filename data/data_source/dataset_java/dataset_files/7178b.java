public class GPTCloneBench  {

 public int solution(int Y, int[] B)  {
	
    TreeSet<Integer> treeSet = new TreeSet<>();
		
    
    int sum = 0;
		
    int targetTotal = Y * (Y+1) / 2;
		
    
    for (int i = 0;
		 i < B.length;
		 i++)  {
		
      if (!treeSet.contains(B[i]) && B[i] <= Y)  {
			
        sum += B[i];
				
        if (sum == targetTotal)
          return i;
				
        
        treeSet.add(B[i]);
				
      
			}
    
		}
    return -1;
		

	}


}