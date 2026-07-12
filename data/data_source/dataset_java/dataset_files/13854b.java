public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    List<Integer> numbersList = IntStream.of(array).boxed().collect(Collectors.toList());
		
    Collections.shuffle(numbersList);
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        array[i] = numbersList.get(i);
			
    
		}

	}


}