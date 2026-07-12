public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product product = null;
		
    try  {
		
        product = productService.retrieveProduct(request.getProductId());
			
        return ResponseEntity.ok(product);
			
    
		} catch (Exception e)  {
		
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
			
    
		}

	}


}