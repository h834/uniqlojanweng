package com.google.protobuf;

import java.nio.charset.Charset;

/* compiled from: CodedOutputStreamWriter.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final CodedOutputStream f10422a;

    public j(CodedOutputStream codedOutputStream) {
        Charset charset = w.f10490a;
        if (codedOutputStream != null) {
            this.f10422a = codedOutputStream;
            codedOutputStream.f10318b = this;
            return;
        }
        throw new NullPointerException("output");
    }

    public final void a(int i10, boolean z10) {
        this.f10422a.D0(i10, z10);
    }

    public final void b(int i10, g gVar) {
        this.f10422a.F0(i10, gVar);
    }

    public final void c(double d5, int i10) {
        CodedOutputStream codedOutputStream = this.f10422a;
        codedOutputStream.getClass();
        codedOutputStream.J0(i10, Double.doubleToRawLongBits(d5));
    }

    public final void d(int i10, int i11) {
        this.f10422a.L0(i10, i11);
    }

    public final void e(int i10, int i11) {
        this.f10422a.H0(i10, i11);
    }

    public final void f(int i10, long j10) {
        this.f10422a.J0(i10, j10);
    }

    public final void g(int i10, float f10) {
        CodedOutputStream codedOutputStream = this.f10422a;
        codedOutputStream.getClass();
        codedOutputStream.H0(i10, Float.floatToRawIntBits(f10));
    }

    public final void h(int i10, c1 c1Var, Object obj) {
        CodedOutputStream codedOutputStream = this.f10422a;
        codedOutputStream.T0(i10, 3);
        c1Var.g((n0) obj, codedOutputStream.f10318b);
        codedOutputStream.T0(i10, 4);
    }

    public final void i(int i10, int i11) {
        this.f10422a.L0(i10, i11);
    }

    public final void j(int i10, long j10) {
        this.f10422a.W0(i10, j10);
    }

    public final void k(int i10, c1 c1Var, Object obj) {
        this.f10422a.N0(i10, (n0) obj, c1Var);
    }

    public final void l(int i10, Object obj) {
        boolean z10 = obj instanceof g;
        CodedOutputStream codedOutputStream = this.f10422a;
        if (z10) {
            codedOutputStream.Q0(i10, (g) obj);
        } else {
            codedOutputStream.P0(i10, (n0) obj);
        }
    }

    public final void m(int i10, int i11) {
        this.f10422a.H0(i10, i11);
    }

    public final void n(int i10, long j10) {
        this.f10422a.J0(i10, j10);
    }

    public final void o(int i10, int i11) {
        this.f10422a.U0(i10, (i11 >> 31) ^ (i11 << 1));
    }

    public final void p(int i10, long j10) {
        this.f10422a.W0(i10, (j10 >> 63) ^ (j10 << 1));
    }

    public final void q(int i10, int i11) {
        this.f10422a.U0(i10, i11);
    }

    public final void r(int i10, long j10) {
        this.f10422a.W0(i10, j10);
    }
}
