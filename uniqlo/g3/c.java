package g3;

import ac.g;
import b3.o;

/* compiled from: StartOffsetExtractorInput.java */
/* loaded from: classes.dex */
public final class c implements o {

    /* renamed from: a, reason: collision with root package name */
    public final o f14585a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14586b;

    public c(o oVar, long j10) {
        boolean z10;
        this.f14585a = oVar;
        if (oVar.getPosition() >= j10) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.c(z10);
        this.f14586b = j10;
    }

    @Override // b3.o
    public final boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f14585a.c(bArr, i10, i11, z10);
    }

    @Override // b3.o
    public final boolean d(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f14585a.d(bArr, i10, i11, z10);
    }

    @Override // b3.o
    public final long e() {
        return this.f14585a.e() - this.f14586b;
    }

    @Override // b3.o
    public final void f(int i10) {
        this.f14585a.f(i10);
    }

    @Override // b3.o
    public final int g(int i10) {
        return this.f14585a.g(i10);
    }

    @Override // b3.o
    public final long getLength() {
        return this.f14585a.getLength() - this.f14586b;
    }

    @Override // b3.o
    public final long getPosition() {
        return this.f14585a.getPosition() - this.f14586b;
    }

    @Override // b3.o
    public final int h(byte[] bArr, int i10, int i11) {
        return this.f14585a.h(bArr, i10, i11);
    }

    @Override // b3.o
    public final void i() {
        this.f14585a.i();
    }

    @Override // b3.o
    public final void j(int i10) {
        this.f14585a.j(i10);
    }

    @Override // b3.o
    public final boolean k(int i10, boolean z10) {
        return this.f14585a.k(i10, z10);
    }

    @Override // b3.o
    public final void l(byte[] bArr, int i10, int i11) {
        this.f14585a.l(bArr, i10, i11);
    }

    @Override // b3.o, a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        return this.f14585a.read(bArr, i10, i11);
    }

    @Override // b3.o
    public final void readFully(byte[] bArr, int i10, int i11) {
        this.f14585a.readFully(bArr, i10, i11);
    }
}
