public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    int i = 0;
		
    while (i < rowOld.getLastCellNum())  {
		
        XSSFCell newCell = rowNew.createCell(i, rowOld.getCell(i).getCellType());
			
        if (newCell != null)
            this.transform(workbookOld, workbookNew, rowOld.getCell(i), newCell);
			
        i++;
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		

	}


}