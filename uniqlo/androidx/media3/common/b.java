package androidx.media3.common;

import android.media.AudioAttributes;

/* compiled from: AudioAttributes.java */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: i, reason: collision with root package name */
    public static final b f3906i = new b(0, 0, 1, 1, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f3907a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3908b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3909c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3910d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3911e;

    /* renamed from: f, reason: collision with root package name */
    public c f3912f;

    /* compiled from: AudioAttributes.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* compiled from: AudioAttributes.java */
    /* renamed from: androidx.media3.common.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0037b {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    /* compiled from: AudioAttributes.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final AudioAttributes f3913a;

        public c(b bVar) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(bVar.f3907a).setFlags(bVar.f3908b).setUsage(bVar.f3909c);
            int i10 = d2.y.f11361a;
            if (i10 >= 29) {
                a.a(usage, bVar.f3910d);
            }
            if (i10 >= 32) {
                C0037b.a(usage, bVar.f3911e);
            }
            this.f3913a = usage.build();
        }
    }

    static {
        d2.y.G(0);
        d2.y.G(1);
        d2.y.G(2);
        d2.y.G(3);
        d2.y.G(4);
    }

    public b(int i10, int i11, int i12, int i13, int i14) {
        this.f3907a = i10;
        this.f3908b = i11;
        this.f3909c = i12;
        this.f3910d = i13;
        this.f3911e = i14;
    }

    public final c a() {
        if (this.f3912f == null) {
            this.f3912f = new c(this);
        }
        return this.f3912f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f3907a == bVar.f3907a && this.f3908b == bVar.f3908b && this.f3909c == bVar.f3909c && this.f3910d == bVar.f3910d && this.f3911e == bVar.f3911e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((527 + this.f3907a) * 31) + this.f3908b) * 31) + this.f3909c) * 31) + this.f3910d) * 31) + this.f3911e;
    }
}
