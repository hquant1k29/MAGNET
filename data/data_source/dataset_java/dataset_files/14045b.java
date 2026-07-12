public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> inputList = Arrays.asList(33, 55, 13, 46, 87, 42, 10, 34, 43, 56);
		
    inputList.sort(Collections.reverseOrder());
		
    System.out.println("Largest 5 is: " + inputList.subList(0, 5));
		

	}


}