public class GPTCloneBench  {

 public static int mode (int [][] arr)  {
	
    LinkedList<Integer> list = new LinkedList<>();
		
    for(int[] a : arr) {
		
        for(int n : a) {
			
            list.add(n);
				
        
			}
    
		}
    int[] vector = new int[list.size()];
		
    for(int i = 0;
		 i < vector.length;
		 i++) {
		
        vector[i] = list.get(i);
			
    
		}

	}


}