public class GPTCloneBench  {

public static void main(String[] a)  {
	
    System.out.print("Enter your string: ");
		
    Scanner scan = new Scanner(System.in);
		
    String input = scan.nextLine();
		
    int[] arr = new int[256];
		
    input.chars().forEach(ch -> arr[ch]++);
		
    IntStream.range(0, 256).filter(idx -> arr[idx] > 0).forEach(idx -> 
    System.out.print((char) idx + (arr[idx] == 1 ? "" : arr[idx])));
		

	}


}