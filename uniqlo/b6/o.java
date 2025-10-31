package b6;

/* compiled from: ShapePath.java */
/* loaded from: classes.dex */
public final class o implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6642a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6643b;

    /* renamed from: c, reason: collision with root package name */
    public final a6.c f6644c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6645d;

    public o(String str, int i10, a6.c cVar, boolean z10) {
        this.f6642a = str;
        this.f6643b = i10;
        this.f6644c = cVar;
        this.f6645d = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.p(iVar, bVar, this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.f6642a);
        sb2.append(", index=");
        return androidx.activity.b.g(sb2, this.f6643b, '}');
    }
}
