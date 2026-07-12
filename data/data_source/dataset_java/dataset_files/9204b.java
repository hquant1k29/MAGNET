public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    JDialog dialog = new JDialog();
		
    System.out.println("Create Dialog");
		
    dialog.setLayout(new OverlayLayout(dialog.getContentPane()));
		
    for(int i=0;
		 i<2;
		 i++)  {
		
        dialog.add(new JLabel("Overlay " + (i + 1)));
			
    
		}
    dialog.setTitle("Dialog " + count++);
		
    dialog.setLocation(count * 25, count * 25);
		
    dialog.setVisible(true);
		
    System.out.println("\tCreated " + dialog.getTitle());
		

	}


}