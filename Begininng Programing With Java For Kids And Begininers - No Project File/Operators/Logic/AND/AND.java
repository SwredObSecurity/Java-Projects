//Coding excercise using logical "AND"(&&) operator

package AND;

class AND{

public static void main (String[]args){

int creditLoad = 120;

boolean courseCompletion = true;

if(creditLoad > 110 && courseCompletion){

System.out.println("He or She is ready to graduate from college");
}

else{

System.out.println("He or She is not ready to graduate from college");
}
}
}