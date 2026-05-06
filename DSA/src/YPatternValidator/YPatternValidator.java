package YPatternValidator;

import java.util.*;

public class YPatternValidator  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matrix = new int[5][5];

        System.out.println("Enter 5x5 matrix values (only 0, 1, or 2):");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        int isY = isValidYStructure(matrix);
        System.out.println("Y structure valid: " + isY);
    }
    public static int isValidYStructure(int[][] matrix) {
        int length=matrix.length-1;
        int start=0;
        LinkedHashMap<Integer,Integer> yPattern = new LinkedHashMap<>();
        LinkedHashMap<Integer,Integer> backGround = new LinkedHashMap<>();
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){
                if((j==start || j== length)){//&&(start!=length)
                   yPattern.put(matrix[i][j], yPattern.getOrDefault(matrix[i][j],0)+1);
                   System.out.println("yPattern: "+yPattern);
                }/*else if (start == length && start == j){
                    yPattern.put(matrix[i][j], yPattern.getOrDefault(matrix[i][j],0)+1);
                    System.out.println(yPattern);
                }*/else {
                    backGround.put(matrix[i][j], backGround.getOrDefault(matrix[i][j],0)+1);
                    System.out.println("Background: "+backGround);
                }
            }
            if(start != length){
                start++;
                length--;
            }
        }
        List<Integer> yPatternValue = new ArrayList<>(yPattern.values());
        while(yPatternValue.size() !=3){
            yPatternValue.add(0);
        }
        Collections.sort(yPatternValue);
        System.out.println(yPatternValue);
        List<Integer> backGroundValue = new ArrayList<>(backGround.values());
        while(backGroundValue.size() !=3){
            backGroundValue.add(0);
        }
        Collections.sort(backGroundValue);
        System.out.println(backGroundValue);
        return (yPatternValue.get(0)+yPatternValue.get(1)+backGroundValue.get(0)+backGroundValue.get(1));

    }

}
