import java.io.*;

public class SerDeser {
    String filename;

    public SerDeser(String filename) {
        this.filename = filename;
    }

    public void serialize(Object object) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(object);
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filename);
        } catch (IOException e) {
            System.err.println("Some problem with writing an object");
        }
    }

    public Object deserialize(String filename) {

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {

            return in.readObject();

        } catch (IOException e) {
            System.err.println("Some problem with reading an object");
        } catch (ClassNotFoundException e) {
            System.err.println("Some deserialization problem");
        }
        return null;
    }
}