public class GPTCloneBench  {

 public static void countString (String str, char value)  {
	
    int count = 0;
		
    for (int i=0;
		 i <str.length() ;
		i++)  {
		
        if(str.substring(i,i+1).equals(Character.toString(value))) 
            count++;
			
    
		}
    System.out.println ("Number of Occurrence of "+value+" is: " + count);
		

	}


}