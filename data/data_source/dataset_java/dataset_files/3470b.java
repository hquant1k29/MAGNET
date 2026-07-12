public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    String str;
		
    BufferedReader bf = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Please Enter a Statement:");
		
    str = bf.readLine ();
		
    int count = 0, length;
		
    do  {
		
        try  {
			 
            char word [] = str.toCharArray ();
				
            length = word.length;
				
            count = 0;
				
            for (int i = 0;
				
            i < length;
				 i ++)  {
				
                if ((word [0] == word [i]) && ((word [0] >= 65 && word [0] <= 91) || (word [0] >= 97 && word [0] <= 123))) count ++;
					
            
				}
            if (count != 0) System.out.println (word [0] + " " + count + " times");
				
            str = str.replace ("" + word [0], "");
				
        
			} catch (Exception ex)  {
			
        
			}
    
		} while (length != 1);
		

	}


}