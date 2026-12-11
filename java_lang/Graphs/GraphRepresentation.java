import java.util.Collections;

public class GraphRepresentation {
    
    private 
    public static void main(String[] args){
        
        Map<Integer, ArrayList<Integer>> adj = new HashMap<>();
        
        for(int[] req : prerequisites){
            int u = req[0];
            int v = req[1];

            adj.computeIfAbsent(u,key-> new ArrayList<>()).add(v)
        }

    }
}
