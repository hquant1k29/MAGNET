public class GPTCloneBench  {

    
 public void run() {
	
		WhiteSpace ws = new WhiteSpace();
		
		Container gui = ws.getGui();
		
		JDialog dlg = new JDialog(new JFrame("White (OK Red) Space"), true);
		
		dlg.add(gui);
		
		dlg.pack();
		
		dlg.setResizable(false);
		
		dlg.setLocationByPlatform(true);
		
		dlg.setVisible(true);
		

	}


}