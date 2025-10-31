package y6;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import n6.v;

/* compiled from: StreamGifDecoder.java */
/* loaded from: classes.dex */
public final class j implements k6.i<InputStream, c> {

    /* renamed from: a, reason: collision with root package name */
    public final List<ImageHeaderParser> f36708a;

    /* renamed from: b, reason: collision with root package name */
    public final k6.i<ByteBuffer, c> f36709b;

    /* renamed from: c, reason: collision with root package name */
    public final o6.b f36710c;

    public j(ArrayList arrayList, a aVar, o6.b bVar) {
        this.f36708a = arrayList;
        this.f36709b = aVar;
        this.f36710c = bVar;
    }

    @Override // k6.i
    public final boolean a(@NonNull InputStream inputStream, @NonNull k6.g gVar) {
        InputStream inputStream2 = inputStream;
        if (!((Boolean) gVar.c(i.f36707b)).booleanValue()) {
            if (com.bumptech.glide.load.a.b(this.f36710c, inputStream2, this.f36708a) == ImageHeaderParser.ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    @Override // k6.i
    public final v<c> b(@NonNull InputStream inputStream, int i10, int i11, @NonNull k6.g gVar) {
        byte[] bArr;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream2.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f36709b.b(ByteBuffer.wrap(bArr), i10, i11, gVar);
    }
}
