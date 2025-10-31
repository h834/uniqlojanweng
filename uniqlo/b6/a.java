package b6;

import android.graphics.PointF;

/* compiled from: CircleShape.java */
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6579a;

    /* renamed from: b, reason: collision with root package name */
    public final a6.h<PointF, PointF> f6580b;

    /* renamed from: c, reason: collision with root package name */
    public final a6.e f6581c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6582d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6583e;

    public a(String str, a6.h<PointF, PointF> hVar, a6.e eVar, boolean z10, boolean z11) {
        this.f6579a = str;
        this.f6580b = hVar;
        this.f6581c = eVar;
        this.f6582d = z10;
        this.f6583e = z11;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.e(iVar, bVar, this);
    }
}
