public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "Hi! this is is again.";
		
    int count = str.replaceAll("[^is]", "").length() / "is".length();
		
    System.out.println(count);
		

	}


}