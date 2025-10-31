package w5;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import b6.q;
import java.util.ArrayList;
import java.util.List;
import x5.a;

/* compiled from: RectangleContent.java */
/* loaded from: classes.dex */
public final class n implements a.InterfaceC0510a, j, l {

    /* renamed from: c, reason: collision with root package name */
    public final String f34028c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f34029d;

    /* renamed from: e, reason: collision with root package name */
    public final u5.i f34030e;

    /* renamed from: f, reason: collision with root package name */
    public final x5.a<?, PointF> f34031f;

    /* renamed from: g, reason: collision with root package name */
    public final x5.i f34032g;
    public final x5.c h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f34034j;

    /* renamed from: a, reason: collision with root package name */
    public final Path f34026a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public final RectF f34027b = new RectF();

    /* renamed from: i, reason: collision with root package name */
    public final n2.p f34033i = new n2.p(1);

    public n(u5.i iVar, c6.b bVar, b6.j jVar) {
        this.f34028c = jVar.f6620a;
        this.f34029d = jVar.f6624e;
        this.f34030e = iVar;
        x5.a<PointF, PointF> b9 = jVar.f6621b.b();
        this.f34031f = b9;
        x5.a<?, ?> b10 = jVar.f6622c.b();
        this.f34032g = (x5.i) b10;
        x5.a<?, ?> b11 = jVar.f6623d.b();
        this.h = (x5.c) b11;
        bVar.e(b9);
        bVar.e(b10);
        bVar.e(b11);
        b9.a(this);
        b10.a(this);
        b11.a(this);
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f34034j = false;
        this.f34030e.invalidateSelf();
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
                        ((List) this.f34033i.f23956a).add(rVar);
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
        if (obj == u5.n.h) {
            this.f34032g.j(cVar);
        } else if (obj == u5.n.f32136j) {
            this.f34031f.j(cVar);
        } else if (obj == u5.n.f32135i) {
            this.h.j(cVar);
        }
    }

    @Override // w5.l
    public final Path g() {
        float k10;
        boolean z10 = this.f34034j;
        Path path = this.f34026a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f34029d) {
            this.f34034j = true;
            return path;
        }
        PointF f10 = this.f34032g.f();
        float f11 = f10.x / 2.0f;
        float f12 = f10.y / 2.0f;
        x5.c cVar = this.h;
        if (cVar == null) {
            k10 = 0.0f;
        } else {
            k10 = cVar.k();
        }
        float min = Math.min(f11, f12);
        if (k10 > min) {
            k10 = min;
        }
        PointF f13 = this.f34031f.f();
        path.moveTo(f13.x + f11, (f13.y - f12) + k10);
        path.lineTo(f13.x + f11, (f13.y + f12) - k10);
        RectF rectF = this.f34027b;
        if (k10 > 0.0f) {
            float f14 = f13.x + f11;
            float f15 = k10 * 2.0f;
            float f16 = f13.y + f12;
            rectF.set(f14 - f15, f16 - f15, f14, f16);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((f13.x - f11) + k10, f13.y + f12);
        if (k10 > 0.0f) {
            float f17 = f13.x - f11;
            float f18 = f13.y + f12;
            float f19 = k10 * 2.0f;
            rectF.set(f17, f18 - f19, f19 + f17, f18);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(f13.x - f11, (f13.y - f12) + k10);
        if (k10 > 0.0f) {
            float f20 = f13.x - f11;
            float f21 = f13.y - f12;
            float f22 = k10 * 2.0f;
            rectF.set(f20, f21, f20 + f22, f22 + f21);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((f13.x + f11) - k10, f13.y - f12);
        if (k10 > 0.0f) {
            float f23 = f13.x + f11;
            float f24 = k10 * 2.0f;
            float f25 = f13.y - f12;
            rectF.set(f23 - f24, f25, f23, f24 + f25);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f34033i.a(path);
        this.f34034j = true;
        return path;
    }

    @Override // w5.b
    public final String getName() {
        return this.f34028c;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        g6.f.d(eVar, i10, arrayList, eVar2, this);
    }
}
