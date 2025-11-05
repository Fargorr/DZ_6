

public class Cache<T> {
	
	private int maxSize;
	private final Object[] elements;
	private int count;

	public Cache(int maxSize) {
		this.maxSize = maxSize;
		this.elements = new Object[maxSize];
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
	
	public boolean remove(T element) {
		int temp = maxSize;
		for (int i = 0; i < maxSize; i++) {
			if (elements[i] == element) {
				temp = i;
			}
		}
		if (temp != maxSize) {
			for (int i = temp; i < maxSize-1; i++) {
				elements[i] = elements[i+1];
			}
			elements[maxSize-1] = null;
			count--;
		} else {
			return false;
		}
		return true;
		
	}

	public boolean exists(T element) {
		for (int i = 0; i < maxSize; i++) {
			if (elements[i] == element) {
				return true;
			}
		}
		return false;
	}

	public T getFirst() {
		if (elements[0] != null) { 
			return (T)elements[0];
		} else {
			return null;
		}	
	}

	public T getLast() {
		for (int i = maxSize-1; i >= 0; i--) {
			if (elements[i] != null) {
				return (T)elements[i];
			}
		}
		return null;
	}

	public T getItemByIndex(int index) {
		if (index >= maxSize || index < 0) { 
			return null;
		} else if (elements[index] == null) {
			return null;
		} else {
			return (T)elements[index];
		}
	}



	public void okak() {
		for (int i = 0; i < maxSize; i++) {
			System.out.print(elements[i] + " ");
		}
	}
	
		
}


