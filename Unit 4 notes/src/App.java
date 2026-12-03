public class App {
    public static void main(String[] args) throws Exception {
        int[] firstArray = {1,2,3,4,5,6,7,8,9,10};
        int[] secondArray = new int[5];
        int firstArrayLength = firstArray.length;


       /* for(int i=0;i<firstArray.length; i++){
            System.out.println(firstArray[i]);
        }
        for(int i=0;i<secondArray.length; i++){
            System.out.println(secondArray[i]);
        }*/

        /*int sum = 0;
        for(int i=0;i<firstArray.length;i++){
            int num = firstArray[i];
            sum+=num;
        }
        System.out.println(sum);*/
        
       /*for(int i=0;i<firstArray.length;i++){
            if(firstArray[i] == 11){
                System.out.println(i);
                break;
            }
        }*/

        /*//make a new array that's twice the length of the firtArray
        int[] thirdArray = new int[firstArray.length*2];

        //copy all the values from firstArray into it
        for(int i=0;i<firstArrayLength;i++){
            thirdArray[i] = firstArray[i];
        }

        //fill the rest of the array with random values
        for(int i=firstArray.length; i<firstArray.length;i++){
            thirdArray[i] = (int)(Math.random());
        }
        
        //enhanced for loops
        String[] words = {"hi", "the", "no"};
        for(String x: words){
            System.out.println(x);
        }
        */
/*
        String[] grades = {"A","C","B","A","B"};
        int count = 0;
        for(int i=0;i<grades.length;i++){
            if(grades[i].equals("A")){
                count++;
            }
        }
        //System.out.println(count);

        int[] scores = {80,92,91,68,88};
        //set minIndex
        int minIndex=scores[1];
        //you could also use int min = Integer.MAX_VALUE;

        for(int i=0;i<scores.length;i++){
            if(scores[i] < minIndex){
                minIndex = scores[i];
            }
        }

        int[] XArray = {1,2,3,4,5,6};
        int[] TempXArray = new int[XArray.length];
        //int minIndexXArray = TempXArray[1];

        for(int i=0;i<XArray.length;i++){
            TempXArray[i] = XArray[XArray.length - (i+1)];
        }
        for(int i = 0; i<TempXArray.length;i++){
            XArray[i] = TempXArray[i];
        }
        for(int i = 0; i<XArray.length;i++){
            System.out.println(TempXArray[i]);
        }
        
        int[] second = {12,13,14,15,16};
       int[] temp2 = new int [second.length];

       //shift to the right
       for(int i = 0; i<second.length -1; i++){
            temp2[i+1] = second[i];
       }
       temp2[0] = second[second.length-1];
       second = temp2;

       //shift to the left
       int[]third = {12,13,14,15,16};
       int []temp3 = new int[third.length];

       for(int i =1; i<second.length;i++){
        temp3[i-1] = third[i];
       }
       temp3[third.length] = third[0];
       third = temp3;

        //Duplicate Example
        int[] a1 = {10,10,10,10,10,10,10};
       boolean hasDuplicate = false;
       for(int i=0;i<a1.length-1;i++){
            for(int j=i+1;j<a1.length;j++){
                if(a1[i] == a1[j]){
                    System.out.println("there is a duplicate at index " + i + " and " + j);
                    hasDuplicate = true;
                }
            }
       }

       System.out.println(hasDuplicate);
*/

        int[] exam1 = {80, 81, 85};
        int[] exam2 = {100, 100, 90};
        int[] exam3 = {50, 80, 100};
        int[] exam4 = {100, 100, 2};

        int[] [] gradebook = {exam1, exam2, exam3, exam4};

        //row traversal
        for(int i=0; i<gradebook.length; i++){
            for(int j=0; j<gradebook[i].length; j++){
                //System.out.println(gradebook[i][j]);
            }
        }

        //column traversal
        for(int i=0; i<gradebook[i].length; i++){
            for(int j=0; j<gradebook.length; j++){
                System.out.println(gradebook[j][i]);
            }
}
}
}