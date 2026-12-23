public class Main {
    public static void main(String[] args) {
        Product[] product = new Product[5];
        product[0] = new Product();
        product[0].setName("Info mouse");
        product[0].setCategory("Acssesories");
        product[0].setPrice(12000);

        product[1] = new Product("Smartphone", "Electronics", 280000);

        product[2] = new Product();
        product[2].setName("Office Desk");
        product[2].setCategory("Furniture");
        product[2].setPrice(65000);

        product[3] = new Product("Headphones", "Electronics", 45000);

        product[4] = new Product("School Bag", "Accessories", 18000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");

        for (int i = 0; i < product.length; i++) {
            System.out.println(product[i]);
        }
    }
}


