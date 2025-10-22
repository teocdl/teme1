package blocks;

public class ExceptionThrowerClass {

    public void method(int x) throws Exception {
        switch (x) {
            case 2:
                throw new IllegalArgumentException("bad argument");
            case 1:
                throw new RuntimeException("runtime problem");
            case 3:
                throw new Exception("checked exception");
            default:
                
        }
    }
}
