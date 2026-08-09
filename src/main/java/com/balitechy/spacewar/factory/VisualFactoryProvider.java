package com.balitechy.spacewar.factory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class VisualFactoryProvider {

    private VisualFactoryProvider() {
    }

    public static AbstractVisualFactory createFactory() {

        Properties properties = new Properties();

        String factoryClass = null;

        try {
            InputStream input =
                    VisualFactoryProvider.class
                            .getResourceAsStream("/visual.properties");

            if (input == null) {
                throw new IllegalStateException(
                        "No se encontró el archivo visual.properties"
                );
            }

            try {
                properties.load(input);
            } finally {
                input.close();
            }

            factoryClass =
                    properties.getProperty("visual.factory");

            if (factoryClass == null || factoryClass.trim().isEmpty()) {
                throw new IllegalStateException(
                        "No se configuró visual.factory"
                );
            }

            Class<?> clazz = Class.forName(factoryClass);

            return (AbstractVisualFactory)
                    clazz.getDeclaredConstructor().newInstance();

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Error leyendo visual.properties",
                    e
            );

        } catch (ReflectiveOperationException e) {

            throw new IllegalStateException(
                    "No se pudo crear la fábrica: " + factoryClass,
                    e
            );
        }
    }
}