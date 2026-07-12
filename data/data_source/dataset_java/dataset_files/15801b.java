public class GPTCloneBench  {

public static int[] removeDuplicates(int[] arr)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		
    
    for(int i : arr) {
		
        if(!list.contains(i)) {
			
            list.add(i);
				
        
			}
    
		}
    return list.stream().mapToInt(i->i).toArray();
		

	}


}