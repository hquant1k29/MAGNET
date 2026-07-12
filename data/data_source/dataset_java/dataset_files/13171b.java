public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    Arrays.asList(array)
          .stream()
          .collect(Collectors.collectingAndThen(Collectors.toList(), collected ->  {
		
              Collections.shuffle(collected);
			
              return collected.stream().mapToInt(Integer::intValue).toArray();
			
    
		}));
		

	}


}