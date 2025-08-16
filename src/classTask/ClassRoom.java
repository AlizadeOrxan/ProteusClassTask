package classTask;

import java.util.Arrays;

public class ClassRoom {

    // C +
    // R +
    // U +
    // D +

    String [][] seats ;
    int rows ;
    int cols ;

    public ClassRoom(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        seats = new String[rows][cols];
    }


    public void createSeat(int row , int col,String name) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            if (seats[row][col] == null) {
                seats[row][col] = name;
                System.out.println("Student " + name + "added " + "[" + row + "][" + col + "] ");

            } else {
                System.out.println("Bu yer doludur ");
            }

        } else {
            System.out.println("Sinifde yer yoxdur  ");
        }
    }


    public void displaySeats() {
        for (String[] row : seats) {
            System.out.print(Arrays.toString(row));
        }
    }



    public void updateSeat(String oldName, String newName) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (oldName.equalsIgnoreCase(seats[i][j])) {
                    seats[i][j] = newName;
                    System.out.println("Yeni telebe eyleshdirildi" + seats[i][j]);
                    return;
                 }
            }
        }
        System.out.println("Bele bir telebe yoxdur ");
    }



    public boolean findStudent(String name){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (name.equalsIgnoreCase(seats[i][j])){
                    System.out.println("Telebe " + name + "tapildi index -> " + "["+  i +"][" + j + "]");
                    return true;
                }
            }
        }
        System.out.println("Bele bir telebe yoxdur -> " + name);
        return false;
    }


    public void removeStudent(String name){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (name.equalsIgnoreCase(seats[i][j])) {
                    seats[i][j] = null;
                    System.out.println("Telebe " + name + " silindi ") ;
                    return;
                }
            }
        }
        System.out.println("Silmek isteyidiniz telebe movcud deyil");
    }








}
