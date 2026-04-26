package test.loops;

public class MyLoops {

    public void iterating(){
        int[] arr = new int[] {1,2,3,4,5,6,7,8,9};
        int[] arr2 = new int[] {1,2,3,4,5,6,7,8,9};
        outerLabel: for(int val: arr){
            System.out.println(val);
            innerLabel: for(int val2: arr2){
                System.out.println(val);
                if(val2 == 3){
                    break outerLabel;
                }
            }
            break outerLabel;
        }
    }
}
