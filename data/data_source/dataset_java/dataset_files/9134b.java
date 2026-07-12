public class GPTCloneBench  {

 public static void main (String args [])  {
	
    String inputString;
		
    Scanner s = new Scanner (System.in);
		
    inputString = s.nextLine ();
		
    Pattern p = Pattern.compile("([+-]?([0-9]*[.])?[0-9]+)");
		
    Matcher m = p.matcher(inputString);
		
    if (! m.matches())  {
		
        System.out.println ("Not a Number");
			
    
		} else  {
		
        Double result2 = getNumber (inputString);
			
        System.out.println ("result = " + result2);
			
    
		}

	}


}