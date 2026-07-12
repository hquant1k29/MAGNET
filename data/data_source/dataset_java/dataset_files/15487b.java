public class GPTCloneBench  {

 public boolean equals(Object obj)  {
	
    if (this == obj)
        return true;
		
    if (obj == null || getClass() != obj.getClass())
        return false;
		    CircularList<?> that = (CircularList<?>) obj;
		
    if (!Objects.equals(first, that.first))
        return false;
		    return true;
		

	}


}