public class BT1 {
    static class Person {
        protected String hoTen;
        protected int tuoi;

        public Person(String hoTen, int tuoi) {
            this.hoTen = hoTen;
            this.tuoi = tuoi;
        }

        public void display() {
            System.out.println("Ho va ten: " + hoTen);
            System.out.println("Tuoi: " + tuoi);
        }
    }

    static class Student extends Person {
        private final String maSV;
        private final double diemTB;

        public Student(String hoTen, int tuoi, String maSV, double diemTB) {
            super(hoTen, tuoi);
            this.maSV = maSV;
            this.diemTB = diemTB;
        }

        @Override
        public void display() {
            super.display();
            System.out.println("Ma SV: " + maSV);
            System.out.println("Diem TB: " + diemTB);
        }
    }

    public static void main(String[] args) {
        Student student = new Student("Nguyen Van A", 20, "SV001", 8.5);
        student.display();
    }
}