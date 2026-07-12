public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    int countA=test.replaceAll("[^Aa]","").length();
		
    int countO=test.replaceAll("[^Oo]","").length();
		
    int countSpace=test.replaceAll("[^ ]","").length();
		
    int countDot=test.replaceAll("[^.]","").length();
		    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", countA, countO, countSpace, countDot);
		

	}


}