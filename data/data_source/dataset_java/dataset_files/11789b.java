public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println("Enter the number of elements: ");
		
    List<Integer> numbers = new ArrayList<>();
		
    int n = sc.nextInt();
		
    System.out.println("Enter the elements: ");
		
    for(int i=0;
		 i<n;
		 i++) numbers.add(sc.nextInt());
		
    Integer max = numbers.stream().reduce(Integer.MIN_VALUE, Integer::max);
		
    Integer min = numbers.stream().reduce(Integer.MAX_VALUE, Integer::min);
		
    System.out.println("Highest value in the array: "+max);
		
    System.out.println("Lowest value in the array: "+min);
		

	}


}