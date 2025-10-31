package z6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import n6.v;

/* compiled from: BitmapBytesTranscoder.java */
/* loaded from: classes.dex */
public final class a implements e<Bitmap, byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap.CompressFormat f38073a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b, reason: collision with root package name */
    public final int f38074b = 100;

    @Override // z6.e
    public final v<byte[]> a(@NonNull v<Bitmap> vVar, @NonNull k6.g gVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        vVar.get().compress(this.f38073a, this.f38074b, byteArrayOutputStream);
        vVar.b();
        return new v6.b(byteArrayOutputStream.toByteArray());
    }
}
