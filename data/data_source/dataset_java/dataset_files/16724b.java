public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    List<Integer> list = Arrays.stream(array).boxed().collect(Collectors.toList());
		
    Collections.shuffle(list);
		
    IntStream.range(0, list.size()).forEach(i -> array[i] = list.get(i));
		

	}


}