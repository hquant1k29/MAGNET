public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    JDialog dialog = new JDialog();
		
    System.out.println("Create Dialog");
		
    dialog.setLayout(new GroupLayout(dialog.getContentPane()));
		
    for (int i = 0;
		 i < 200;
		 i++)  {
		
        dialog.add(new JSlider());
			
    
		}
    dialog.setTitle("Dialog " + count++);
		
    dialog.setLocation(count * 25, count * 25);
		
    dialog.setVisible(true);
		
    System.out.println("\tCreated " + dialog.getTitle());
		

	}


}