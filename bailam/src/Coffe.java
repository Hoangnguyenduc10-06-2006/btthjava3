public class Coffe extends Drink{

    protected boolean hasMilk;
    public Coffe(int id, String nameDirnk, int price, boolean hasMilk) {
        super(id, nameDirnk, price);
        this.hasMilk=hasMilk ;
    }
    @Override
    public  double calculatePrice() {
        if (hasMilk){
            return price+5000;
        }else {
            return price ;
        }
    };
    @Override
    public void displayInfo(){
        System.out.println("MÃ: "+ id);
        System.out.println("Tên: "+ nameDirnk);
        if (hasMilk){System.out.println("Có sữa");}else {System.out.println("Không sữa");}
        System.out.println("Giá gốc: "+ price);
    }


}
