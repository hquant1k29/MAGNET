public class GPTCloneBench  {

 public int solution(int N, int[] A)  {
	
    int[] arr = A;
		
    int totalSum = 0;
		
    int targetN = N;
		
    int requiredSum = targetN * (targetN + 1) / 2;
		
    HashSet<Integer> hashSet = new HashSet<>();
		
    
    for (int index = 0;
		 index < arr.length;
		 index++)  {
		
      if (arr[index] <= targetN && !hashSet.contains(arr[index]))  {
			
        totalSum += arr[index];
				
        if (totalSum == requiredSum)
          return index;
				
        
        hashSet.add(arr[index]);
				
      
			}
    
		}
    return -1;
		

	}


}