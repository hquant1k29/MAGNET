public class GPTCloneBench  {

 static void investigate(ParameterizedType p, Type...typeArgs)  {
	
    Class<?> c = (Class<?>) p.getRawType();
		
    StringBuilder b = new StringBuilder(c.getName());
		
    b.append('<');
		
    Type[] localArgs = p.getActualTypeArguments();
		
    
    if (typeArgs != null && typeArgs.length > 0)  {
		
        int i = 0, nextTypeArg = 0;
			
        for (Type local : localArgs)  {
			
            if (local instanceof ParameterizedType)  {
				
                ParameterizedType localP = (ParameterizedType) local;
					
                b.append (localP.getRawType ()).append ('<');
					 
                if (nextTypeArg < typeArgs.length)  {
					
                   b.append (typeArgs [nextTypeArg ++]);
						 
                
					} else  {
					
                   b.append (local.toString ());
						 
                
					} 
                b.append ('>');
					
            
				} else if (local instanceof TypeVariable)  {
				
                localArgs[nextTypeArg] = typeArgs[nextTypeArg];
					
                b.append(localArgs[nextTypeArg++]);
					
            
				} else  {
				
                b.append(local.toString());
					
            
				}
            
            b.append(',');
				
            i += 1;
				
        
			}
        
        if (typeArgs.length > 0)  {
			
            b.deleteCharAt(b.length() - 1);
				
            b.append('>');
				
        
			}
    
		} else  {
		
        String args = Arrays.toString(localArgs);
			
        int startIndex = 1;
			
        int endIndex = args.length() - 1;
			
        b.append(args.substring(startIndex, endIndex)).append('>');
			
    
		}
    System.out.println(b);
		
    investigate(c, localArgs);
		

	}


}