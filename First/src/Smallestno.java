public class Smallestno
{
    public static void main(String[]args)
    {
        int minIndex = 0;
        int minElement = 0;
        int arr [] = {18,88,23,56,34,98};
        for(int i = 0; i < arr.length - 1; i++)
        {
            if(arr [i] <= arr[minIndex])
            {
                minIndex = i;
            }
            minElement = arr[minIndex];
        }
        arr[minIndex] = Integer.MAX_VALUE;
        minIndex = 0;

        for(int i = 0; i < arr.length - 1; i++)
        {
            if(arr[i] <= arr[minIndex])
            {
                minIndex = i;
            }
            System.out.println(minElement);
            System.out.println(arr[minIndex]);
        }

    }


}
