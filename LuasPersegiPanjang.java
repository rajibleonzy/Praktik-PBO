public class LuasPersegiPanjang {

    // Fungsi menghitung luas persegi panjang
    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        int panjang = 4;
        int lebar = 2;

        int luas = hitungLuas(panjang, lebar);

        System.out.println("Panjang = " + panjang + ", Lebar = " + lebar);
        System.out.println("Luas Persegi Panjang = " + luas);
    }
}