public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String s = "Splitting~this~string~into~array~of~words~and~printing~length~of~each~word";
		
    System.out.println ("Length of the string : " + s.length ());
		
    String [] words = s.split ("~", 5);
		
    IntStream.range(0, words.length).forEach(i -> System.out.println("words[" + i + "]: (len: " + words[i].length()+ ") : " + words[i]));
		

	}


}