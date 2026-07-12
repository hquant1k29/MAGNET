public class GPTCloneBench  {

 public String getName (String value)  {
	
    int index = value.length () - getPartDivider ();
		
    String highName = getHighProcessor ().getName (value.substring(0, index));
		
    String lowName = getLowProcessor ().getName (value.substring(index));
		
    
    StringJoiner sj = new StringJoiner(SEPARATOR);
		
    sj.add(highName);
		
    sj.add(getToken());
		
    sj.add(lowName);
		    return sj.toString();
		

	}


}