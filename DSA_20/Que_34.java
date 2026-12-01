import java.util.ArrayList;
import java.util.List;

public class Que_34 {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> res = new ArrayList<>();

        for(int h=0; h<12; h++){
            for(int m=0; m<60; m++){
                int count = Integer.bitCount(h)+Integer.bitCount(m);
                if(count==turnedOn){
                    res.add(h + ":" +(m<10 ? "0" : "") +m);
                } 
            }
        }
        return res;
        
    }

    public static void main(String[] args) {
        Que_34 obj = new Que_34();
        int turnedOn=1;
        List<String> result = obj.readBinaryWatch(turnedOn);
        System.out.println(result);
    }
}
