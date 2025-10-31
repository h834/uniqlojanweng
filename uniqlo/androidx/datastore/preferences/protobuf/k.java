package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* compiled from: CodedOutputStreamWriter.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final CodedOutputStream f3174a;

    public k(CodedOutputStream codedOutputStream) {
        Charset charset = y.f3241a;
        if (codedOutputStream != null) {
            this.f3174a = codedOutputStream;
            codedOutputStream.f3069b = this;
            return;
        }
        throw new NullPointerException("output");
    }

    public final void a(int i10, boolean z10) {
        this.f3174a.D0(i10, z10);
    }

    public final void b(int i10, h hVar) {
        this.f3174a.F0(i10, hVar);
    }

    public final void c(double d5, int i10) {
        CodedOutputStream codedOutputStream = this.f3174a;
        codedOutputStream.getClass();
        codedOutputStream.J0(i10, Double.doubleToRawLongBits(d5));
    }

    public final void d(int i10, int i11) {
        this.f3174a.L0(i10, i11);
    }

    public final void e(int i10, int i11) {
        this.f3174a.H0(i10, i11);
    }

    public final void f(int i10, long j10) {
        this.f3174a.J0(i10, j10);
    }

    public final void g(int i10, float f10) {
        CodedOutputStream codedOutputStream = this.f3174a;
        codedOutputStream.getClass();
        codedOutputStream.H0(i10, Float.floatToRawIntBits(f10));
    }

    public final void h(int i10, d1 d1Var, Object obj) {
        CodedOutputStream codedOutputStream = this.f3174a;
        codedOutputStream.T0(i10, 3);
        d1Var.h((o0) obj, codedOutputStream.f3069b);
        codedOutputStream.T0(i10, 4);
    }

    public final void i(int i10, int i11) {
        this.f3174a.L0(i10, i11);
    }

    public final void j(int i10, long j10) {
        this.f3174a.W0(i10, j10);
    }

    public final void k(int i10, d1 d1Var, Object obj) {
        this.f3174a.N0(i10, (o0) obj, d1Var);
    }

    public final void l(int i10, Object obj) {
        boolean z10 = obj instanceof h;
        CodedOutputStream codedOutputStream = this.f3174a;
        if (z10) {
            codedOutputStream.Q0(i10, (h) obj);
        } else {
            codedOutputStream.P0(i10, (o0) obj);
        }
    }

    public final void m(int i10, int i11) {
        this.f3174a.H0(i10, i11);
    }

    public final void n(int i10, long j10) {
        this.f3174a.J0(i10, j10);
    }

    public final void o(int i10, int i11) {
        this.f3174a.U0(i10, (i11 >> 31) ^ (i11 << 1));
    }

    public final void p(int i10, long j10) {
        this.f3174a.W0(i10, (j10 >> 63) ^ (j10 << 1));
    }

    public final void q(int i10, int i11) {
        this.f3174a.U0(i10, i11);
    }

    public final void r(int i10, long j10) {
        this.f3174a.W0(i10, j10);
    }
}
