public class GPTCloneBench  {

 public static void main (String[] vargs)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner scn = new java.util.Scanner (System.in);
		
    String txt = scn.nextLine ();
		
    int [] countArr = new int [256];
		
    for (char ch : txt.toCharArray()) countArr[ch]++;
		
    for (int i = 0;
		 i < 256;
		 i ++) if (countArr[i] > 0) System.out.print((char)i  + (countArr[i] > 1 ? String.valueOf(countArr[i]) : ""));
		

	}


}