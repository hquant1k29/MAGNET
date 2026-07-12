public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    List<Integer> listOfArray = Arrays.stream(array).boxed().collect(Collectors.toList());
		
    Collections.sort(listOfArray, Collections.reverseOrder());
		
    listOfArray.subList(0, 5).forEach(e -> System.out.println("Largest 5: " + e));
		
    System.out.println("Largest is: " + listOfArray.get(0));
		

	}


}