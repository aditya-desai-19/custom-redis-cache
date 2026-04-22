public class Main {
    public static void main(String[] args) {
        MyCache<String, Integer> cache = new MyCache();

        cache.put("Aditya", 1);
        cache.put("Shruti", 2);

        System.out.println(cache.get("Shruti"));
    }
}
