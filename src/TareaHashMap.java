import java.util.HashMap;

public class TareaHashMap {
    public static void main(String[] args) {
        // 1. Crear el HashMap con claves iniciales
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Maggie");
        informacionPersonal.put("edad", 34);

        // 2. Modificar valor asociado a "ciudad"
        informacionPersonal.put("ciudad", "Loja");

        // Agregar nueva clave "profesion"
        informacionPersonal.put("profesion", "Trabajadora Social");

        // 3. Verificar si existe la clave "telefono"
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0963114917");
        }

        // 4. Eliminar la clave "edad"
        informacionPersonal.remove("edad");

        // 5. Imprimir el HashMap final
        System.out.println(informacionPersonal);
    }
}
