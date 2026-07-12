public class GPTCloneBench  {

//10
private int sum (@NotNull Index primaryIndex, @NotNull Index secondaryIndex)  {
	
    for (;
		primaryIndex.index<array.length && secondaryIndex.sign.test(array[primaryIndex.index]);
		primaryIndex.index++);
		
    return primaryIndex.index < array.length ? array[primaryIndex.index++] :
            IntStream.range(secondaryIndex.index, array.length).filter(i -> secondaryIndex.sign.test(array[i])).sum();
		

	}


}