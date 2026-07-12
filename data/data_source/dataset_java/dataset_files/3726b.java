public class GPTCloneBench  {

 public void run() {
	
		WhiteSpace ws = new WhiteSpace();
		
		Container gui = ws.getGui();
		
		JFrame f = new JFrame("White (OK Red) Space");
		
		f.add(gui);
		
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		f.setLocation(250, 200);
		
		f.setResizable(false);
		
		f.pack();
		
		f.setVisible(true);
		

	}


}