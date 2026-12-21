public class largest_string{
    public static void main(String args[]){
        String[] fruits={"apple","banana", "mango", "orange"};

        String largest=fruits[0];

        for(int i=0; i<fruits.length; i++){
            if(fruits[i].compareTo(largest)>0){
                largest=fruits[i];
            }
        } System.out.println("largest string is " + largest);
    }
}