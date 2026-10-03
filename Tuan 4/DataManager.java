/* interface IData {
    void show(); // Mặc định là public abstract
}

class DataManager implements IData {
    // Cố tình KHÔNG ghi public
    void show() {
        System.out.println("Show Data");
    }
} */

// Lô xuất hiện: 'show()' in 'DataManager' clashes with 'show()' in 'IData'; cannot reduce visibility from 'public' to 'package-private'
// Vì ở interface, phương thức mặc định là public thì khi 1 lớp quyết định sở hữu interface đó và override,
// bắt buộc phải khai báo phạm vi truy cập là public

//                         *** SỬA LỖI ***

interface IData {
    void show();
}

class DataManager implements IData {
     public void show() {
        System.out.println("Show Data");
    }

    public static void main(String args[]) {
         DataManager DataMag = new DataManager();
         DataMag.show();
    }
}

