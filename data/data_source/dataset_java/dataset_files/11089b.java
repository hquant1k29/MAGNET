public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight((short)rowOld.getHeight());
		
    int lastColumn = rowNew.getLastCellNum();
		
    for (int i = 0;
		 i <= lastColumn;
		 i++)  {
		
        HSSFCell cell = rowOld.getCell(i);
			
        XSSFCell cellNew = rowNew.createCell(i, cell.getCellType());
			
        if (cellNew != null)  {
			 this.transform(workbookOld, workbookNew, cell, cellNew);
				 
			}
    
		}
    this.lastColumn = Math.max(this.lastColumn, lastColumn);
		

	}


}