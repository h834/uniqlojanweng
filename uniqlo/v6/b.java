package v6;

import androidx.annotation.NonNull;
import h7.j;
import n6.v;

/* compiled from: BytesResource.java */
/* loaded from: classes.dex */
public final class b implements v<byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f33044a;

    public b(byte[] bArr) {
        j.b(bArr);
        this.f33044a = bArr;
    }

    @Override // n6.v
    public final int c() {
        return this.f33044a.length;
    }

    @Override // n6.v
    @NonNull
    public final Class<byte[]> d() {
        return byte[].class;
    }

    @Override // n6.v
    @NonNull
    public final byte[] get() {
        return this.f33044a;
    }

    @Override // n6.v
    public final void b() {
    }
}
