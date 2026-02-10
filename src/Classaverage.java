public class Classaverage {
     public static double calculateClassaverage(double score1, double score2){
         return( score1 +score2)/2;
     }
     public static double calculateClassaverage(double score1 , double score2, double score3){
         return(score1 +score2 +score3 );
     }
     public static double calculatorClassaverage(double[]scores){
         double sum = 0;

         for(double score : scores){
             sum += score;
         }
         return sum / scores.length;
     }
     public static void main(String[] args){
         System.out.println(calculateClassaverage(12,23));
         System.out.println(calculateClassaverage(23,14,17));
         System.out.println(calculatorClassaverage(new double []{ 38,24,93}));
     }
}
