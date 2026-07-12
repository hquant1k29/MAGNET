public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.print("Enter array length: ");
		
    List<Integer> list = IntStream.range(0, sc.nextInt()).map(i ->  {
		
        System.out.print("Enter element: ");
			
        return sc.nextInt();
			
    
		}).boxed().collect(Collectors.toList());
		
    System.out.println("Highest Value in array: " + Collections.max(list));
		
    System.out.println("Smallest Value in array: " + Collections.min(list));
		

	}


}