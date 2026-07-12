public class GPTCloneBench  {

 private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	XSSFCell cellNew;
		
    rowNew.setHeight(rowOld.getHeight());
		
    int rowLastCellNum = rowOld.getLastCellNum();
		
    for (int index = 0;
		 index < rowLastCellNum;
		 index++)  {
		
        HSSFCell oldCell = rowOld.getCell(index);
			
        cellNew = rowNew.createCell(oldCell.getColumnIndex(), oldCell.getCellType());
			
        this.transform(workbookOld, workbookNew, oldCell, cellNew);
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, rowLastCellNum);
		

	}


}