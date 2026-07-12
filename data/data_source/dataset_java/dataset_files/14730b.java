public class GPTCloneBench  {

public void actionPerformed(ActionEvent ae)  {
	
    if(ae.getSource() == select)
        activeTool = SELECTION_TOOL;
		
    if(ae.getSource() == draw)
        activeTool = DRAW_TOOL;
		
    if(ae.getSource() == text)
        activeTool = TEXT_TOOL;
		

	}


}