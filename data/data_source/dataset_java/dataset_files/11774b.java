public class GPTCloneBench  {

  public void addString (String myString)  {
	
        int i=0;
		
        String sep = " AND ";
		
        String addin = "(";
		
        for (String str : myString)
         {
		
            if(i>0)
             {
			
                addin += sep;
				
            
			}
            addin+= str;
			
            i++;
			
        
		}
        addin += ")";
		        System.out.println(addin);
		

	}


}