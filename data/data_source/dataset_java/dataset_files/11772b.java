public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String strVar = "Demonstrating~various~splitting~methods~of~strings";
		
    System.out.println ("strVar length: " + strVar.length ());
		
    String [] splitResults = strVar.split ("~", 6);
		
    Arrays.stream(splitResults).forEach( str -> System.out.println("String Part (length: "+str.length()+"): "+str));
		 

	}


}