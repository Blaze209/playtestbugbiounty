package D4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static File a(File file) {
        String parent;
        if (file == null || (parent = file.getParent()) == null) {
            return null;
        }
        File file2 = new File(parent);
        if (file2.exists()) {
            return null;
        }
        file2.mkdirs();
        return file2;
    }

    public static boolean b(File file, File file2) throws IOException {
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file2).getChannel();
            try {
                long size = channel.size();
                for (long jTransferTo = 0; jTransferTo < size; jTransferTo += channel.transferTo(jTransferTo, Math.min(size - jTransferTo, 2147483647L), channel2)) {
                }
                boolean zDelete = file.delete();
                if (channel2 != null) {
                    channel2.close();
                }
                channel.close();
                return zDelete;
            } catch (Throwable th) {
                if (channel2 != null) {
                    try {
                        channel2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public static boolean c(File file) {
        if (file != null && file.exists()) {
            return file.delete();
        }
        return false;
    }
}
