public class GPTCloneBench  {

 public static void main (String[] argc)  {
	
    System.out.print ("Enter the String");
		
    java.util.Scanner sc = new java.util.Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] arr = new int [256];
		
    st.chars().forEach(ch -> arr[ch]++);
		
    java.util.stream.IntStream.range(0,256).filter(val -> arr[val] > 0).forEach(val -> System.out.print((char)val + (arr[val] > 1 ? String.valueOf(arr[val]) : "")));
		

	}


}