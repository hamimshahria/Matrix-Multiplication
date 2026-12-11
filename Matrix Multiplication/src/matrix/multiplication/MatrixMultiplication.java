
package matrix.multiplication;

public class MatrixMultiplication {

    public static void main(String[] args) {
    int i;
        int j;
        int k;
        int A[][]={{1,2,3},{4,5,6},{7,8,9}};
        int B[][]={{9,8,7},{6,5,4},{3,2,1}};
        int C[][]= new int [3][3];
        for(i=0; i<3; i++)
        {
            for(j=0; j<3; j++)
            {
                for(k=0; k<3; k++)
                {
                    C[i][j]+=A[i][k]*B[k][j];
                }
            }
        }
        for(i=0; i<3; i++)
        {
            for(j=0; j<3; j++)
            {
               System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}
