// 13

/*
    ImageUploader is a utility class for uploading images to a server via HTTP POST.
    It is used in AddContact to:
        1.	Upload the full profile image (profileImage)
        2.	Upload a small icon version (iconImage)
    Key features:
        •	Converts a Java Image to a BufferedImage and then to byte[].
        •	Sends the image as a multipart/form-data POST request to a specified URL.
        •	Prints the server response to confirm success.

*/

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;

public class ImageUploader {

    public static void uploadImage(int id,Image image, String uploadUrl) throws Exception {

        // Convert Image → BufferedImage
        BufferedImage buffered = new BufferedImage(
                image.getWidth(null),
                image.getHeight(null),
                BufferedImage.TYPE_INT_RGB
        );
        Graphics2D g = buffered.createGraphics();
        g.drawImage(image, 0, 0, null);
        g.dispose();

        // Convert BufferedImage → byte[]
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(buffered, "jpg", baos);
        baos.flush();
        byte[] imageBytes = baos.toByteArray();
        baos.close();

        // Multipart upload
        String boundary = "----WebKitFormBoundary" + System.currentTimeMillis();
        String LINE_FEED = "\r\n";

        HttpURLConnection conn = (HttpURLConnection) new URL(uploadUrl).openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

        OutputStream output = conn.getOutputStream();
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(output, "UTF-8"), true);

        // --- File header ---
        writer.append("--" + boundary).append(LINE_FEED);
        writer.append("Content-Disposition: form-data; name=\"file\"; filename=\"image"+id+".jpg\"")
                .append(LINE_FEED);
        writer.append("Content-Type: image/jpeg").append(LINE_FEED);
        writer.append(LINE_FEED).flush();

        // --- File bytes ---
        output.write(imageBytes);
        output.flush();

        writer.append(LINE_FEED).flush();

        // --- End multipart ---
        writer.append("--" + boundary + "--").append(LINE_FEED);
        writer.close();

        // --- Server response ---
        int responseCode = conn.getResponseCode();
        System.out.println("Response: " + responseCode);

        BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        responseCode == 200 ? conn.getInputStream() : conn.getErrorStream()
                )
        );

        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
    }
}

