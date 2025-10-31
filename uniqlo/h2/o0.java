package h2;

import androidx.media3.exoplayer.source.i;

/* compiled from: MediaPeriodInfo.java */
/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final i.b f15375a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15376b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15377c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15378d;

    /* renamed from: e, reason: collision with root package name */
    public final long f15379e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15380f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15381g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f15382i;

    public o0(i.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        boolean z15;
        boolean z16 = false;
        if (z13 && !z11) {
            z14 = false;
        } else {
            z14 = true;
        }
        ac.g.c(z14);
        if (z12 && !z11) {
            z15 = false;
        } else {
            z15 = true;
        }
        ac.g.c(z15);
        if (!z10 || (!z11 && !z12 && !z13)) {
            z16 = true;
        }
        ac.g.c(z16);
        this.f15375a = bVar;
        this.f15376b = j10;
        this.f15377c = j11;
        this.f15378d = j12;
        this.f15379e = j13;
        this.f15380f = z10;
        this.f15381g = z11;
        this.h = z12;
        this.f15382i = z13;
    }

    public final o0 a(long j10) {
        if (j10 == this.f15377c) {
            return this;
        }
        return new o0(this.f15375a, this.f15376b, j10, this.f15378d, this.f15379e, this.f15380f, this.f15381g, this.h, this.f15382i);
    }

    public final o0 b(long j10) {
        if (j10 == this.f15376b) {
            return this;
        }
        return new o0(this.f15375a, j10, this.f15377c, this.f15378d, this.f15379e, this.f15380f, this.f15381g, this.h, this.f15382i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (this.f15376b == o0Var.f15376b && this.f15377c == o0Var.f15377c && this.f15378d == o0Var.f15378d && this.f15379e == o0Var.f15379e && this.f15380f == o0Var.f15380f && this.f15381g == o0Var.f15381g && this.h == o0Var.h && this.f15382i == o0Var.f15382i && d2.y.a(this.f15375a, o0Var.f15375a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f15375a.hashCode() + 527) * 31) + ((int) this.f15376b)) * 31) + ((int) this.f15377c)) * 31) + ((int) this.f15378d)) * 31) + ((int) this.f15379e)) * 31) + (this.f15380f ? 1 : 0)) * 31) + (this.f15381g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.f15382i ? 1 : 0);
    }
}
