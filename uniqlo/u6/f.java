package u6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import h7.a;
import java.nio.ByteBuffer;
import u6.k;
import u6.q;

/* compiled from: ByteBufferBitmapDecoder.java */
/* loaded from: classes.dex */
public final class f implements k6.i<ByteBuffer, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final k f32173a;

    public f(k kVar) {
        this.f32173a = kVar;
    }

    @Override // k6.i
    public final boolean a(@NonNull ByteBuffer byteBuffer, @NonNull k6.g gVar) {
        this.f32173a.getClass();
        return true;
    }

    @Override // k6.i
    public final n6.v<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull k6.g gVar) {
        int i12 = h7.a.f15592a;
        a.C0208a c0208a = new a.C0208a(byteBuffer);
        k.a aVar = k.f32187j;
        k kVar = this.f32173a;
        return kVar.a(new q.a(kVar.f32191c, c0208a, kVar.f32192d), i10, i11, gVar, aVar);
    }
}
