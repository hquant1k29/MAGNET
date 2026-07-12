public class GPTCloneBench  {

 public int hashCode()  {
	
    return IntStream.range(0, array.length).map(i -> Objects.hashCode(array[i])).reduce(1, (a, b) -> 31 * a + b);
		

	}


}