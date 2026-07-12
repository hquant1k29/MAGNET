public class GPTCloneBench  {

  public void addString (String myString)  {
	
        String delim = " AND ";
		
        StringBuilder sb = new StringBuilder();
		
        sb.append("(");
		        Arrays.asList(myString).forEach(str -> sb.append(str + delim));
		
        sb.delete(sb.length()-delim.length(), sb.length());
		
        sb.append(")");
		        System.out.println(sb);
		

	}


}