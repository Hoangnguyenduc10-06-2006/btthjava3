public abstract class Drink {
    protected int id ;
    protected String nameDirnk ;
    protected int price ;

    public Drink(int id, String nameDirnk, int price) {
        this.id = id;
        this.nameDirnk = nameDirnk;
        this.price = price;
    }
   public abstract double calculatePrice() ;
    public void displayInfo(){
        System.out.println("MÃ: "+ id);
        System.out.println("Tên: "+ nameDirnk);
        System.out.println("Giá gốc: "+ price);
    }
}
