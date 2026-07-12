public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> arr = new ArrayList<>();
		
    Scanner scan = new Scanner(System.in);
		
    IntStream.range(0, 5)
        .forEach(i ->  {
		
            System.out.print("Enter number " + (i + 1) + ": ");
			
            arr.add(scan.nextInt());
			
        
		});
		
    arr.forEach(n -> System.out.println("Number " + (arr.indexOf(n) + 1) + ": " + n));
		

	}


}