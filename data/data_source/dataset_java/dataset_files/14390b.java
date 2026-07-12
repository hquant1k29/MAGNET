public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    Arrays.stream(array)
          .boxed()
          .collect(Collectors.collectingAndThen(Collectors.toList(), collected ->  {
		
              Collections.shuffle(collected);
			
              return collected.stream().mapToInt(Integer::intValue).toArray();
			
    
		}));
		

	}


}