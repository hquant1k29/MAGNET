public class GPTCloneBench  {

 public static void main (String args [])  {
	
    String inputString;
		
    Scanner s = new Scanner (System.in);
		
    inputString = s.nextLine ();
		
    if (! Pattern.matches("([+-]?\\d*\\.?\\d+|[+-]?\\d+\\.?\\d*)", inputString))  {
		
        System.out.println ("Not a Number");
			
    
		} else  {
		
        Double result2 = getNumber (inputString);
			
        System.out.println ("result = " + result2);
			
    
		}

	}


}