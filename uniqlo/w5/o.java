package w5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import x5.a;

/* compiled from: RepeaterContent.java */
/* loaded from: classes.dex */
public final class o implements d, l, i, a.InterfaceC0510a, j {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f34035a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    public final Path f34036b = new Path();

    /* renamed from: c, reason: collision with root package name */
    public final u5.i f34037c;

    /* renamed from: d, reason: collision with root package name */
    public final c6.b f34038d;

    /* renamed from: e, reason: collision with root package name */
    public final String f34039e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f34040f;

    /* renamed from: g, reason: collision with root package name */
    public final x5.c f34041g;
    public final x5.c h;

    /* renamed from: i, reason: collision with root package name */
    public final x5.n f34042i;

    /* renamed from: j, reason: collision with root package name */
    public c f34043j;

    public o(u5.i iVar, c6.b bVar, b6.k kVar) {
        this.f34037c = iVar;
        this.f34038d = bVar;
        this.f34039e = kVar.f6625a;
        this.f34040f = kVar.f6629e;
        x5.a<Float, Float> b9 = kVar.f6626b.b();
        this.f34041g = (x5.c) b9;
        bVar.e(b9);
        b9.a(this);
        x5.a<Float, Float> b10 = kVar.f6627c.b();
        this.h = (x5.c) b10;
        bVar.e(b10);
        b10.a(this);
        a6.g gVar = kVar.f6628d;
        gVar.getClass();
        x5.n nVar = new x5.n(gVar);
        this.f34042i = nVar;
        nVar.a(bVar);
        nVar.b(this);
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f34037c.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        this.f34043j.b(list, list2);
    }

    @Override // z5.f
    public final void c(h6.c cVar, Object obj) {
        if (this.f34042i.c(cVar, obj)) {
            return;
        }
        if (obj == u5.n.f32143q) {
            this.f34041g.j(cVar);
        } else if (obj == u5.n.f32144r) {
            this.h.j(cVar);
        }
    }

    @Override // w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        this.f34043j.d(rectF, matrix, z10);
    }

    @Override // w5.i
    public final void e(ListIterator<b> listIterator) {
        if (this.f34043j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f34043j = new c(this.f34037c, this.f34038d, "Repeater", this.f34040f, arrayList, null);
    }

    @Override // w5.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        float floatValue = this.f34041g.f().floatValue();
        float floatValue2 = this.h.f().floatValue();
        x5.n nVar = this.f34042i;
        float floatValue3 = nVar.f35171m.f().floatValue() / 100.0f;
        float floatValue4 = nVar.f35172n.f().floatValue() / 100.0f;
        int i11 = (int) floatValue;
        while (true) {
            i11--;
            if (i11 >= 0) {
                Matrix matrix2 = this.f34035a;
                matrix2.set(matrix);
                float f10 = i11;
                matrix2.preConcat(nVar.e(f10 + floatValue2));
                PointF pointF = g6.f.f14641a;
                this.f34043j.f(canvas, matrix2, (int) ((((floatValue4 - floatValue3) * (f10 / floatValue)) + floatValue3) * i10));
            } else {
                return;
            }
        }
    }

    @Override // w5.l
    public final Path g() {
        Path g4 = this.f34043j.g();
        Path path = this.f34036b;
        path.reset();
        float floatValue = this.f34041g.f().floatValue();
        float floatValue2 = this.h.f().floatValue();
        int i10 = (int) floatValue;
        while (true) {
            i10--;
            if (i10 >= 0) {
                Matrix matrix = this.f34035a;
                matrix.set(this.f34042i.e(i10 + floatValue2));
                path.addPath(g4, matrix);
            } else {
                return path;
            }
        }
    }

    @Override // w5.b
    public final String getName() {
        return this.f34039e;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        g6.f.d(eVar, i10, arrayList, eVar2, this);
    }
}
