public class GPTCloneBench  {

 public static void shuffleArray(int[] array)  {
	
    List<Integer> intList = Arrays.stream(array)
            .boxed()
            .collect(Collectors.toList());
		
    Collections.shuffle(intList);
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        array[i] = intList.get(i);
			
    
		}

	}


}