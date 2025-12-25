package web.config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class AppContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {}

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        //---- Получаем все зареганные JDBC драйвера, в виде List используя Stream
        List<Driver> drivers = Collections.list(DriverManager.getDrivers())
                .stream()
                .filter(d -> d.getClass().getClassLoader() == Thread.currentThread().getContextClassLoader())
                .toList();
        if (!drivers.isEmpty()) {
            for (Driver d : drivers) {
                try {
                    System.out.println("Выгружаем JDBC драйвер: " + d);
                    DriverManager.deregisterDriver(d);
                } catch (SQLException ex) {
                    System.out.println("Произошла ошибка при выгрузке JDBC драйвер: " + d);
                }
            }
        } else {
            System.out.println("Нет JDBC драйверов для выгрузки.");
        }
    }
}
