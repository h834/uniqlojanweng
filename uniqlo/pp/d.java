package pp;

import mt.k;

/* compiled from: Header.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final k f27898d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f27899e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f27900f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f27901g;
    public static final k h;

    /* renamed from: a, reason: collision with root package name */
    public final k f27902a;

    /* renamed from: b, reason: collision with root package name */
    public final k f27903b;

    /* renamed from: c, reason: collision with root package name */
    public final int f27904c;

    static {
        k kVar = k.f23745d;
        f27898d = k.a.c(":status");
        f27899e = k.a.c(":method");
        f27900f = k.a.c(":path");
        f27901g = k.a.c(":scheme");
        h = k.a.c(":authority");
        k.a.c(":host");
        k.a.c(":version");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2) {
        this(k.a.c(str), k.a.c(str2));
        k kVar = k.f23745d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f27902a.equals(dVar.f27902a) || !this.f27903b.equals(dVar.f27903b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f27903b.hashCode() + ((this.f27902a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return String.format("%s: %s", this.f27902a.s(), this.f27903b.s());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(k kVar, String str) {
        this(kVar, k.a.c(str));
        k kVar2 = k.f23745d;
    }

    public d(k kVar, k kVar2) {
        this.f27902a = kVar;
        this.f27903b = kVar2;
        this.f27904c = kVar2.i() + kVar.i() + 32;
    }
}
