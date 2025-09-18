import java.util.ArrayList;

public class ArrList{
    public static void main(String args[]){
        ArrayList<Integer> scores=new ArrayList<>();
        
        int avg=0;
        //to add multiple values at once
        /*ArrayList<Integer> numbers = new ArrayList<>();

        Collections.addAll(numbers, 10, 20, 30, 40, 50);*/
        scores.add(52);
        scores.add(55);
        scores.add(60);
        scores.add(52);
        scores.add(75);
        int max=scores.get(0);//initially max is first element of arraylist
        int s=scores.size();//size of arraylist

        //for each loop

        for(int score: scores){
            System.out.println(score);
            if(score>max){
                max=score;
            }
            avg+=score;

            
        }
        System.out.println("highest Score is:" + max);
        System.out.println("Avg Score is:" + avg/s);
        //scores.remove(4); removes element at index 4
        System.out.println("highest score is at index:"+scores.indexOf(  75));//returns index of mentioned value if not found returns -1 and if multiple same values are present returns first index
        System.out.println("Arraylist contains 52?: "+ scores.contains(52));
         System.out.println("Is Arraylist is empty?: "+ scores.isEmpty());
         //var.set(index, value)->used to update Arrat elemnet at the mentioned index
         //var.remove(index)->used to remove element at the mentioned index
            //var.clear()->used to clear the arraylist
            //var.lastIndexOf(value)->returns the last index of the mentioned value


        
        
    }
}

//output
/*52
55
60
52
75
highest Score is:75
Avg Score is:58
highest score is at index:4
Arraylist contains 52?: true
Is Arraylist is empty?: false
*/


