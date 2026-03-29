//Java For Dummies Listing 9-4: Two Ways To The Same Thing

/* use this constructor

   public Temperature(double whatever) {
   number = whatever;
   scale = TempScale.FAHRENHEIT;
   }
 */

/* or use this constructor

   public Temperature(double number) {
   this.number = number;
   scale = TempScale.FAHRENHEIT;
   }
 */

//...but don't use both in your code