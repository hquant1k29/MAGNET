public class GPTCloneBench  {

 private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, XSSFRow rowOld, HSSFRow rowNew)  {
	int currentCol = 0;
		 
    rowNew.setHeight (rowOld.getHeight ());
		 
    for (Cell cell : rowOld)  {
		
        currentCol = cell.getColumnIndex ();
			 
        HSSFCell cellNew = rowNew.createCell (currentCol, cell.getCellType ());
			
        if (cellNew != null) 
            this.transform (workbookOld, workbookNew, (XSSFCell) cell, cellNew);
			 
    
		}
    this.lastColumn = Math.max (this.lastColumn, currentCol);
		

	}


}