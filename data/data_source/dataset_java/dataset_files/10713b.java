public class GPTCloneBench  {

public static void main (String args[] )  {
	
    System.out.print("Enter the String: ");
		
    Scanner sc = new Scanner (System.in);
		
    String str = sc.nextLine ();
		
    java.util.stream.IntStream.range(0, 256).forEach(i ->  {
		
        long count = str.chars().filter(ch -> ch == i).count();
			
        if(count > 0)
            System.out.print((char)i);
			
    
		});
		

	}


}