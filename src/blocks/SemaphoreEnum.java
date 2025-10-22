package blocks;
//enum-based semaphore with init/acquire/tryAcquire/release.
public enum SemaphoreEnum {
INSTANCE;  //the singleton

private int permits;  //currently available
private int maxPermits; //cap after init

public static SemaphoreEnum getInstance() {return INSTANCE;}

public synchronized void init(int n) {
	if (n<=0) throw new IllegalArgumentException("permit must be >0");
	this.permits=n;
	this.maxPermits=n;
	notifyAll();
}
public void acquire() throws InterruptedException{
	synchronized (this) {
		while (permits == 0) {
			wait();
		}
		permits--;
	}
}
public boolean tryAcquire() {
	synchronized (this) {
		if (permits >0) {
			permits--;
			return true;
		}
		return false;
		}
	}
public void release() {
	synchronized (this) {
		if (permits < maxPermits) {
			permits++;
			notify();
		}
	}
}
public synchronized int availablePermits() {
	return permits;
}
}
