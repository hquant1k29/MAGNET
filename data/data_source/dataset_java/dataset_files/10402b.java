public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int arr[] = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    
    IntStream.range(1, arr.length + 1)
        .peek(i -> System.out.print("Enter number " + i + ": "))
        .map(i -> scan.nextInt())
        .forEach(n -> System.out.println("Number " + (Arrays.asList(arr).indexOf(n) + 1) + ": " + n));
		

	}


}