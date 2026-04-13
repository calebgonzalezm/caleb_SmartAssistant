package caleb_SmartAssistant;

/**
 * Analiza mensajes de texto enviados por el usuario al asistente.
 * Permite calcular la longitud media y detectar si un mensaje parece una pregunta.
 *
 * @author Caleb
 * @version 1.0
 * @since 1.0
 */
public class MessageAnalyzer {

    /**
     * Número total de mensajes analizados.
     */
    private int totalMessages;

    /**
     * Suma total de caracteres de todos los mensajes analizados.
     */
    private int totalCharacters;

    /**
     * Crea un nuevo analizador de mensajes con contadores inicializados a cero.
     */
    public MessageAnalyzer() {
        this.totalMessages = 0;
        this.totalCharacters = 0;
    }

    /**
     * Registra y analiza un nuevo mensaje.
     * Actualiza el número total de mensajes y el total de caracteres.
     *
     * @param message mensaje de texto a analizar; no puede ser {@code null}
     * @throws IllegalArgumentException si {@code message} es {@code null}
     */
    public void analyzeMessage(String message) {
        if (message == null) {
            throw new IllegalArgumentException("El mensaje no puede ser nulo");
        }
        totalMessages++;
        totalCharacters += message.length();
    }

    /**
     * Calcula la longitud media de los mensajes analizados.
     *
     * @return longitud media de los mensajes; 0 si no se ha analizado ningún mensaje
     */
    public double getAverageLength() {
        if (totalMessages == 0) {
            return 0.0;
        }
        return (double) totalCharacters / totalMessages;
    }

    /**
     * Indica si un mensaje parece ser una pregunta sencilla.
     * Se considera pregunta si termina en signo de interrogación.
     *
     * @param message mensaje a evaluar; no puede ser {@code null}
     * @return {@code true} si el mensaje termina en '?', {@code false} en caso contrario
     * @throws IllegalArgumentException si {@code message} es {@code null}
     */
    public boolean isQuestion(String message) {
        if (message == null) {
            throw new IllegalArgumentException("El mensaje no puede ser nulo");
        }
        return message.trim().endsWith("?");
    }

    /**
     * Método obsoleto que devuelve el número total de caracteres analizados.
     * Se recomienda usar {@link #getAverageLength()} para obtener información más útil.
     *
     * @return número total de caracteres analizados
     * @deprecated usar {@link #getAverageLength()} en su lugar
     */
    @Deprecated
    public int getTotalCharacters() {
        return totalCharacters;
    }
}
