public class GPTCloneBench  {

 public static void countString (String str, char searchKey)  {
	
    int count = 0;
		
    char[] ch = str.toCharArray();
		
    for (int i = 0;
		 i < ch.length;
		 i++)  {
		
        if (ch[i] == searchKey) count++;
			
    
		}
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}