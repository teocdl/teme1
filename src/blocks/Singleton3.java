package blocks;

public final class Singleton3 {
	private static volatile Singleton3 instance;
	
	private Singleton3() { }
	
	public static synchronized Singleton3 getInstance() {
		Singleton3 local=instance; 
		if(local==null) {
			synchronized(Singleton3.class) {
				local=instance;
				if(local==null) {
					local=instance=new Singleton3();
				}
			}
		}
		
		
		return local;
	}

}
