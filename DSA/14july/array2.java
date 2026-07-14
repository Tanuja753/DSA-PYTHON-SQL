// finding second largest element
class Demo{
    static int second_largest(int arr[]){
        int maxele=Integer.MIN_VALUE;
        int second_max=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxele){
                maxele=arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>second_max & arr[i]!=maxele){
                second_max=arr[i];
            }
        }
        return second_max;

    }
    public static void main(String[]args){
        int arr[]=new int[]{42,6,1,5,25,65,98};
        int second_large=second_largest(arr);
        System.out.println(second_large);
    }
}