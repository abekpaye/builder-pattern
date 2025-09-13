public class Product {
    private final int id;
    private final String name;
    private final double price;
    private final String brand;
    private final String color;
    private final String size;

    @Override
    public String toString() {
        return id + ", " + name + ", " + price + ", " + brand + ", " + color + ", " + size;
    }

    private Product(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
        this.brand = builder.brand;
        this.color = builder.color;
        this.size = builder.size;
    }

    static class Builder {
        private int id;
        private String name;
        private double price;
        private String brand;
        private String color;
        private String size;

        public Builder setId(int id){
            this.id = id;
            return this;
        }
        public Builder setName(String name){
            this.name = name;
            return this;
        }

        public Builder setPrice(double price){
            this.price = price;
            return this;
        }

        public Builder setColor(String color){
            this.color = color;
            return this;
        }

        public Builder setSize(String size){
            this.size = size;
            return this;
        }

        public Builder setBrand(String brand){
            this.brand = brand;
            return this;
        }

        public Product build(){
            if (id <= 0) {
                throw new IllegalStateException("Id must be positive");
            }
            if (name == null || name.isEmpty()) {
                throw new IllegalStateException("Product must have a name");
            }
            if (price <= 0) {
                throw new IllegalStateException("Product must have a positive price");
            }
            return new Product(this);
        }

    }

}