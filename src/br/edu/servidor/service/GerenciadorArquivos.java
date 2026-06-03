package br.edu.servidor.service;

    import java.io.File;
    import java.util.ArrayList;
    import java.util.List;

public class GerenciadorArquivos {
    private final File folder = new File("archives");
    public List<String> listFiles() {
    List<String> files = new ArrayList<>();

    File[] list = folder.listFiles();

        if (list != null) {
            for (File f : list) {
                files.add(f.getName());
            }
        }

        return files;
    }

    public File getFile(String name) {
        return new File(folder, name);
    }
}
