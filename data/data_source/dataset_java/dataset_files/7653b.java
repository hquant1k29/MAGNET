public class GPTCloneBench  {

public void itemStateChanged(ItemEvent e)  {
	
    size = Integer.valueOf((String) box.getSelectedItem());
		
    if(e.getStateChange() == ItemEvent.SELECTED)  {
		
        IntStream.range(1, size + 1).mapToObj(i -> i + " ").forEach(System.out::print);
			
        System.out.println();
			
    
		}

	}


}