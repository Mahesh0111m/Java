import java.util.List;
import java.util.ArrayList;

public class list {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
//        list.add("Apple");
//        list.add("Banana");
//        list.add("Cherry");
//
//        for(int i=0; i<list.size(); i++){
//            System.out.println(list.get(i));
//        }

        list.add("low");
        list.add("high");


//        for(String str:list){
//            System.out.println(str);
//        }
//
//        list.add(1, "B");
//
//

        System.out.println(list.set(0 , "very low"));

        list.remove(1);

        for(String str:list){
            System.out.println(str);
        }



    }
}
