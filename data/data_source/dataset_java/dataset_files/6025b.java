public class GPTCloneBench  {

public static boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ())  {
		
        return false;
			
    
		}
    for (int i = 0;
		
    i < s2.length ();
		 i ++)  {
		
        if (! s1.contains ("" + s2.charAt (i)))  {
			
            return false;
				
        
			}
        StringBuilder temp1 = new StringBuilder(s1);
			
        temp1.replace(temp1.indexOf("" + s2.charAt (i)), temp1.indexOf("" + s2.charAt (i))+1, "");
			
        StringBuilder temp2 = new StringBuilder(s2);
			
        temp2.replace(temp2.indexOf("" + s2.charAt (i)), temp2.indexOf("" + s2.charAt (i))+1,"");
			
        s1 = temp1.toString();
			
        s2 = temp2.toString();
			
    
		}
    return true;
		

	}


}