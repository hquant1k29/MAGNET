public class GPTCloneBench  {

public void itemStateChanged(ItemEvent e) {
	
    size = Integer.valueOf(box.getSelectedItem().toString());
		
    if(e.getStateChange() == ItemEvent.SELECTED) {
		
        IntStream.range(1, size + 1).forEach(i -> System.out.print(i + " "));
			
        System.out.println();
			
    
		}

	}


}