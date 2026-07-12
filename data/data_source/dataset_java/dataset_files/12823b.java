public class GPTCloneBench  {

 public static void duplication() {
	
    List<Integer> list = IntStream.rangeClosed(1, 100).boxed().collect(Collectors.toList());
		
    Collections.shuffle(list);
		
    int[] array = list.stream().limit(20).mapToInt(i->i).toArray();
		

	}


}