public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    JDialog dialog = new JDialog();
		
    System.out.println("Create Dialog");
		
    dialog.setLayout(new SpringLayout());
		
    for (int i = 0;
		 i < 200;
		 i++)  {
		
        dialog.add(new JCheckBox("Check " + i));
			
    
		}
    dialog.setTitle("Dialog " + count++);
		
    dialog.setLocation(count * 10, count * 10);
		
    dialog.setVisible(true);
		
    System.out.println("\tCreated " + dialog.getTitle());
		

	}


}