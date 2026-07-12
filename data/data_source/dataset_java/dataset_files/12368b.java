public class GPTCloneBench  {

 public static boolean isNumber (String str)  {
	 
    int i = 0;
		 
    boolean a = false , b = false, c = false, d = false;
		 
    for (;
		 i < str.length () && (str.charAt (i) == '+' || str.charAt (i) == '-');
		 i ++);
		 
    for (;
		 i < str.length () && Character.isDigit (str.charAt (i));
		 i ++, a = true);
		 
    if (i < str.length () && str.charAt (i) == '.')  {
		 
        i ++;
			 
        for (;
			 i < str.length () && Character.isDigit (str.charAt (i));
			 i ++, b = true);
			 
    
		} 
    if (i < str.length () && (str.charAt (i) == 'e' || str.charAt (i) == 'E') && (a || b))  {
		 
        i ++;
			 
        c = true;
			 
        if (i < str.length () && (str.charAt (i) == '+' || str.charAt (i) == '-')) i ++;
			 
        for (;
			 i < str.length () && Character.isDigit (str.charAt (i));
			 i ++, d = true);
			 
    
		} 
    return i == str.length () && (a || b) && (!c || (c && d));
		 

	} 


}