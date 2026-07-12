public class GPTCloneBench  {

public void sort(int[] input)  {
	
    int[] sorted = Arrays.stream(input).sorted().toArray();
		
    Arrays.stream(sorted).forEach(i -> System.out.print(i + ","));
		

	}


}