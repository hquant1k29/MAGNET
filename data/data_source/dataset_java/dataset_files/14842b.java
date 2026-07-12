public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int arr[] = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    
    IntStream.range(0, arr.length)
        .peek(i -> System.out.print("Enter number " + (i + 1) + ": "))
        .map(i -> scan.nextInt())
        .forEach(n -> System.out.println("Number " + (Arrays.asList(arr).indexOf(n) + 1) + ": " + n));
		

	}


}