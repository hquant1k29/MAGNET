public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String textInput = "Various~Combinations~To~Implement~String~Split~Operation";
		
    System.out.println ("textInput length: " + textInput.length ());
		
    String [] resultantWords = textInput.split ("~", 5);
		
    Arrays.stream(resultantWords).forEach( str -> System.out.println("Result (length: "+str.length()+"): "+str));
		 

	}


}