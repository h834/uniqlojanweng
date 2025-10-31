package b6;

import android.graphics.Path;

/* compiled from: GradientFill.java */
/* loaded from: classes.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final f f6586a;

    /* renamed from: b, reason: collision with root package name */
    public final Path.FillType f6587b;

    /* renamed from: c, reason: collision with root package name */
    public final a6.c f6588c;

    /* renamed from: d, reason: collision with root package name */
    public final a6.d f6589d;

    /* renamed from: e, reason: collision with root package name */
    public final a6.e f6590e;

    /* renamed from: f, reason: collision with root package name */
    public final a6.e f6591f;

    /* renamed from: g, reason: collision with root package name */
    public final String f6592g;
    public final boolean h;

    public d(String str, f fVar, Path.FillType fillType, a6.c cVar, a6.d dVar, a6.e eVar, a6.e eVar2, boolean z10) {
        this.f6586a = fVar;
        this.f6587b = fillType;
        this.f6588c = cVar;
        this.f6589d = dVar;
        this.f6590e = eVar;
        this.f6591f = eVar2;
        this.f6592g = str;
        this.h = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.g(iVar, bVar, this);
    }
}
