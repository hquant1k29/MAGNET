public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = 0, countT = 0, countV = 0, countDot = 0;
		
    for (int i = 0;
		
    i < test.length ();
		 i ++)  {
		
        switch (test.charAt (i))  {
			
            case 'a' :
            case 'A' :
                countA ++;
				
                break;
				
            case 't' :
            case 'T' :
                countT ++;
				
                break;
				
            case 'v' :
            case 'V' :
                countV ++;
				
                break;
				
            case '.' :
                countDot ++;
				
                break;
				
        
			}
    
		}
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "T: ", countT, "V: ", countV, "Dot: ", countDot);
		

	}


}