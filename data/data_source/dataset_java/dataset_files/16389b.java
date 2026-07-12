public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight (rowOld.getHeight ());
		
    for (int i=0;
		 i<rowOld.getLastCellNum();
		 i++)  {
		
        XSSFCell cellNew = rowNew.createCell(i, rowOld.getCell(i).getCellType());
			
        if (cellNew != null) this.transform(workbookOld, workbookNew, rowOld.getCell(i), cellNew);
			
    
		}
    this.lastColumn = Math.max (this.lastColumn, rowOld.getLastCellNum ());
		

	}


}