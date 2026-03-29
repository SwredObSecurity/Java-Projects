//Coding excercise using Java Random class

import java.util.Random;

class RandomClass{

public static void main(String[]args){

Random clip = new Random ();

int number;

for (int counter =1; counter<=10; counter++){

number =1+clip.nextInt(10);

System.out.println(number+"");

}
}
}