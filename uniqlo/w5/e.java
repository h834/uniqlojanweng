package w5;

import android.graphics.Path;
import android.graphics.PointF;
import b6.q;
import java.util.ArrayList;
import java.util.List;
import x5.a;

/* compiled from: EllipseContent.java */
/* loaded from: classes.dex */
public final class e implements l, a.InterfaceC0510a, j {

    /* renamed from: b, reason: collision with root package name */
    public final String f33964b;

    /* renamed from: c, reason: collision with root package name */
    public final u5.i f33965c;

    /* renamed from: d, reason: collision with root package name */
    public final x5.i f33966d;

    /* renamed from: e, reason: collision with root package name */
    public final x5.a<?, PointF> f33967e;

    /* renamed from: f, reason: collision with root package name */
    public final b6.a f33968f;
    public boolean h;

    /* renamed from: a, reason: collision with root package name */
    public final Path f33963a = new Path();

    /* renamed from: g, reason: collision with root package name */
    public final n2.p f33969g = new n2.p(1);

    public e(u5.i iVar, c6.b bVar, b6.a aVar) {
        this.f33964b = aVar.f6579a;
        this.f33965c = iVar;
        x5.a<?, ?> b9 = aVar.f6581c.b();
        this.f33966d = (x5.i) b9;
        x5.a<PointF, PointF> b10 = aVar.f6580b.b();
        this.f33967e = b10;
        this.f33968f = aVar;
        bVar.e(b9);
        bVar.e(b10);
        b9.a(this);
        b10.a(this);
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.h = false;
        this.f33965c.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 < arrayList.size()) {
                b bVar = (b) arrayList.get(i10);
                if (bVar instanceof r) {
                    r rVar = (r) bVar;
                    if (rVar.f34057c == q.a.SIMULTANEOUSLY) {
                        ((List) this.f33969g.f23956a).add(rVar);
                        rVar.c(this);
                    }
                }
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // z5.f
    public final void c(h6.c cVar, Object obj) {
        if (obj == u5.n.f32134g) {
            this.f33966d.j(cVar);
        } else if (obj == u5.n.f32136j) {
            this.f33967e.j(cVar);
        }
    }

    @Override // w5.l
    public final Path g() {
        boolean z10 = this.h;
        Path path = this.f33963a;
        if (z10) {
            return path;
        }
        path.reset();
        b6.a aVar = this.f33968f;
        if (aVar.f6583e) {
            this.h = true;
            return path;
        }
        PointF f10 = this.f33966d.f();
        float f11 = f10.x / 2.0f;
        float f12 = f10.y / 2.0f;
        float f13 = f11 * 0.55228f;
        float f14 = f12 * 0.55228f;
        path.reset();
        if (aVar.f6582d) {
            float f15 = -f12;
            path.moveTo(0.0f, f15);
            float f16 = 0.0f - f13;
            float f17 = -f11;
            float f18 = 0.0f - f14;
            path.cubicTo(f16, f15, f17, f18, f17, 0.0f);
            float f19 = f14 + 0.0f;
            path.cubicTo(f17, f19, f16, f12, 0.0f, f12);
            float f20 = f13 + 0.0f;
            path.cubicTo(f20, f12, f11, f19, f11, 0.0f);
            path.cubicTo(f11, f18, f20, f15, 0.0f, f15);
        } else {
            float f21 = -f12;
            path.moveTo(0.0f, f21);
            float f22 = f13 + 0.0f;
            float f23 = 0.0f - f14;
            path.cubicTo(f22, f21, f11, f23, f11, 0.0f);
            float f24 = f14 + 0.0f;
            path.cubicTo(f11, f24, f22, f12, 0.0f, f12);
            float f25 = 0.0f - f13;
            float f26 = -f11;
            path.cubicTo(f25, f12, f26, f24, f26, 0.0f);
            path.cubicTo(f26, f23, f25, f21, 0.0f, f21);
        }
        PointF f27 = this.f33967e.f();
        path.offset(f27.x, f27.y);
        path.close();
        this.f33969g.a(path);
        this.h = true;
        return path;
    }

    @Override // w5.b
    public final String getName() {
        return this.f33964b;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        g6.f.d(eVar, i10, arrayList, eVar2, this);
    }
}
