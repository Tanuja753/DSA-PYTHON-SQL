//checking if array is sorted
class Demo{
    static boolean is_sorted(int arr[]){
        boolean s=false;
        for (int i = 0; i < arr.length; i++) {
            if(i != (arr.length -1)){
                if(arr[i]<arr[i+1]){
                s=true;
                }
                else{
                s=false;
                break;
                }
            }
        }
        return s;
    }
    public static void main(String []args){
        int arr[]=new int[]{2,4,5,6};
        boolean sort=is_sorted(arr);
        System.out.println(sort);
    }
}