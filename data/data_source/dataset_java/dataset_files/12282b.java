public class GPTCloneBench  {

   public void addString (String myString)  {
	
        StringJoiner sj = new StringJoiner(" AND ", "(", ")");
		
        for (String str : myString)
         {
		
            sj.add(str);
			
        
		}
        String str = sj.toString();
		
        System.out.println(str);
		

	}


}