package b6;

import android.graphics.Path;

/* compiled from: ShapeFill.java */
/* loaded from: classes.dex */
public final class m implements b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6633a;

    /* renamed from: b, reason: collision with root package name */
    public final Path.FillType f6634b;

    /* renamed from: c, reason: collision with root package name */
    public final String f6635c;

    /* renamed from: d, reason: collision with root package name */
    public final a6.a f6636d;

    /* renamed from: e, reason: collision with root package name */
    public final a6.d f6637e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6638f;

    public m(String str, boolean z10, Path.FillType fillType, a6.a aVar, a6.d dVar, boolean z11) {
        this.f6635c = str;
        this.f6633a = z10;
        this.f6634b = fillType;
        this.f6636d = aVar;
        this.f6637e = dVar;
        this.f6638f = z11;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.f(iVar, bVar, this);
    }

    public final String toString() {
        return a0.f.l(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f6633a, '}');
    }
}
