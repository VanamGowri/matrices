public class LargestMatrix {
    public static void main(String[] args) {

        int a[][]={{3,9},{5,2}};
        int max=a[0][0];

        for(int i=0;i<2;i++)
            for(int j=0;j<2;j++)
                if(a[i][j]>max)
                    max=a[i][j];

        System.out.println("Largest = "+max);
    }
}