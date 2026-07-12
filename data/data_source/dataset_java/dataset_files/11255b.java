public class GPTCloneBench  {

private void transform8()  {
	
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    workbookNew.setForceFormulaRecalculation(workbookOld.getForceFormulaRecalculation());
		
    workbookNew.setMissingCellPolicy(workbookOld.getMissingCellPolicy());
		
    int numberOfSheets = workbookOld.getNumberOfSheets();
		
    for (int i = 0;
		 i < numberOfSheets;
		 i ++)  {
		
        sheetOld = workbookOld.getSheetAt(i);
			
        String name = sheetOld.getSheetName();
			
        sheetNew = workbookNew.createSheet(name);
			
        transform8(sheetOld, sheetNew);
			
    
		}

	}


}