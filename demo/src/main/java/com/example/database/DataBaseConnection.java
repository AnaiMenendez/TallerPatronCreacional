package com.example.database;
public class DataBaseConnection {
    // Instancia única y volátil para asegurar hilos seguros (Thread-safe)
    private static volatile DataBaseConnection instance;

    // Constructor privado evita instanciación externa
    private DataBaseConnection() {
        System.out.println("Conexión con la Base de Datos Inicializada.");
    }

    // Punto de acceso global
    public static DataBaseConnection getInstance() {
        if (instance == null) {
            synchronized (DataBaseConnection.class) {
                if (instance == null) {
                    instance = new DataBaseConnection();
                }
            }
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Ejecutando consulta: " + sql);
    }
}
