import java.util.*;

class Data{
    String name;
    int age;
    int id;

    public Data(String name, int age, int id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }
}

public class ArrayListPractice {
    public static void main(String[] args) {
        ArrayList<Data> strList = new ArrayList<>();
        Data data1 = new Data("Alice", 25, 1);
        Data data2 = new Data("Bob", 30, 2);
        strList.add(data1);
        strList.add(data2);
        


        for (int i = 0; i < strList.size(); i++) {
            System.out.println(strList.get(i).name + " " + strList.get(i).age + " " + strList.get(i).id);
        }

        Scanner scan = new Scanner(System.in);
        /*int sze = scan.nextInt();
        int sum = 0;
        ArrayList <Integer> arrVal = new ArrayList<>();
        for(int i = 0; i< sze; i++)
        {
            int val = scan.nextInt();
            arrVal.add(val);

            if(val%2== 0)
            {
                sum = sum + val;
            }
        }
        System.out.println("Sum of even numbers: " + sum + " and the array values are: " + arrVal);

*/

     /* ArrayList <Integer> arrVal1 = new ArrayList<>();
        int szee = scan.nextInt();
        for (int i = 0; i < szee; i ++)
        {
            int val =  scan.nextInt();
            if(val == i )
            {
               arrVal1.add(val);
            }

        }
        System.out.println("Array values are: " + arrVal1);
        */

        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        //Scanner scan = new Scanner(System.in);
        int sze = scan.nextInt();
        int product1 = 1, product2 = 1;
        for (int i = 0 ;i < sze; i ++ )
        {
            int val = scan.nextInt();
            arr1.add(val);
            product1 = product1 * val;
        }
        
        for(int i = 0 ; i < sze; i ++)
        {
             int val = scan.nextInt();
             arr2.add(val);
             product2 = product2 * val;
        }
        if(product1 == product2)
        {
            System.out.print(1);
        }
        else
        {
            System.out.print(0);
        }
    }

}
