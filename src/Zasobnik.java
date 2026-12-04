import  java.util.*;

public class Zasobnik {
Scanner sc = new Scanner(System.in);

    private int kapacita = 8;
    private int top = -1;
    private Misto[] zasobnik = new Misto[kapacita];




    public void push(){
        if(top == kapacita-1){
            System.out.println("Seznam míst je plný");
        }else{
            System.out.println("Zadej název: ");
            String nazevZadany = sc.nextLine();
            System.out.println("Zadej kontinent: ");
            String kontinentZadany = sc.nextLine();
            System.out.println("Zadej délku ve dnech: ");
            int delkaZadana = sc.nextInt();sc.nextLine();

            top++;
            zasobnik[top] = new Misto(nazevZadany, kontinentZadany, delkaZadana);
            System.out.println("Místo s názvem " +zasobnik[top].getNazev()+ " bylo přidáno");

        }
    }




/// ///////
    public void pushObject(Misto misto){
        if(top == kapacita-1){
            System.out.println("Seznam míst je plný");
        }else{
            top++;
            zasobnik[top] = new Misto(misto.getNazev(), misto.getKontinent(), misto.getDelkaVeDnech());
            System.out.println("Místo s názvem " +zasobnik[top].getNazev()+ " bylo přidáno");
        }
    }
/// /////////



    public void pop(){
        if(top == -1){
            System.out.println("Seznam přání je prázdný");
        }else{
            System.out.println("Místo s návem " +zasobnik[top].getNazev()+ " bylo vyjmuto");
            zasobnik[top] = null;
            top--;

        }
    }


    public void printNext(){
        if(top == -1){
            System.out.println("Seznam přání je prázdný");
        }else {
            System.out.println("Místo na řadě: " + zasobnik[top].toString());
        }
    }

    public void printAllbyDny(){
        if(top == -1){
            System.out.println("Seznam přání je prázdný");
        }else{
            System.out.println("Všechny místa:");

            ArrayList<Integer> dny = new ArrayList<>();
            for(int i = 0; i < top+1; i++){
                dny.add(zasobnik[i].getDelkaVeDnech());
            }
            dny.sort(Comparator.naturalOrder());

            for(int i = 0; i < dny.size(); i++){
                System.out.println(dny.get(i));
                for(int x = 0; x < top+1; x++){
                    if(zasobnik[x].getDelkaVeDnech() == dny.get(i)){
                        System.out.println(zasobnik[x].toString());
                    }
                }
            }
        }

    }

    public void printAll(){
        if(top == -1){
            System.out.println("Seznam přání je prázdný");
        }else {
            for (int i = top; i >= 0; i--) {
                System.out.println(zasobnik[i].toString());
            }
        }
    }


    public void printPrumernaDelka(){
        if(top == -1){
            System.out.println("Seznam přání je prázdný");
        }else {
            int kolik = 0;
            int celkem = 0;
            for (int i = top; i >= 0; i--) {
                kolik++;
                celkem += zasobnik[i].getDelkaVeDnech();
            }

            int prumer = celkem / kolik;
            System.out.println("Průměrná délka cest: " + prumer);
        }
    }

    public void printToFile(){



    }




























}
