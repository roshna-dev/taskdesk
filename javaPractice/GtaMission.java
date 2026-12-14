public class GtaMission {
    static void main(){
        String fuelRemainingText ="50";

        try{
        int fuelRemaining = Integer.parseInt(fuelRemainingText);
        System.out.println("Fuel remaining text: "+fuelRemainingText);
    } catch(NumberFormatException e){
            System.out.println("Reason:"+e.getMessage());
            System.out.println("Mission failed");
        } finally{
            System.out.println("Returning to checkout...");
        }

        }
}
