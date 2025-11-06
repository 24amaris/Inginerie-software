public class Main {
    public static void main(String[] args) {

        DataSource ds =
                new CompressDecorator(
                        new EncryptionDecorator(
                                new StorageDataSource()
                        )
                );

        ds.Write("Hello! Testarea e gata!");
        System.out.println("Read result: " + ds.Read());
    }
}
