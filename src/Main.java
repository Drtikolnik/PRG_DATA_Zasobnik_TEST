import  java.util.*;

void main() {
Scanner sc = new Scanner(System.in);

    Zasobnik z = new Zasobnik();

Misto m1 = new Misto("bernal", "mehiko", 80);
Misto m2 = new Misto("Brno", "Morava", 1);
Misto m3 = new Misto("ňů jork", "jů es ej", 45);
Misto m4 = new Misto("bejžink", "čajna", 2);

z.pridatDoZasobnikuObjekt(m1);
z.pridatDoZasobnikuObjekt(m2);
z.pridatDoZasobnikuObjekt(m3);
z.pridatDoZasobnikuObjekt(m4);

System.out.println("--+Zadej nové místo+--");
z.push();

boolean pokracovat = true;
while(pokracovat){
    System.out.println("------++*MENU*++------");
    System.out.println("1 - pridat miso");
    System.out.println("2 - realizovat cestu (odebrat 1. v řadě)");
    System.out.println("3 - zobrazit místo v řadě");
    System.out.println("4 - vypsat celý seznam přání");
    System.out.println("5 - vypsat pr§měrnou délku cest");
    System.out.println("6 - xxx");
    System.out.println("7 - konec");

    int choice = sc.nextInt();sc.nextLine();

    switch (choice){
        case 1:
            z.push();
            break;

        case 2:
            z.pop();
            break;

        case 3:
            z.printNext();
            break;

        case 4:
            z.printAll();
            break;

        case 5:
            z.printPrumernaDelka();
            break;

        case 6:

            break;

        case 7:
            pokracovat = false;
            break;

    }


}















}
