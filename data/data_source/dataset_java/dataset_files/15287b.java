public class GPTCloneBench  {

 public static void main (String...arg)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner scanner = new java.util.Scanner (System.in);
		
    String text = scanner.nextLine ();
		
    int [] frequency = new int [256];
		
    for (char c : text.toCharArray()) frequency[c]++;
		
    java.util.stream.IntStream.range(0,256).filter(i -> frequency[i] > 0).forEach(i -> System.out.print((char)i + (frequency[i] > 1 ? frequency[i] : "")));
		

	}


}