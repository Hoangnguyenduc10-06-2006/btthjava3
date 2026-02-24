//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];
         drinks[0]= new Coffe(1, "Bạc sỉu",30000,true) ;
        drinks[1]= new FruitJuice(2, "Nước cam",40000,10) ;

        for (int i =0; i< drinks.length;i++){
            if (drinks[i]!=null){

                drinks[i].displayInfo();
                System.out.println("thành tiền: " +drinks[i].calculatePrice());
                if (drinks[i] instanceof IMixable){
                    ((IMixable) drinks[i]).mix();
                }

                System.out.println("\n");
            }
        }
    }
}