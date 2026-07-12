public class GPTCloneBench  {

     public void addString (String myString)  {
	
        String delimiter = " AND ";
		
        StringBuilder sb  = new StringBuilder ();
		
        sb.append ("(");
		        for (int i = 0;
		 i < myString.length;
		 i++)
         {
		
            if (i > 0)  {
			
                sb.append (delimiter);
				
            
			}
            sb.append (myString[i]);
			
        
		}        sb.append (")");
		
        System.out.println (sb);
		

	}


}