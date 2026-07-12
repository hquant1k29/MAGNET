public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.List<Integer> arrList = java.util.Arrays.asList(9, 5, 4, 3, 2, 1, 34, 53);
		
    int value = 4;
		
    arrList.stream()
            .filter(num -> num <= value)
            .forEach(num -> System.out.println("B = " + num));
		
    arrList.stream()
            .filter(num -> num > value)
            .forEach(num -> System.out.println("C = " + num));
		

	}


}