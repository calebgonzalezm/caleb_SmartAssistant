package caleb_SmartAssistant;

public class Main {

    public static void main(String[] args) {

        // Crear una sesión de chat
        ChatSession session = new ChatSession("session-001");
        session.registerMessage();
        session.registerMessage();

        System.out.println("ID de sesión: " + session.getSessionId());
        System.out.println("Mensajes registrados: " + session.getMessageCount());

        // Crear un analizador de mensajes
        MessageAnalyzer analyzer = new MessageAnalyzer();
        analyzer.analyzeMessage("Hola, ¿cómo estás?");
        analyzer.analyzeMessage("Esto es una prueba.");

        System.out.println("Longitud media: " + analyzer.getAverageLength());
        System.out.println("¿Es pregunta?: " + analyzer.isQuestion("¿Vienes mañana?"));
    }
}

