public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    JDialog dialog = new JDialog();
		
    System.out.println("Create Dialog");
		
    dialog.setLayout(new CardLayout());
		
    dialog.add(new JList<String>(), "List");
		
    dialog.add(new JTextPane(), "Text Pane");
		
    dialog.setTitle("Dialog " + count++);
		
    dialog.setLocation(count * 25, count * 25);
		
    dialog.setVisible(true);
		
    System.out.println("\tCreated " + dialog.getTitle());
		

	}


}