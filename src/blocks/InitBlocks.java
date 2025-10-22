package blocks;

public class InitBlocks {
    public static int counter;
    
    
    static {
    	counter=1; // ...
    }

    {
       counter+=2; 
    }

    public InitBlocks() {
       counter+=3; 
    }
    
}
