interface Inventory{
    void addInventory();
}
class Product{
    void addProduct(){
        System.out.println("addProduct() defined");
        // local class within class Product
        class Pack1 implements Inventory{
            public void addInventory(){
                System.out.println("Inventory added for Pack1");
            }
        }
        // obj of local class -> Pack1
        Pack1 pack = new Pack1();
        pack.addInventory();
    }
}
public class InnerClass{
    public static void main(String[] args){
        Product p = new Product();
        p.addProduct();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java InnerClass    
addProduct() defined
Inventory added for Pack1 */