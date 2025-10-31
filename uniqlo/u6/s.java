package u6;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import u6.q;

/* compiled from: ParcelFileDescriptorBitmapDecoder.java */
/* loaded from: classes.dex */
public final class s implements k6.i<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final k f32212a;

    public s(k kVar) {
        this.f32212a = kVar;
    }

    @Override // k6.i
    public final boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull k6.g gVar) {
        this.f32212a.getClass();
        return true;
    }

    @Override // k6.i
    public final n6.v<Bitmap> b(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, @NonNull k6.g gVar) {
        k kVar = this.f32212a;
        return kVar.a(new q.b(parcelFileDescriptor, kVar.f32192d, kVar.f32191c), i10, i11, gVar, k.f32187j);
    }
}
