public class GPTCloneBench  {

 public static void main (String[] args)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner sc = new java.util.Scanner (System.in);
		
    String str = sc.nextLine ();
		
    int [] count = new int [256];
		
    str.chars().forEach(c -> count[c]++);
		
    for (int i = 0;
		 i < 256;
		 i ++) if (count[i] > 0) System.out.printf("%s%s", (char)i, count[i] > 1 ? count[i] : "");
		

	}


}