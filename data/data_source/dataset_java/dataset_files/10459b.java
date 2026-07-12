public class GPTCloneBench  {

 public static int [] MaxNumber (String [] arr)  {
	
    java.util.List<Integer> numList = new java.util.ArrayList<>();
		
    int count=1;
		
    for(int i=0;
		 i<arr.length-1;
		 i++) {
		
        if(arr[i].equals(arr[i+1])) {
			
            count++;
				
        
			}else {
			
            numList.add(count);
				
            count=1;
				
        
			}
    
		}
    numList.add(count);
		
    return numList.stream().mapToInt(i->i).toArray();
		

	}


}