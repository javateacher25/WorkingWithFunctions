void main() {

//    String firstname = IO.readln("Please Enter Your Firstname: ");
//    String lastname = IO.readln("Please Enter Your Lastname: ");
//
//    System.out.println(sum(4,7));
//    printName(firstname,lastname);
    int firstValue = Integer.parseInt(IO.readln("please enter the First Value:"));
    int secondValue = Integer.parseInt(IO.readln("please enter the Second Value:"));

    System.out.println(firstValue+" + "+secondValue+" = "+sum(firstValue, secondValue));

}

int sum(int firstValue,int secondValue) {
    return firstValue + secondValue;
}

void printName(String firstName,String lastName) {
    System.out.println(firstName+" "+lastName);
}