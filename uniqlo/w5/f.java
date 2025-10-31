package w5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import mp.t;
import x5.a;

/* compiled from: FillContent.java */
/* loaded from: classes.dex */
public final class f implements d, a.InterfaceC0510a, j {

    /* renamed from: a, reason: collision with root package name */
    public final Path f33970a;

    /* renamed from: b, reason: collision with root package name */
    public final v5.a f33971b;

    /* renamed from: c, reason: collision with root package name */
    public final c6.b f33972c;

    /* renamed from: d, reason: collision with root package name */
    public final String f33973d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f33974e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f33975f;

    /* renamed from: g, reason: collision with root package name */
    public final x5.f f33976g;
    public final x5.f h;

    /* renamed from: i, reason: collision with root package name */
    public x5.o f33977i;

    /* renamed from: j, reason: collision with root package name */
    public final u5.i f33978j;

    public f(u5.i iVar, c6.b bVar, b6.m mVar) {
        a6.h hVar;
        Path path = new Path();
        this.f33970a = path;
        this.f33971b = new v5.a(1);
        this.f33975f = new ArrayList();
        this.f33972c = bVar;
        this.f33973d = mVar.f6635c;
        this.f33974e = mVar.f6638f;
        this.f33978j = iVar;
        a6.h hVar2 = mVar.f6636d;
        if (hVar2 != null && (hVar = mVar.f6637e) != null) {
            path.setFillType(mVar.f6634b);
            x5.a b9 = hVar2.b();
            this.f33976g = (x5.f) b9;
            b9.a(this);
            bVar.e(b9);
            x5.a b10 = hVar.b();
            this.h = (x5.f) b10;
            b10.a(this);
            bVar.e(b10);
            return;
        }
        this.f33976g = null;
        this.h = null;
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f33978j.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            b bVar = list2.get(i10);
            if (bVar instanceof l) {
                this.f33975f.add((l) bVar);
            }
        }
    }

    @Override // z5.f
    public final void c(h6.c cVar, Object obj) {
        if (obj == u5.n.f32128a) {
            this.f33976g.j(cVar);
            return;
        }
        if (obj == u5.n.f32131d) {
            this.h.j(cVar);
            return;
        }
        if (obj == u5.n.C) {
            x5.o oVar = this.f33977i;
            c6.b bVar = this.f33972c;
            if (oVar != null) {
                bVar.n(oVar);
            }
            if (cVar == null) {
                this.f33977i = null;
                return;
            }
            x5.o oVar2 = new x5.o(cVar, null);
            this.f33977i = oVar2;
            oVar2.a(this);
            bVar.e(this.f33977i);
        }
    }

    @Override // w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f33970a;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f33975f;
            if (i10 < arrayList.size()) {
                path.addPath(((l) arrayList.get(i10)).g(), matrix);
                i10++;
            } else {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w5.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f33974e) {
            return;
        }
        x5.b bVar = (x5.b) this.f33976g;
        int k10 = bVar.k(bVar.b(), bVar.d());
        v5.a aVar = this.f33971b;
        aVar.setColor(k10);
        PointF pointF = g6.f.f14641a;
        int i11 = 0;
        aVar.setAlpha(Math.max(0, Math.min(255, (int) ((((i10 / 255.0f) * ((Integer) this.h.f()).intValue()) / 100.0f) * 255.0f))));
        x5.o oVar = this.f33977i;
        if (oVar != null) {
            aVar.setColorFilter((ColorFilter) oVar.f());
        }
        Path path = this.f33970a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f33975f;
            if (i11 < arrayList.size()) {
                path.addPath(((l) arrayList.get(i11)).g(), matrix);
                i11++;
            } else {
                canvas.drawPath(path, aVar);
                t.p();
                return;
            }
        }
    }

    @Override // w5.b
    public final String getName() {
        return this.f33973d;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        g6.f.d(eVar, i10, arrayList, eVar2, this);
    }
}
