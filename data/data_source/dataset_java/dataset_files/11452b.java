public class GPTCloneBench  {

//4
private int sum (@NotNull Index primaryIndex, @NotNull Index secondaryIndex)  {
	
    int sum = 0;
		
    while(primaryIndex.index < array.length && secondaryIndex.sign.test(array[primaryIndex.index])) primaryIndex.index++;
		
    if(primaryIndex.index < array.length) return array[primaryIndex.index++];
		
    for (;
		 secondaryIndex.index < array.length;
		 secondaryIndex.index++) 
        if(secondaryIndex.sign.test(array[secondaryIndex.index])) sum += array[secondaryIndex.index];
		
    return sum;
		

	}


}