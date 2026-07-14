//finding largest element in an array

class Demo{
    static int largest_ele(int arr[]){
        int maxele=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxele){
                maxele=arr[i];
            }
        }
        return maxele;
    }
    public static void main(String []args){
        int arr[]=new int[]{4,6,32,67,43};
        int max=largest_ele(arr);
        System.out.println(max);
    }
}