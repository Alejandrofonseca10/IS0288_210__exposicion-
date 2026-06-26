// Este es el "Cajero Automático" del banco donde metes tu tarjeta
public class MainBanco {
    
    public static void main(String[] args) {
        // 1. Creamos a los tres guardias de seguridad del banco
        ManejadorBanco seguridadTarjeta = new ValidarTarjeta();
        ManejadorBanco seguridadPin = new ValidarPIN();
        ManejadorBanco seguridadFondos = new ValidarFondos();

        // 2. LA CADENA: Los ponemos en fila en el pasillo del banco.
        // Primero la tarjeta, luego el PIN, y al final revisamos el dinero.
        seguridadTarjeta.setSiguiente(seguridadPin);
        seguridadPin.setSiguiente(seguridadFondos);

        // 3. Un cliente llega al cajero e intenta sacar $500 
        System.out.println("--- 🏦 Intento de Retiro Bancario ---");
        
        // Le damos los datos al PRIMER guardia de la fila:
        // (Número de tarjeta, PIN secreto, ¿Cuánto dinero quiere sacar?)
        seguridadTarjeta.procesarRetiro("1234-5678", 4321, 500);
    }
}

// ========================================================
// EL MANUAL DE SEGURIDAD DEL BANCO (Clase Base)
// ========================================================
abstract class ManejadorBanco {
    // Guarda quién es el siguiente guardia en el pasillo
    protected ManejadorBanco siguiente;

    // Método para conectar a un guardia con el que va después
    public void setSiguiente(ManejadorBanco siguiente) {
        this.siguiente = siguiente;
    }

    // Todos los guardias deben saber cómo revisar la petición de retiro
    public abstract void procesarRetiro(String numeroTarjeta, int pin, int montoARetirar);
}

// ========================================================
// GUARDIA 1: El detector de tarjetas plásticas (Clase Concreta)
// ========================================================
class ValidarTarjeta extends ManejadorBanco {
    @Override
    public void procesarRetiro(String numeroTarjeta, int pin, int montoARetirar) {
        // Imagina que la única tarjeta real del banco es "1234-5678"
        if (!numeroTarjeta.equals("1234-5678")) {
            System.out.println("Guardia 1 dice: ¡Esta tarjeta es de juguete! Retiro cancelado. ❌");
            return; // ¡Se acaba el proceso! El banco se bloquea aquí.
        }
        
        System.out.println("Guardia 1 dice: Tarjeta válida. ¡Pasa al siguiente control!");
        
        // LA CADENA EN ACCIÓN: Le pasa el turno al guardia del PIN
        if (this.siguiente != null) {
            this.siguiente.procesarRetiro(numeroTarjeta, pin, montoARetirar);
        }
    }
}

// ========================================================
// GUARDIA 2: El revisor del PIN secreto (Clase Concreta)
// ========================================================
class ValidarPIN extends ManejadorBanco {
    @Override
    public void procesarRetiro(String numeroTarjeta, int pin, int montoARetirar) {
        // El PIN correcto guardado en el banco es 4321
        if (pin != 4321) {
            System.out.println("Guardia 2 dice: ¡PIN incorrecto! Alerta de seguridad. Retiro cancelado. ❌");
            return; // ¡Se acaba el proceso!
        }
        
        System.out.println("Guardia 2 dice: PIN correcto. ¡Pasa al último control!");
        
        // LA CADENA EN ACCIÓN: Le pasa el turno al guardia del dinero
        if (this.siguiente != null) {
            this.siguiente.procesarRetiro(numeroTarjeta, pin, montoARetirar);
        }
    }
}

// ========================================================
// GUARDIA 3: El contador de dinero de la bóveda (Clase Concreta)
// ========================================================
class ValidarFondos extends ManejadorBanco {
    // Imagina que en tu cuenta guardas $1,000 dólares
    private int dineroEnCuenta = 1000;

    @Override
    public void procesarRetiro(String numeroTarjeta, int pin, int montoARetirar) {
        // Revisa si estás pidiendo más dinero del que tienes
        if (montoARetirar > dineroEnCuenta) {
            System.out.println("Guardia 3 dice: ¡No tienes tanto dinero en tu cuenta! Retiro cancelado. ❌");
            return; // ¡Se acaba el proceso!
        }
        
        // Si pasaste todas las pruebas... ¡El dinero es tuyo!
        System.out.println("Guardia 3 dice: ¡Tienes fondos suficientes!");
        System.out.println("💰 [Cajero] ¡Clinc, clinc! Aquí tienes tus $" + montoARetirar + " dólares. ¡Adiós! 💸");
    }
}