public class Misto {

    private String nazev;
    private String kontinent;
    private int delkaVeDnech;


    public Misto(String nazev, String kontinent, int delkaVeDnech) {
        this.nazev = nazev;
        this.kontinent = kontinent;
        this.delkaVeDnech = delkaVeDnech;
    }

    public String toString() {
        return " | název: " +nazev+ " | kontinent: " + kontinent+ " | délka pobytu ve dnech: " + delkaVeDnech;
    }



    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public String getKontinent() {
        return kontinent;
    }

    public void setKontinent(String kontinent) {
        this.kontinent = kontinent;
    }

    public int getDelkaVeDnech() {
        return delkaVeDnech;
    }

    public void setDelkaVeDnech(int delkaVeDnech) {
        this.delkaVeDnech = delkaVeDnech;
    }
}
