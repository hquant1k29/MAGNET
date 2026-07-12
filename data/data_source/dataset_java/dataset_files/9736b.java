public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae) {
	
    Object source = ae.getSource();
		
    if (source == select) {
		
        activeTool = SELECTION_TOOL;
			
    
		} else if (source == draw) {
		
        activeTool = DRAW_TOOL;
			
    
		} else if (source == text) {
		
        activeTool = TEXT_TOOL;
			
    
		}

	}


}