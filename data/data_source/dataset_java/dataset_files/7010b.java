public class GPTCloneBench  {

 public int solution(int K, int[] C)  {
	
    int [] array = C;
		
    int sum = 0;
		
    int target = K * (K + 1) / 2;
		
    Set<Integer> set = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        if (!set.contains(array[i]) && array[i] <= K)  {
			
            sum += array[i];
				
            if (sum == target)
                return i;
				
            set.add(array[i]);
				
        
			}
    
		}
    return -1;
		

	}


}