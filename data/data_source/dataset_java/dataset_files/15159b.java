public class GPTCloneBench  {

 public static void duplication()  {
	
    TreeSet<Integer> set = new TreeSet<>();
		
    while (set.size() < 20)  {
		
        set.add(new Random().nextInt(100) + 1);
			
    
		}
    int[] array = set.stream().mapToInt(i->i).toArray();
		

	}


}