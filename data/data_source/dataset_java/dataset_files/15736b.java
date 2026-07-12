public class GPTCloneBench  {

public String getName (String value)  {
	
       ValueObject vObject = new ValueObject(value,getPartDivider(),getHighProcessor(),getLowProcessor(),SEPARATOR);
		
       return vObject.getName();
		

	}


}