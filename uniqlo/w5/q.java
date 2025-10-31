package w5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* compiled from: StrokeContent.java */
/* loaded from: classes.dex */
public final class q extends a {

    /* renamed from: o, reason: collision with root package name */
    public final c6.b f34050o;

    /* renamed from: p, reason: collision with root package name */
    public final String f34051p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f34052q;

    /* renamed from: r, reason: collision with root package name */
    public final x5.f f34053r;

    /* renamed from: s, reason: collision with root package name */
    public x5.o f34054s;

    public q(u5.i iVar, c6.b bVar, b6.p pVar) {
        super(iVar, bVar, pVar.f6652g.toPaintCap(), pVar.h.toPaintJoin(), pVar.f6653i, pVar.f6650e, pVar.f6651f, pVar.f6648c, pVar.f6647b);
        this.f34050o = bVar;
        this.f34051p = pVar.f6646a;
        this.f34052q = pVar.f6654j;
        x5.a b9 = pVar.f6649d.b();
        this.f34053r = (x5.f) b9;
        b9.a(this);
        bVar.e(b9);
    }

    @Override // w5.a, z5.f
    public final void c(h6.c cVar, Object obj) {
        super.c(cVar, obj);
        Integer num = u5.n.f32129b;
        x5.f fVar = this.f34053r;
        if (obj == num) {
            fVar.j(cVar);
            return;
        }
        if (obj == u5.n.C) {
            x5.o oVar = this.f34054s;
            c6.b bVar = this.f34050o;
            if (oVar != null) {
                bVar.n(oVar);
            }
            if (cVar == null) {
                this.f34054s = null;
                return;
            }
            x5.o oVar2 = new x5.o(cVar, null);
            this.f34054s = oVar2;
            oVar2.a(this);
            bVar.e(fVar);
        }
    }

    @Override // w5.a, w5.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f34052q) {
            return;
        }
        x5.b bVar = (x5.b) this.f34053r;
        int k10 = bVar.k(bVar.b(), bVar.d());
        v5.a aVar = this.f33945i;
        aVar.setColor(k10);
        x5.o oVar = this.f34054s;
        if (oVar != null) {
            aVar.setColorFilter((ColorFilter) oVar.f());
        }
        super.f(canvas, matrix, i10);
    }

    @Override // w5.b
    public final String getName() {
        return this.f34051p;
    }
}
