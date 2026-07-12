public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String textVar = "TextSplit~Example~Using~Different~Patterns~To~Split~String";
		
    System.out.println ("textVar length: " + textVar.length ());
		
    String [] words = textVar.split ("~", 7);
		
    Arrays.asList(words).forEach(word -> System.out.println("Word (len: "+ word.length()+"): "+word));
		 

	}


}