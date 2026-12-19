public class Age {
    public static void main(String[] args) throws Exception {
        
        int age = -1;

        if (age <= 0) {
            System.out.println("Âge ne peut pas être inférieur à 0");
        }
        else if (age > 0 && age < 18) {
            System.out.println("Vous êtes mineur");
        }
        else {
            System.out.println("Vous êtes majeur");
        }

    }
}
