public class GPTCloneBench  {

public static void main (String [] args) {
	
    String txt = "AnuvratAnuvra";
		
    txt.chars().distinct().forEach(chr -> System.out.println((char)chr + " : " 
        + txt.length() - txt.replace("" + (char) chr,"").length()));
		

	}


}