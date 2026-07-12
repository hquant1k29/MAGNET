public class GPTCloneBench  {

 public static boolean isNumber (String str)  {
	 
    int i = 0;
		 
    boolean a = false, b = false, c = false, d = false;
		 
  
    if (i < str.length () && (str.charAt (i) == '+' || str.charAt (i) == '-')) 
        i++;
		 
  
    while (i < str.length () && digitCheck (str.charAt (i)))  {
		 
        a = true;
			 
        i++;
			 
    
		} 
  
    if (i < str.length () && str.charAt (i) == '.')  {
		 
        i++;
			 
        for (;
			 i < str.length () && digitCheck (str.charAt (i));
			 i ++, b = true);
			 
    
		} 
    if (i < str.length () && (str.charAt (i) == 'e' || str.charAt (i) == 'E') && (a || b))  {
		 
        i++;
			 
        c = true;
			 
        if (i < str.length () && (str.charAt (i) == '+' || str.charAt (i) == '-')) 
            i++;
			 
        for (;
			 i < str.length () && digitCheck (str.charAt (i));
			 i ++, d = true);
			 
    
		} 
    return (i == str.length () && (a || b) && (! c || (c && d)));
		 

	} 


}