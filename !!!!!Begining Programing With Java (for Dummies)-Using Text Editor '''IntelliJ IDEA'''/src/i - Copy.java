/*
 *  This is not real code:
 */
void display () {
    var currency = NumberFormat.getCurrencyInstance();

    out.print("The account with the last name ");
    out.print("Aju");
    out.print(" and ID number ");
    out.print(9936);
    out.print(" has balance ");
    out.println(currency.format(8734.00));
}