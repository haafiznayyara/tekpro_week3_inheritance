/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor_3;

/**
 *
 * @author HAAFIZ
 */
abstract class Sortable {
    public abstract int compare(Sortable b);
    
    public static void shell_sort(Sortable[] a){
        int n = a.length;

        // mulai dari gap besar, lalu diperkecil
        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {

                Sortable temp = a[i];
                int j = i;

                // bandingkan pakai compare()
                while (j >= gap && a[j - gap].compare(temp) > 0) {
                    a[j] = a[j - gap];
                    j -= gap;
                }

                a[j] = temp;
            }
        }
    }
}
