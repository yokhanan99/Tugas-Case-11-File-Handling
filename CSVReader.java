import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public static void main(String[] args) {
        String csvFile = "students.csv"; // path relatif: file harus ada di folder yang sama
        String line;
        String csvSplitBy = ",";
        int indeks = 0;
        int jumlahBaris = 0; // variabel untuk menghitung jumlah baris data (tanpa header)

        System.out.println("NIM, NAMA, UMUR, PRODI");

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            while ((line = br.readLine()) != null) {
                indeks++;
                if (indeks > 1) {
                    String[] student = line.split(csvSplitBy);
                    System.out.println(student[0] + ", " + student[1] + ", " + student[2] + ", " + student[3]);
                    jumlahBaris++; // tambah hitungan setiap kali membaca baris data (bukan header)
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Menampilkan jumlah baris data dalam file students.csv
        System.out.println("\nJumlah baris data dalam students.csv: " + jumlahBaris);
    }
}
