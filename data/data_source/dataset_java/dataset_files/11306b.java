public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String message = "Final~Example~For~String~Split~And~Print~Method";
		
    System.out.println ("message length: " + message.length ());
		
    String [] outputStrings = message.split ("~", 2);
		
    Arrays.asList(outputStrings).forEach(word -> System.out.println("Output (len: "+ word.length()+"): "+word));
		 

	}


}