import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class LogFile {
    Path path;
    LogFile(Path path){
        this.path = path;
    }
    void write(String message) throws IOException{
        try (var out = Files.newBufferedWriter(path)){
            out.write(message);
            out.close();
        }
    }
}