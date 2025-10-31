package b6;

import android.graphics.PointF;

/* compiled from: RectangleShape.java */
/* loaded from: classes.dex */
public final class j implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6620a;

    /* renamed from: b, reason: collision with root package name */
    public final a6.h<PointF, PointF> f6621b;

    /* renamed from: c, reason: collision with root package name */
    public final a6.e f6622c;

    /* renamed from: d, reason: collision with root package name */
    public final a6.b f6623d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6624e;

    public j(String str, a6.h<PointF, PointF> hVar, a6.e eVar, a6.b bVar, boolean z10) {
        this.f6620a = str;
        this.f6621b = hVar;
        this.f6622c = eVar;
        this.f6623d = bVar;
        this.f6624e = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.n(iVar, bVar, this);
    }

    public final String toString() {
        return "RectangleShape{position=" + this.f6621b + ", size=" + this.f6622c + '}';
    }
}
