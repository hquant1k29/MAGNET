public class GPTCloneBench  {

 public void type(String text)  {
	
   int i;
		
   for(i = 0;
		 i < text.length();
		)  {
		
       if(text.charAt(i) < 31 && text.charAt(i) != 129)  {
			
           pressControlKey(text.charAt(i));
				
       
			} else  {
			
           typeAsciiCode(text.charAt(i));
				
       
			}
       i++;
			
   
		}

	}


}