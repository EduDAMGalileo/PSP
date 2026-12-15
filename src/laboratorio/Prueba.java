package laboratorio;

public class Prueba {
  
      public static void main(String[] args) throws Exception {
          ServidorInestable a = new ServidorInestable(2);
          String r = Reintentos.conReintentos(() -> a.consultar(), 3);
          System.out.println("Resultado: " + r);
          System.out.println();
  
          ServidorInestable b = new ServidorInestable(0);
          String r2 = Reintentos.conReintentos(b::consultar, 3);
          System.out.println("Resultado: " + r2);
          System.out.println();
  
          int n = Reintentos.conReintentos(() -> "servidor-1".length(), 1);
          System.out.println("Resultado: " + n);
          System.out.println();
  
          ServidorInestable c = new ServidorInestable(5);
          try {
              Reintentos.conReintentos(c::consultar, 3);
          } catch (Exception e) {
              System.out.println("Sin exito tras 3 intentos: " + e.getMessage());
          }
      }
  }
