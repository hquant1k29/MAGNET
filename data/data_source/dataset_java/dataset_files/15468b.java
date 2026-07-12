public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    activeTool = (ae.getSource() == select) ? SELECTION_TOOL
                : (ae.getSource() == draw) ? DRAW_TOOL
                : (ae.getSource() == text) ? TEXT_TOOL
                : null;
		

	}


}