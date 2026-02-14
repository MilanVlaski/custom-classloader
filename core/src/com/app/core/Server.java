package com.app.core;

import java.io.*;
import java.net.*;
import java.io.File;

public class Server {
    private static Message messageService;

    public static void main(String[] args) throws Exception {
        int port = 8000;
        File modulesDir = new File("bin/plugins/module1");
        loadWorker(modulesDir);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Listening on port " + port);
            System.out.println("Send 'reload' to refresh. Anything else for "
                + "message 'hello 1'");

            while (true) {
                try (Socket client = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                     PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {

                    String line = in.readLine();
                    if ("reload".equalsIgnoreCase(line)) {
                        loadWorker(modulesDir);
                        out.println("Module reloaded");
                    } else {
                        out.println(messageService.message());
                    }
                }
            }
        }
    }

    private static void loadWorker(File classesDir) throws Exception {
        try (PluginLoader loader = new PluginLoader(classesDir.toURI())) {
            Class<?> clazz = loader.loadClass("com.app.plugin.ModuleImpl");
            messageService = (Message) clazz.getDeclaredConstructor().newInstance();
        }
    }
}
