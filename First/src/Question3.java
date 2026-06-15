public class Question3
{
    public static void main(String[]args)
    {
        int[] arr = {10,20,30,40,50};
        int s = 0;
        int e = arr.length - 1;
        while(s<e) {
            int temp;
            temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;
            s++;
            e--;
        }
        for(int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }
    }
}
