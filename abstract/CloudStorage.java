
abstract class CloudFile {

    String fileName;
    double fileSize;

    static final double MAX_FILE_SIZE = 1000;

    CloudFile(String fileName, double fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    boolean validateFile() {
        if (fileSize > 0 && fileSize <= MAX_FILE_SIZE) {
            System.out.println("File validation successful");
            return true;
        } else {
            System.out.println("Invalid file size");
            return false;
        }
    }

    abstract double calculateStorageCost();

    void displayFile() {
        System.out.println("File Name: " + fileName);
        System.out.println("File Size: " + fileSize + " MB");
    }
}

class ImageFile extends CloudFile {

    ImageFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 0.5;
    }
}

class VideoFile extends CloudFile {

    VideoFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 2.0;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 0.2;
    }
}

public class CloudStorage {
    public static void main(String[] args) {

        CloudFile f1 = new ImageFile("Photo.jpg", 100);
        CloudFile f2 = new VideoFile("Movie.mp4", 200);
        CloudFile f3 = new DocumentFile("Notes.pdf", 50);

        CloudFile[] files = {f1, f2, f3};

        for (CloudFile file : files) {

            file.displayFile();

            if (file.validateFile()) {
                System.out.println("Storage Cost: " +
                    file.calculateStorageCost());
            }

            System.out.println();
        }
    }
}
