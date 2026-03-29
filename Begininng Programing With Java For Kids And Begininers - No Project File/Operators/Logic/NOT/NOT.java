//Coding excercise using logical "OR"(||) operator

package NOT;

class NOT{

public static void main (String[]args){

boolean creditLoad = false;

boolean courseCompletion = false;

if(!creditLoad|courseCompletion){

System.out.println("He or She is ready to graduate from college");

}

else{

System.out.println("He or She is not ready to graduate from college");

}
}
}