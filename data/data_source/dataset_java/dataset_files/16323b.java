public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String str = "Implementing~Different~Ways~To~Split~And~Print~Words~From~A~String";
		
    System.out.println ("String Length: " + str.length ());
		
    String [] wordsArray = str.split ("~", 9);
		
    Arrays.stream(wordsArray).forEach(word -> System.out.println("Word (len: "+ word.length()+"): "+word));
		 

	}


}