package h2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class H2_main {
    public static void main(String[] args) {

        int i = 2;
        int j = 10;
        int k = 9;
        int max = 12;
        int min = 3;

        if (i > j && i > k && i > max && i > min){
            max = i;
            System.out.println(max);
        }

        if (j > i && j > k && j > max && j > min){
            max = j;
            System.out.println(max);
        }
        if (k > i && k > j && k > max && k > min){
            max = k;
            System.out.println(max);
        }
        if (min > i && min > j && min > k && min > max){
            max = min;
            System.out.println(max);
        }
        else {
            System.out.println(max);
        }
        if (i < j && i < k && i < max && i < min){
            min = i;
            System.out.println(min);
        }
        if (j < i && j < k && j < max && j < min){
            min = j;
            System.out.println(min);
        }
        if (k < i && k < j && k < max && k < min){
            min = k;
            System.out.println(min);
        }
        if (max < i && max < j && max < k && max > min){
            min = max;
            System.out.println(min);
        }
        else {
            System.out.println(min);
        }


    }
    }
