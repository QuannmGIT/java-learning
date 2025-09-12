public class Sinhvien {
    String maSv;
    String tenSv;
    int tuoi;
    String dcLienlac;

   // public: gọi được từ mọi nơi


    // private: chỉ gọi được trong class này


    // static: gọi mà không cần tạo đối tượng


    // final: không thể override trong lớp con


    // abstract: chỉ khai báo, chưa cài đặt (dùng trong abstract class)
    // public abstract void abstractMethod();


    // synchronized: tránh xung đột khi nhiều luồng truy cập
    // dùng trong lập trình miltithreads    




    public static void main(String[] args) {

        // Tạo đối tượng mới thuộc lớp Sinhvien
        Sinhvien sv = new Sinhvien();

        // Gán giá trị cho thuộc tính của đối tượng
        sv.maSv = "TH0601001";
        sv.tenSv = "Nguyen Van A";
        sv.tuoi = 20;
        sv.dcLienlac = "Da Nang";

        
        // In ra thông tin
        System.out.println("Ma SV: " + sv.maSv);
        System.out.println("Ten SV: " + sv.tenSv);
        System.out.println("Tuoi: " + sv.tuoi);
        System.out.println("Dia chi lien lac: " + sv.dcLienlac);




    }
    
}

