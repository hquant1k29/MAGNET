public class GPTCloneBench  {

 public static void main (String args [])  {
	
    String inputString;
		
    Scanner s = new Scanner (System.in);
		
    inputString = s.nextLine ();
		
    Pattern pattern = Pattern.compile("[+-]?(\\d+)?\\.?\\d+");
		
    Matcher match = pattern.matcher(inputString);
		
    if (! match.matches())  {
		
        System.out.println ("Not a Number");
			
    
		} else  {
		
        Double result2 = getNumber (inputString);
			
        System.out.println ("result = " + result2);
			
    
		}

	}


}