public class GPTCloneBench  {

 public static void shuffleArray(int[] array)  {
	
    List<Integer> list = IntStream.of(array).boxed().collect(Collectors.toList());
		
    Collections.shuffle(list, new Random());
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        array[i] = list.get(i);
			
    
		}

	}


}