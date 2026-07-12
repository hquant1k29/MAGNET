public class GPTCloneBench  {

@Override
public boolean equals (Object object)  {
	
    return this == object 
    || (object instanceof CircularList 
    && Objects.equals(first, ((CircularList) object).first));
		

	}


}