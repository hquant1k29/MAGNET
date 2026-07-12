public class GPTCloneBench  {

public void itemStateChanged(ItemEvent e) {
	
    size = Integer.parseInt(box.getSelectedItem().toString());
		
    if(e.getStateChange() == ItemEvent.SELECTED)  {
		
        List<Integer> numbers = IntStream.rangeClosed(1, size).boxed().collect(Collectors.toList());
			
        numbers.forEach(num -> System.out.print(num + " "));
			
        System.out.println();
			
    
		}

	}


}