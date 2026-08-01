import java.util.Scanner;
public class multiplymatrix {
    int a[][],b[][],c[][];
    public void inputData(){
        a = new int[3][3];
        b = new int[3][3];
        c = new int[3][3];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                a[i][j] = sc.nextInt();
            }
        }

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                b[i][j] = sc.nextInt();
            }
        }
    }


//     public void addMatrix(){
//         int sum=0;
//             for(int i =0;i<3;i++){
//                 for(int j=0;j<3;j++){
//                   c[i][j] = a[i][j] + b[i][j];
//                 }
//             }
//         }

// public void multiply(){
//     for(int i=0;i<3;i++){
//         for(int j=0;j<3;j++){
//             c[i][j] = 0;
//             for(int k=0;k<3;k++){
//                 c[i][j] += a[i][k] * b[k][j];
//             }
//         }
//     }
// }



// public void transpose(){
//     for(int i=0;i<3;i++){
//         for(int j=0;j<3;j++){
//             c[i][j] = a[j][i];
//         }
//     }
// }


// public void determinant(){
//     for(int i=0;i<3;i++){
//         for(int j=0;j<3;j++){
//             c[i][j] = a[0][1] * a[]
//         }
//     }
// }

        public void displayResult(){
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    System.out.print(c[i][j]+ " ");
                }
            
            System.out.println();
            }
        }
    public static void main(String[] args){
        multiplymatrix m = new multiplymatrix();
        m.inputData();
        // m.transpose();
    //  m.multiply();
       m.displayResult(); 
        
          
    }
}













