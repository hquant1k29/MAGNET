public class GPTCloneBench  {

 public static void duplication()  {
	
    Vector<Integer> vector = new Vector<>();
		
    while(vector.size() < 20) {
		
        int number = new Random().nextInt(100) + 1;
			
        if(!vector.contains(number)) {
			
            vector.add(number);
				
        
			}
    
		}
    int[] array = vector.stream().mapToInt(i->i).toArray();
		

	}


}