public class GPTCloneBench  {

 public static void main (String...entry)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner s = new java.util.Scanner (System.in);
		
    String s1 = s.nextLine ();
		
    int [] count = new int [256];
		
    for (char ch : s1.toCharArray()) count[ch]++;
		
    for (int i = 0;
		 i < 256;
		 i ++) if (count[i] > 0) System.out.printf("%s%s", (char)i, count[i] > 1 ? count[i] : "");
		

	}


}