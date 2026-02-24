public class FruitJuice extends Drink implements IMixable{
    protected int discountPercent ;
    public FruitJuice(int id, String nameDirnk, int price,int discountPercent) {
        super(id, nameDirnk, price);
        this.discountPercent=discountPercent;
    }
    @Override
    public  double calculatePrice(){
        double elemet =(double) price*discountPercent/100 ;
        return price-(elemet);
    } ;
    @Override
    public void mix(){
        System.out.println("Đang ép trái cây tươi....");
    }
}
