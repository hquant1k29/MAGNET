public class GPTCloneBench  {

public static void main(String[] args) {
	
    int[] array =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};
    List<Integer> list = Arrays.stream(array).boxed().collect(Collectors.toList());
		
    Collections.sort(list, Collections.reverseOrder());
		
    System.out.println("Largest 5 is: " + list.subList(0, 5));
		

	}


}