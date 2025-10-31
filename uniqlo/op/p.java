package op;

import np.h3;

/* compiled from: OkHttpWritableBuffer.java */
/* loaded from: classes2.dex */
public final class p implements h3 {

    /* renamed from: a, reason: collision with root package name */
    public final mt.g f26879a;

    /* renamed from: b, reason: collision with root package name */
    public int f26880b;

    /* renamed from: c, reason: collision with root package name */
    public int f26881c;

    public p(mt.g gVar, int i10) {
        this.f26879a = gVar;
        this.f26880b = i10;
    }

    @Override // np.h3
    public final int b() {
        return this.f26880b;
    }

    @Override // np.h3
    public final int c() {
        return this.f26881c;
    }

    @Override // np.h3
    public final void d(byte b9) {
        this.f26879a.N0(b9);
        this.f26880b--;
        this.f26881c++;
    }

    @Override // np.h3
    public final void write(byte[] bArr, int i10, int i11) {
        this.f26879a.m5write(bArr, i10, i11);
        this.f26880b -= i11;
        this.f26881c += i11;
    }

    @Override // np.h3
    public final void a() {
    }
}
