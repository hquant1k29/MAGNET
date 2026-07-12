public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    styleNew.setAlignment (styleOld.getAlignment ());
		
    styleNew.setDataFormat (this.transform (workbookOld, workbookNew, styleOld.getDataFormat ()));
		
    styleNew.setFont (this.transform (workbookNew, styleOld.getFont (workbookOld)));
		
    styleNew.setVerticalAlignment (styleOld.getVerticalAlignment ());
		
    styleNew.setWrapText (styleOld.getWrapText ());
		
    this.styleMap.put (hash, styleNew);
		

	}


}