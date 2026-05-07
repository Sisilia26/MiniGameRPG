//public class Musuh {
   // protected String namaMusuh;
    //protected int healthPoint;

    //public Musuh() {
        //this.namaMusuh = "monster dasar";
        //this.healthPoint = 100;
   // }

//public void serang() {
   // System.out.println(this.namaMusuh + "melakukan serangan fisik! pemain kehilangan 10 HP.");
//}
//public void serang(String elemensihir) {
    //System.out.println(this.namaMusuh + "mengeluarkan sihir" + elemensihir + "! pemain kehilangan 30 HP,");
//} 
//public void terimaDamage(int damage) {
    //this.healthPoint = damage;
    //System.out.println(this.namaMusuh + "terkena serangan biasa. Sisa HP: " + this.healthPoint);
//}
//}

public abstract class Musuh {
    protected String namaMusuh;
    protected int healthPoint;

    public Musuh(String nama, int hp) {
        this.namaMusuh = nama;
        this.healthPoint = hp;

    }

    public void terimaDamage(int damage) {
        this.healthPoint -= damage;
        System.out.println(this.namaMusuh + " terkena serangan! Sisa HP: " + this.healthPoint);

    }

    public abstract void serangPemain();
    public abstract void suaraKhas();
}
