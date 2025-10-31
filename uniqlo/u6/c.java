package u6;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: BitmapEncoder.java */
/* loaded from: classes.dex */
public final class c implements k6.j<Bitmap> {

    /* renamed from: b, reason: collision with root package name */
    public static final k6.f<Integer> f32168b = k6.f.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* renamed from: c, reason: collision with root package name */
    public static final k6.f<Bitmap.CompressFormat> f32169c = new k6.f<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, k6.f.f20602e);

    /* renamed from: a, reason: collision with root package name */
    public final o6.b f32170a;

    public c(@NonNull o6.b bVar) {
        this.f32170a = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: all -> 0x00be, TRY_LEAVE, TryCatch #6 {, blocks: (B:9:0x0028, B:18:0x0056, B:21:0x0071, B:23:0x0077, B:48:0x00ba, B:46:0x00bd, B:41:0x006c), top: B:8:0x0028 }] */
    @Override // k6.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(@NonNull Object obj, @NonNull File file, @NonNull k6.g gVar) {
        FileOutputStream fileOutputStream;
        boolean z10;
        Bitmap bitmap = (Bitmap) ((n6.v) obj).get();
        k6.f<Bitmap.CompressFormat> fVar = f32169c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) gVar.c(fVar);
        if (compressFormat == null) {
            if (bitmap.hasAlpha()) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i10 = h7.f.f15608b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int intValue = ((Integer) gVar.c(f32168b)).intValue();
        OutputStream outputStream = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                o6.b bVar = this.f32170a;
                if (bVar != null) {
                    try {
                        outputStream = new l6.c(fileOutputStream, bVar);
                    } catch (IOException e10) {
                        e = e10;
                        outputStream = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        z10 = false;
                        if (Log.isLoggable("BitmapEncoder", 2)) {
                        }
                        return z10;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } else {
                    outputStream = fileOutputStream;
                }
                bitmap.compress(compressFormat, intValue, outputStream);
                outputStream.close();
                try {
                    outputStream.close();
                } catch (IOException unused3) {
                }
                z10 = true;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e11) {
            e = e11;
        }
        if (Log.isLoggable("BitmapEncoder", 2)) {
            Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + h7.k.c(bitmap) + " in " + h7.f.a(elapsedRealtimeNanos) + ", options format: " + gVar.c(fVar) + ", hasAlpha: " + bitmap.hasAlpha());
        }
        return z10;
    }

    @Override // k6.j
    @NonNull
    public final k6.c b(@NonNull k6.g gVar) {
        return k6.c.TRANSFORMED;
    }
}
