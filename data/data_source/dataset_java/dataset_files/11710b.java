public class GPTCloneBench  {

//7
private int sum (@NotNull Index primary, @NotNull Index secondary)  {
	
    while (primary.index < array.length && secondary.sign.test (array[primary.index])) primary.index ++;
		
    if (primary.index >= array.length)
        return Arrays.stream(array, secondary.index, array.length).filter(secondary.sign::test).sum();
		
    return array [primary.index ++];
		

	}


}