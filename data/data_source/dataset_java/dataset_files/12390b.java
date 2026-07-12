public class GPTCloneBench  {

 public static void shuffleArray(int[] array)  {
	
    List<Integer> shuffleList = Arrays.stream(array)
            .boxed()
            .collect(Collectors.toList());
		
    Collections.shuffle(shuffleList);
		
    IntStream.range(0, shuffleList.size())
            .forEach(i -> array[i] = shuffleList.get(i));
		

	}


}