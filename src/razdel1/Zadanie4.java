/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package razdel1;

/**
 *
 * @author Student
 */
public class Zadanie4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] array4 = new int[20];
        int[] n = new int[10];
        int[] k = new int[10];
        int col_chet = 0;
        int col_nechet = 0;
        System.out.println("Задан одномерный массив А[1..20]. Найти минимальный элемент среди\n" +
"элементов массива с n-го по k-й (n и k вводятся с клавиатуры)");
        System.out.println("Исходный массив: ");
        
        for (int i4 = 0; i4 < array4.length; i4++) {
            array4[i4] = (int) (Math.random() * 100 - 200);
            System.out.print(array4[i4] + " ");
        }
        System.out.println("");
        
        for (int i = 0; i < array4.length; i++) {
            if (i % 2 == 0) {

                n[col_chet] = array4[i];
                col_chet++;

            } else {
                k[col_nechet] = array4[i];
                col_nechet++;
            }
        }
        System.out.println("Массив четных индексов: ");
        for (int i = 0; i < n.length; i++) {
            System.out.print(n[i] + " ");

//System.out.print(b[i]+" ");
        }
        System.out.println("");
        System.out.println("Массив нечетных индексов: ");
        for (int i = 0; i < n.length; i++) {
            System.out.print(k[i] + " ");

//System.out.print(b[i]+" ");
        }
        System.out.println("");
    }
}

