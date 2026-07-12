public class GPTCloneBench  {

 public static void duplication()  {
	
    List<Integer> list = new ArrayList<>();
		
    while (list.size() < 20)  {
		
        int num = new Random().nextInt(100) + 1;
			
        if (!list.contains(num))  {
			
            list.add(num);
				
        
			}
    
		}
    int[] array = list.stream().mapToInt(i->i).toArray();
		

	}


}