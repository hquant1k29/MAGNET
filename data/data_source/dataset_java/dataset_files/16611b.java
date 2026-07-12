public class GPTCloneBench  {

public static void main (String[] args)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner sc = new java.util.Scanner (System.in);
		
    String input = sc.nextLine ();
		
    int [] counter = new int [256];
		
    input.chars().forEach(ch -> counter[ch]++);
		
    for (int val = 0;
		 val < 256;
		 val ++) if(counter[val]>0) System.out.print((char)val + (counter[val]>1 ? String.valueOf(counter[val]) : ""));
		

	}


}