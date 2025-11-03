// import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Scanner;
// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    
    int a = scanner.nextInt();
  
    
    for(int i = 0; i < a; i++) {
      System.out.println("*".repeat(5));
    }
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}