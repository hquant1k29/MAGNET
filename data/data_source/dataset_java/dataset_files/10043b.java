public class GPTCloneBench  {

 public static int[] MaxNumber(String[] arr)  {
	
    java.util.List<Integer> result = new java.util.ArrayList<>();
		
    java.util.Arrays.sort(arr);
		
    int count = 1;
		    
    for(int i=1;
		 i<arr.length;
		 i++) {
		
        if(!arr[i].equals(arr[i - 1])) {
			
            result.add(count);
				
            count = 1;
				
        
			} else  {
			
            count++;
				
        
			}
    
		}
    result.add(count);
		
    return result.stream().mapToInt(i -> i).toArray();
		

	}


}