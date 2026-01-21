import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Service {
    static Scanner sc=new Scanner(System.in);
    public static Integer nearer_distance(int id, HashSet<Integer> list){
        int min_id=Integer.MAX_VALUE;
        int result=id;
        for(int a:list){
            int min=Math.min(min_id,Math.abs(id-a));
            if(min<min_id) {
                min_id = min;
                result=a;
            }
        }
       return result;
    }
    public static void get_request(HashSet<Integer> hash){
        for(int i=0;i<3;i++){
            System.out.println("enter the floor u want to go: ");
            int no=sc.nextInt();
            if(no==0){
                break;
            }
            hash.add(no);
        }
    }
    public static boolean ishashEmpty(HashSet<Integer> hash){
        if(hash.isEmpty()){
            return true;
        }
        return false;
    }
}
