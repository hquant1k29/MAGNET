public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String inputText = "More~Variations~For~Splitting~Strings~And~Displaying~Results";
		
    System.out.println ("inputText length: " + inputText.length ());
		
    String [] wordArray = inputText.split ("~", 4);
		
    IntStream.range(0, wordArray.length).mapToObj(i -> "wordArray[" + i + "]: (len: " + wordArray[i].length()+ ") : " + wordArray[i]).forEach(System.out::println);
		

	}


}