public class GPTCloneBench  {

public static void main(String[] args) {
	
    int[] array =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};      
    List<Integer> sortedList = IntStream.of(array)
            .boxed()
            .collect(Collectors.toList());
		
    Collections.sort(sortedList, Collections.reverseOrder());
		
    List<Integer> largestFive = sortedList.subList(0, 5);
		
    System.out.println("Largest 5 is: " + largestFive);
		

	}


}