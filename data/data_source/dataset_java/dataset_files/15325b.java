public class GPTCloneBench  {

   public void addString (String myString)  {
	
        String sep = " AND ";
		
        StringBuilder sb = new StringBuilder("(");
		
        int n = myString.length;
		
        if (n > 0)
         {
		
            sb.append(myString[0]);
			
            for (int i = 1;
			 i < n;
			 i++)
             {
			
                sb.append(sep);
				
                sb.append(myString[i]);
				
            
			}
        
		}        sb.append(")");
		
        System.out.println(sb);
		

	}


}