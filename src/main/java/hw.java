import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class hw {
    public static void main(String[] args) {
        minMax(2, 8);
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(3,6,8,1,10));
        sum(list);
        fill(5, list);
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(6,2,9,5,0));
        increase(1,list1);
        ArrayList<Worker> staff = new ArrayList<>();
        Worker Anton = new Worker("Антон", 29);
        staff.add(Anton);
        Worker Dana = new Worker("Дана", 19);
        staff.add(Dana);
        Worker Fred = new Worker("Фред", 23);
        staff.add(Fred);
        Worker Tom = new Worker("Том", 21);
        staff.add(Tom);
        staffName(staff);
        ageCheck(20,staff);
        averageAgeCheck(20, staff);
        youngest(staff);
    }

    public static void minMax(int min, int max){
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = min; i <= max; i++) {
            list.add(i);
        }
        System.out.println(list);
    }

    public static void sum(ArrayList<Integer> list){
        int num;
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            num = list.get(i);
            if (num > 5){
                sum += num;
            }
        }
        System.out.println(sum);
    }

    public static void fill(int a, ArrayList<Integer>list){
        for (int i = 0; i < list.size(); i++) {
           list.set(i,a);
        }
        System.out.println(list);
    }

    public static void increase(int b, ArrayList<Integer>list1) {

        for (int i = 0; i < list1.size(); i++) {
            list1.set(i, list1.get(i)+1);
        }
        System.out.println(list1);
    }

    public static void staffName(ArrayList<Worker>staff){
        ArrayList<String> names = new ArrayList<>();
        for (Worker worker : staff) {
            names.add(worker.getName());
        }
        System.out.println(names);
    }

    public static void ageCheck(int minAge, ArrayList<Worker>staff){
        ArrayList<Integer> ages = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        for (Worker worker : staff){
            ages.add(worker.getAge());
            names.add(worker.getName());
        }
        for (int i = 0; i < ages.size(); i++) {
            if (ages.get(i) < minAge){
                names.remove(i);
                System.out.println(names);
            }
        }
    }

    public static void averageAgeCheck(int minAverageAge, ArrayList<Worker>staff){
        ArrayList<Integer>ages = new ArrayList<>();
        ArrayList<String>names = new ArrayList<>();
        int averageAge = 0;
        int sum = 0;
        for (Worker worker : staff){
            ages.add(worker.getAge());
            names.add(worker.getName());
        }
        for (int i = 0; i < ages.size(); i++) {
            sum += ages.get(i);
        }
            averageAge = sum/ages.size();
        if (averageAge > minAverageAge){
            System.out.println("Средний возраст сотрудников превышает " + minAverageAge);
        }
        else {
            System.out.println("Средний возраст сотрудников не превышает " + minAverageAge);
        }
        System.out.println("Средний возраст сотрудников: " + averageAge);
    }


    public static void youngest(ArrayList<Worker>staff){
        ArrayList<Integer> ages = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        for (Worker worker : staff){
            ages.add(worker.getAge());
            names.add(worker.getName());
        }
        int youngestAge = ages.get(0);
        for (int i = 0; i < ages.size(); i++) {
            if (ages.get(i) < youngestAge){
                youngestAge = ages.get(i);
            }
        }
        System.out.println("Самый молодой человек обладает возрастом: " + youngestAge);
    }
}

