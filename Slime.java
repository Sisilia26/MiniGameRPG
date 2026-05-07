//public class Slime extends Musuh {
    //public Slime(){
        //this.namaMusuh = "Slime Berlendir";
        //this.healthPoint = 50;
    //}

   // @Override
    //public void terimaDamage(int damage) {
        //super.terimaDamage(damage);
        //System.out.println("Efek Pasif; " +this.namaMusuh + "membelah diri menjadi dua karena diserang!");
    //}
//}

public class Slime extends Musuh {
    
    public Slime() {
        super("Slime Asam", 50);

    }

    @Override
    public void serangPemain() {
        System.out.println(this.namaMusuh + " melompat dan menyiram cairan asam player -15 HP");

    }
    @Override
    public void suaraKhas(){
        System.out.println(this.namaMusuh +"blub...blubb..blubb");
    }
}
