public class GPTCloneBench  {

 public static void duplication()  {
	
    int[] array = new int[20];
		
    HashSet<Integer> set = new HashSet<>();
		
    while (set.size() < 20)  {
		
        set.add(new Random().nextInt(100) + 1);
			
    
		}
    Iterator<Integer> iterator = set.iterator();
		
    for (int i = 0;
		 i < 20;
		 i++)  {
		
        array[i] = iterator.next();
			
    
		}

	}


}