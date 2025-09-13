public class Main {
    public static void main(String[] args) {
        User alice = OnlineStore.registerUser("Alice");
        alice.addProduct(new PhysicalProduct("Laptop", "Dell", 1200, "Georgia", 2.5));
        alice.addProduct(new DigitalProduct("Ebook", "FJF", 30, "Online", "PDF", "Android"));

        User bob = OnlineStore.registerUser("Bob");
        bob.addProduct(new PhysicalProduct("Phone", "Samsung", 800, "Ukraine", 0.5));

        OnlineStore.printDetails();
        System.out.println("---Total products in all carts: " + OnlineStore.countAllProducts());


        Purchasable[] itemsToBuy = {
                new PhysicalProduct("Tablet", "Apple", 900, "USA", 1.2),
                new DigitalProduct("Subscribe", "Spotify", 15, "Online", "MP3","Android/IOS")
        };
        OnlineStore.purchaseAll(itemsToBuy);
    }
}
