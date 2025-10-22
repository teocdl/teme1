package blocks;

public class CloseableResource implements AutoCloseable {
	private int n;
	private boolean closed;
	
	public CloseableResource(int n) {
		this.n=n;
		this.closed = false;
	}
	
	public void use () {
		n++;
	}

	@Override
	public void close() {
		if (!closed) {
			closed = true;
		}
		
	}
	
	public boolean isClosed() {
		return closed;
}

	public String toString() {
		return "ClosableResource(" +n+")";
	}
}
