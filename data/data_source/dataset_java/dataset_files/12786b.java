public class GPTCloneBench  {

public void type (String text)  {
	
    text.chars()
         .mapToObj(i -> (char)i)
         .forEach(c ->  {
		
             if ((c >= 0 && c <= 31) || c == 129)
                 pressControlKey(c);
			
             else 
                 typeAsciiCode(c);
			
     
		});
		

	}


}