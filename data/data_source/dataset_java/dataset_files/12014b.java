public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    switch(ae.getSource()) {
		
        case select:
            activeTool = SELECTION_TOOL;
			
            break;
			
        case draw:
            activeTool = DRAW_TOOL;
			
            break;
			
        case text:
            activeTool = TEXT_TOOL;
			
            break;
			
    
		}

	}


}