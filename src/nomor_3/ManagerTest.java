/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor_3;

/**
 *
 * @author HAAFIZ
 */
public class ManagerTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[3];

        staff[0] = new Manager("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[1] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);
        staff[2] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        
        for (int i = 0; i < 3; i++) {
            staff[i].raiseSalary(5);
        }

        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }
        
        System.out.println(" ");
        
        Sortable.shell_sort(staff);
        
        for (Employee e : staff) {
            e.print();
        }
    }
}
