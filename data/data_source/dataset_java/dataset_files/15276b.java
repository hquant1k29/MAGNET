public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    if (! this.styleMap.containsKey (hash))  {
		
        this.transform_Style (hash, cellOld.getCellStyle (), this.workbookNew.createCellStyle ());
			
    
		}
    cellNew.setCellStyle (this.styleMap.get (hash));
		
    transformerBasedOnCellType(cellOld, cellNew);
		

	}


}