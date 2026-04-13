package caleb_SmartAssistant;

/**
 * Representa una sesión de chat entre un usuario y el asistente inteligente.
 * Gestiona el identificador de la sesión y el número de mensajes intercambiados.
 *
 * @author Caleb
 * @version 1.0
 * @since 1.0
 */
public class ChatSession {

    /**
     * Identificador único de la sesión.
     */
    private String sessionId;

    /**
     * Número total de mensajes enviados en la sesión.
     */
    private int messageCount;

    /**
     * Crea una nueva sesión de chat con el identificador indicado.
     *
     * @param sessionId identificador único de la sesión; no puede ser {@code null} ni vacío
     * @throws IllegalArgumentException si {@code sessionId} es {@code null} o está vacío
     */
    public ChatSession(String sessionId) {
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("El sessionId no puede ser nulo ni vacío");
        }
        this.sessionId = sessionId;
        this.messageCount = 0;
    }

    /**
     * Registra que se ha enviado un nuevo mensaje en la sesión.
     * Incrementa el contador interno de mensajes.
     */
    public void registerMessage() {
        messageCount++;
    }

    /**
     * Obtiene el número total de mensajes enviados en la sesión.
     *
     * @return número de mensajes registrados en esta sesión
     */
    public int getMessageCount() {
        return messageCount;
    }

    /**
     * Obtiene el identificador único de la sesión.
     *
     * @return identificador de la sesión
     */
    public String getSessionId() {
        return sessionId;
    }

    /**
     * Método obsoleto que devuelve una descripción simple de la sesión.
     * Se recomienda usar {@link #toString()} en su lugar.
     *
     * @return descripción básica de la sesión
     * @deprecated usar {@link #toString()} para obtener una descripción más completa
     */
    @Deprecated
    public String getLegacyDescription() {
        return "Sesión " + sessionId + " con " + messageCount + " mensajes.";
    }

    @Override
    public String toString() {
        return "ChatSession{id='" + sessionId + "', messageCount=" + messageCount + "}";
    }
}
