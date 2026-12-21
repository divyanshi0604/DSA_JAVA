import java.util.*;
public class PQ_Objects{
    static class student implements Comparable<student>{
        String name;
        int rank;

        public student(String name, int rank){
            this.rank=rank;
            this.name=name;
        }

        @Override
        public int compareTo(student s2){
            return this.rank-s2.rank;
        }
    }
    public static void main(String args[]){
        PriorityQueue<student> PQ = new PriorityQueue<>();
        PQ.add(new student("shri", 1));
        PQ.add(new student("devi", 2));
        PQ.add(new student("maitreyi", 10));
        PQ.add(new student("tapi", 7));
        PQ.add(new student("gangotri", 9));
        

        while(!PQ.isEmpty()){
            System.out.println(PQ.peek().name + "->" + PQ.peek().rank);
            PQ.remove();
        }

    }
}