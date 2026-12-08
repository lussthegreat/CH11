public class ClickCounter {
	
	private int Count, MaxClick;
	
	public ClickCounter(int c) {
		MaxClick = c;
	}
	
	public String toString() {
		return "Count: " + Count + "/" + MaxClick;
	}
	
	public void click() {
	if (Count < MaxClick) {
		Count++;
	}
}
	
	public int getCount() {
		return Count;
	}
	
	public boolean isFull() {
		if (Count == MaxClick) {
			return true;
		} else {
			return false;
		}
	}
	
	public void reset() {
		Count = 0;
	}
	
}
