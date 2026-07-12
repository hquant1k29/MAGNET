public class GPTCloneBench  {

 static String shuffle (String str)  {
	 
    if (str.length () <= 1) 
        return str;
		 
    String t1 = shuffle(str.substring(0, str.length()/2));
		
    String t2 = shuffle(str.substring(str.length()/2));
		
    if (Math.random() > 0.5) 
        return t1 + t2;
		 
    
    return t2 + t1;
		 

	}


}