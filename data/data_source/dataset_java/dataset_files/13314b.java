public class GPTCloneBench  {

 public static void duplication()  {
	
    LinkedHashSet<Integer> set = new LinkedHashSet<>();
		
    while (set.size() < 20)  {
		
        set.add(new Random().nextInt(100) + 1);
			
    
		}
    int[] array = set.stream().mapToInt(i->i).toArray();
		

	}


}