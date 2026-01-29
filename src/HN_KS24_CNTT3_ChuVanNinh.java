
import java.util.Scanner;
public class HN_KS24_CNTT3_ChuVanNinh {

    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);

        String[] mssv = new String[100];
        int count = 0;
        int choice;

        do{
            System.out.println("\n===== MENU =====");
            System.out.println("1. Hiển thị MSSV");
            System.out.println("2. Thêm MSSV");
            System.out.println("3. Cập nhật MSSV");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice){
                case 1:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println(i + " - " + mssv[i]);
                        }
                    }
                    break;
                case 2:
                    if (count == 100) {
                        System.out.println("Danh sách đầy!");
                    } else {
                        String newMssv;
                        boolean valid;

                        do {
                            System.out.print("Nhập MSSV: ");
                            newMssv = sc.nextLine();
                            valid = true;

                            if (newMssv.length() != 8 || newMssv.charAt(0) != 'B') {
                                valid = false;
                            } else {
                                for (int i = 1; i < 8; i++) {
                                    if (newMssv.charAt(i) < '0' || newMssv.charAt(i) > '9') {
                                        valid = false;
                                        break;
                                    }
                                }
                            }

                            if (!valid) {
                                System.out.println("Sai định dạng! (Bxxxxxxx)");
                            }

                        } while (!valid);

                        mssv[count] = newMssv;
                        count++;
                        System.out.println("Thêm thành công!");
                    }
                    break;
                case 3:
                    System.out.print("Nhập index cần sửa: ");
                    int index = Integer.parseInt(sc.nextLine());

                    if (index < 0 || index >= count) {
                        System.out.println("Index không hợp lệ!");
                    } else {
                        System.out.print("Nhập MSSV mới: ");
                        mssv[index] = sc.nextLine();
                        System.out.println("Cập nhật thành công!");
                    }
                    break;
                case 4:
                    break;
                case 5:
                    System.out.print("Nhập chuỗi cần tìm: ");
                    String key = sc.nextLine().toLowerCase();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (mssv[i].toLowerCase().contains(key)) {
                            System.out.println(mssv[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không có kết quả!");
                    }

                    break;
                case 6:

                    break;
                default:
                    break;
            }



        }while (choice != 6);

    }

}
