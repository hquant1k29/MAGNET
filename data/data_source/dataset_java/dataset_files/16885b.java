public class GPTCloneBench  {

   public void addString (String myString)  {
	
        String join = " AND ";
		
        String result = "";
		
        for (String str : myString)
         {
		
            if (result == "")
                result += str;
			
            else
                result += join + str;
			
        
		}        result = "(" + result + ")";
		        System.out.println(result);
		

	}


}