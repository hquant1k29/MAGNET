public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = 0, countH = 0, countX = 0, countDot = 0;
		
    for (int i = 0;
		
    i < test.length ();
		 i ++)  {
		
        switch (test.charAt (i))  {
			
            case 'a' :
            case 'A' :
                countA ++;
				
                break;
				
            case 'h' :
            case 'H' :
                countH ++;
				
                break;
				
            case 'x' :
            case 'X' :
                countX ++;
				
                break;
				
            case '.' :
                countDot ++;
				
                break;
				
        
			}
    
		}
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "H: ", countH, "X: ", countX, "Dot: ", countDot);
		

	}


}