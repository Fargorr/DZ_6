
public class Main3 {
	        public static void main(String[] args) {
                Cache<String> cache = new Cache<String>(3);
                cache.add("первый");
                cache.add("второй");
                cache.add("третий");
		cache.add("четвертый");
		if (cache.exists("второй") == true) { System.out.println("OK"); }
		cache.remove("второй");
		if (cache.exists("второй") == false) { System.out.println("ТУНТУНТУНСАХУР");}
		cache.okak();
		System.out.println();
		System.out.println(cache.getFirst());
		System.out.println(cache.getLast());
		System.out.println(cache.getItemByIndex(1));
		System.out.println(cache.getItemByIndex(2));
		System.out.println(cache.getItemByIndex(-1));
		}
}
