public class GPTCloneBench  {

 public static void main (String[] inputParams)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner scn = new java.util.Scanner (System.in);
		
    String txt = scn.nextLine ();
		
    int [] ctArr = new int [256];
		
    for (char ch : txt.toCharArray()) ctArr[ch]++;
		
    for (int k = 0;
		 k < 256;
		 k ++) if (ctArr[k] > 0) System.out.printf("%s%s", (char)k, ctArr[k] > 1 ? ctArr[k] : "");
		

	}


}