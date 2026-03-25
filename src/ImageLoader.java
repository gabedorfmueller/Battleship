package battleship;

import javax.swing.ImageIcon;

public class ImageLoader {

    // Stub for future enhancement (images instead of text).
    // You can later load icons from resources if desired.
    public static ImageIcon loadIcon(String path) {
        java.net.URL url = ImageLoader.class.getResource(path);
        if (url != null) {
            return new ImageIcon(url);
        }
        return null;
    }
}