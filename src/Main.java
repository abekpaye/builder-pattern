public class Main {
    public static void main(String[] args) {
        Product product1 = new Product.Builder()
                .setId(1)
                .setPrice(8000)
                .setSize("S")
                .setName("T-shirt")
                .setColor("blue")
                .setBrand("Zara")
                .build();
        Product product2 = new Product.Builder()
                .setId(2)
                .setPrice(1500)
                .setName("Bottle")
                .setColor("purple")
                .setBrand("Tupperwear")
                .build();

        System.out.println(product1);
        System.out.println(product2);
    }

}