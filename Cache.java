

public Cache<T> {
	
	private int maxSize;
	private final T[] elements;
	private int count;

	public Cache(int maxSize) {
		this.maxSize = maxSize;
		this.elements = new T[maxSize];
		this.count = 0;
	}
	
	public void add(T element) {
		if (count == maxSize) {
			for (int i = 1; i < maxSize; i++) {
				elements[i-1] = elements[i];
			}	
		elements[maxSize - 1] = element;
		} else {
			elements[count] = element;
			count++;
		}
	}
	



}
