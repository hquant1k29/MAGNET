public class GPTCloneBench  {

public void sort(int[] input)  {
	
    List<Integer> list = Arrays.stream(input).boxed().collect(Collectors.toList());
		
    Collections.sort(list);
		
    list.forEach(i -> System.out.print(i + ","));
		

	}


}