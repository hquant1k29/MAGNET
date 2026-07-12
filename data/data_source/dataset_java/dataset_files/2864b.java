public class GPTCloneBench  {

public static void main (String...args) throws Exception  {
	
    List < char [] > myArray = new ArrayList < char [] > ();
		
    myArray.add ("string1".toCharArray ());
		
    myArray.add ("string2".toCharArray ());
		
    myArray.add ("string3".toCharArray ());
		
    char [] [] charArray2D = myArray.toArray (new char [0] [myArray.get (0).length]);
		
    System.out.println (charArray2D.length);
		
    StringBuilder s = new StringBuilder ();
		
    for (char [] c : myArray)  {
		
        s.append (new String (c));
			
    
		}
    char [] charArray1D = s.toString ().toCharArray ();
		
    System.out.println (charArray1D.length);
		

	}


}