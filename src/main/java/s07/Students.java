package s07;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


import com.sun.jdi.Value;
public class Students {
    Map<String, Integer> marks;
    Students(Map<String, Integer> marks){
        this.marks = marks;
    }
    public List<String> outputList (){
        return this.marks.keySet().stream().sorted().toList();
    }

    public List<String> topP(int P){
        int output_size = (int) Math.ceil(this.marks.size() * (P / 100.0));
        return this.marks.entrySet().stream().sorted(Map.Entry.comparingByValue().reversed()).limit(output_size).map(Map.Entry::getKey).toList();
    }

    public double median(){
        int list_size = this.marks.size();
        List<Integer> values = new ArrayList<>(this.marks.values());
        Collections.sort(values);
        if (list_size % 2 == 0){
            return (values.get(list_size / 2 - 1) + values.get((list_size / 2))) / 2;
        }else{
            return values.get((list_size / 2));
        }
        
    }
}
