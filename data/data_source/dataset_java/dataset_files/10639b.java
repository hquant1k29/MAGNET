public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    adaptSheetProperties(sheetOld, sheetNew);
		
    adaptRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    adaptColumnProperties(sheetOld, sheetNew);
		
    adaptMergedRegions(sheetOld, sheetNew);
		

	}


}