public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    List<Integer> res = new ArrayList<>();
		
    for (int n : arr)  {
		
        if (!res.contains(n))  {
			
            res.add(n);
				
        
			}
    
		}
    int[] resArray = new int[res.size()];
		
    for (int i = 0;
		 i < res.size();
		 i++)  {
		
        resArray[i] = res.get(i);
			
    
		}
    return resArray;
		

	}


}