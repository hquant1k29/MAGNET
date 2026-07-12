public class GPTCloneBench  {

 public static void main (String[] parameters)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner sc = new java.util.Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] arr = new int [256];
		
    st.chars().forEach(ch -> arr[ch]++);
		
    for (int i = 0;
		 i < 256;
		 i ++) if (arr[i] > 0) System.out.printf("%s%s", (char)i, arr[i] > 1 ? arr[i] : "");
		

	}


}