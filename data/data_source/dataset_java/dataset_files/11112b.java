public class GPTCloneBench  {

private void transform(XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, int hash, XSSFCellStyle styleOld, HSSFCellStyle styleNew)  {
	
    this.styleMap.put(hash, styleNew);
		
    styleNew.cloneStyleFrom(styleOld);
		

	}


}