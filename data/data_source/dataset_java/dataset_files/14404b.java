public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String text = "Length~of~this~string~will~be~printed~before~and~after~splitting";
		
    System.out.println ("text length: " + text.length ());
		
    String [] splitWords = text.split ("~", 10);
		
    IntStream.range(0, splitWords.length).mapToObj(i -> "splitWords[" + i + "]: (len: " + splitWords[i].length()+ ") : " + splitWords[i]).forEach(System.out::println);
		

	}


}