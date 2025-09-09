import java.util.Scanner; 

public class TinggiBadan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input tinggi badan (cm):");
        int tinggi = input.nextInt();
        System.out.println("Tinggi:" + tinggi);

        if (tinggi >= 170) {
            System.out.println("Kategori Tinggi: " + tinggi);

        }else if (tinggi >= 150 && tinggi <170){
            System.out.println("Kategori Sedang: " + tinggi);

        }else {
            System.out.println("Kategori Pendek: " + tinggi);
        }
        input.close();

    }
}