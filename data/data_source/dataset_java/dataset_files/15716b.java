public class GPTCloneBench  {

 public static void main (String...params)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner scan = new java.util.Scanner (System.in);
		
    String inp = scan.nextLine ();
		
    int [] freq = new int [256];
		
    inp.chars().forEach(c -> freq[c]++);
		
    java.util.stream.IntStream.range(0,256).filter(x -> freq[x] > 0).mapToObj(x -> (char)x + (freq[x] > 1 ? String.valueOf(freq[x]) : "")).forEach(System.out::print);
		

	}


}