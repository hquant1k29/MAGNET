public class GPTCloneBench  {

 public static void main (String[] command)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner inputScanner = new java.util.Scanner (System.in);
		
    String inputValue = inputScanner.nextLine ();
		
    int [] counts = new int [256];
		
    for (char character : inputValue.toCharArray()) counts[character]++;
		
    for (int i = 0;
		 i < 256;
		 i ++) if (counts[i] > 0) System.out.printf("%s%s", (char)i, counts[i] > 1 ? counts[i] : "");
		

	}


}