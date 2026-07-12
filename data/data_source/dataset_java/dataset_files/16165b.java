public class GPTCloneBench  {

public void show (String columnName)  {
	
    hiddenColumns.remove(columnName)
        .ifPresent(o ->  {
		
                 tcm.addColumn((TableColumn) o);
			
                 tcm.moveColumn(tcm.getColumnCount() - 1, ((Integer) hiddenColumns.remove(":" + columnName)).intValue());
			
               
		}
        );
		

	}


}