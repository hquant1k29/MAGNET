public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int count = 0;
		
    String givenString = "hi there it is is";
		
    count = (givenString.length() - givenString.replace("is", "").length()) / "is".length();
		
    System.out.println(count);
		

	}


}