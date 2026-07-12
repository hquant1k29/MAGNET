public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    int uniqueCount = 0;
		
    int[] uniqueArr = new int[arr.length];
		
    outer : for(int i=0;
		i<arr.length;
		i++) {
		
        for(int j=0;
			j<uniqueCount;
			j++) {
			
            if(uniqueArr[j]==arr[i]) {
				
                continue outer;
					
            
				}     
        
			}
        uniqueArr[uniqueCount] = arr[i];
			
        uniqueCount++;
			
    
		}
    int[] whitelist = new int[uniqueCount];
		
    System.arraycopy(uniqueArr, 0, whitelist, 0, uniqueCount);
		
    return whitelist;
		

	}


}