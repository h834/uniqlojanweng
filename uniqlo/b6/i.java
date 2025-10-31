package b6;

import android.graphics.PointF;

/* compiled from: PolystarShape.java */
/* loaded from: classes.dex */
public final class i implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6611a;

    /* renamed from: b, reason: collision with root package name */
    public final a f6612b;

    /* renamed from: c, reason: collision with root package name */
    public final a6.b f6613c;

    /* renamed from: d, reason: collision with root package name */
    public final a6.h<PointF, PointF> f6614d;

    /* renamed from: e, reason: collision with root package name */
    public final a6.b f6615e;

    /* renamed from: f, reason: collision with root package name */
    public final a6.b f6616f;

    /* renamed from: g, reason: collision with root package name */
    public final a6.b f6617g;
    public final a6.b h;

    /* renamed from: i, reason: collision with root package name */
    public final a6.b f6618i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f6619j;

    /* compiled from: PolystarShape.java */
    /* loaded from: classes.dex */
    public enum a {
        STAR(1),
        POLYGON(2);

        private final int value;

        a(int i10) {
            this.value = i10;
        }

        public static a forValue(int i10) {
            for (a aVar : values()) {
                if (aVar.value == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public i(String str, a aVar, a6.b bVar, a6.h<PointF, PointF> hVar, a6.b bVar2, a6.b bVar3, a6.b bVar4, a6.b bVar5, a6.b bVar6, boolean z10) {
        this.f6611a = str;
        this.f6612b = aVar;
        this.f6613c = bVar;
        this.f6614d = hVar;
        this.f6615e = bVar2;
        this.f6616f = bVar3;
        this.f6617g = bVar4;
        this.h = bVar5;
        this.f6618i = bVar6;
        this.f6619j = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.m(iVar, bVar, this);
    }
}
