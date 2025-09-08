

class Selection{
    public static void main(String[] args) {
        int i,j;
        int[] arr={3,5,4,2,1};
      
        for(i=0;i<arr.length-1;i++){
              int min=i;
            for(j=i+1;j<arr.length;j++){
                if (arr[j]<arr[min]) {
                    min=j;
                    
                }
 }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;

        }
        for(i=0;i<arr.length;i++){
            System.out.println(arr[i]);

        }
    }
}