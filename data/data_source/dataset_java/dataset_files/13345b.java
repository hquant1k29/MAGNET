public class GPTCloneBench  {

 public int hashCode()  {
	
    return Arrays.stream(array)
                 .mapToInt(v -> v == null ? 0 : v.hashCode())
                 .reduce(1, (acc, v) -> 31 * acc + v);
		

	}


}