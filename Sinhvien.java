public class Sinhvien {
    String maSv;
    String tenSv;
    int tuoi;
    String dcLienlac;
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
        System.out.println("Đia chi lien lac: " + sv.dcLienlac);


        // Gọi thực hiện phương thức


    }
    
}
