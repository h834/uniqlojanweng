package c6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import b6.g;
import c6.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import mp.t;
import u5.r;
import w.g;
import x5.a;
import x5.n;

/* compiled from: BaseLayer.java */
/* loaded from: classes.dex */
public abstract class b implements w5.d, a.InterfaceC0510a, z5.f {

    /* renamed from: a, reason: collision with root package name */
    public final Path f7145a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f7146b = new Matrix();

    /* renamed from: c, reason: collision with root package name */
    public final v5.a f7147c = new v5.a(1);

    /* renamed from: d, reason: collision with root package name */
    public final v5.a f7148d = new v5.a(PorterDuff.Mode.DST_IN, 0);

    /* renamed from: e, reason: collision with root package name */
    public final v5.a f7149e = new v5.a(PorterDuff.Mode.DST_OUT, 0);

    /* renamed from: f, reason: collision with root package name */
    public final v5.a f7150f;

    /* renamed from: g, reason: collision with root package name */
    public final v5.a f7151g;
    public final RectF h;

    /* renamed from: i, reason: collision with root package name */
    public final RectF f7152i;

    /* renamed from: j, reason: collision with root package name */
    public final RectF f7153j;

    /* renamed from: k, reason: collision with root package name */
    public final RectF f7154k;

    /* renamed from: l, reason: collision with root package name */
    public final Matrix f7155l;

    /* renamed from: m, reason: collision with root package name */
    public final u5.i f7156m;

    /* renamed from: n, reason: collision with root package name */
    public final e f7157n;

    /* renamed from: o, reason: collision with root package name */
    public final f5.c f7158o;

    /* renamed from: p, reason: collision with root package name */
    public x5.c f7159p;

    /* renamed from: q, reason: collision with root package name */
    public b f7160q;

    /* renamed from: r, reason: collision with root package name */
    public b f7161r;

    /* renamed from: s, reason: collision with root package name */
    public List<b> f7162s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f7163t;
    public final n u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f7164v;

    /* compiled from: BaseLayer.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7165a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f7166b;

        static {
            int[] iArr = new int[g.a.values().length];
            f7166b = iArr;
            try {
                iArr[g.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7166b[g.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7166b[g.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7166b[g.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.a.values().length];
            f7165a = iArr2;
            try {
                iArr2[e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7165a[e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7165a[e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7165a[e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7165a[e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7165a[e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7165a[e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public b(u5.i iVar, e eVar) {
        v5.a aVar = new v5.a(1);
        this.f7150f = aVar;
        this.f7151g = new v5.a(PorterDuff.Mode.CLEAR);
        this.h = new RectF();
        this.f7152i = new RectF();
        this.f7153j = new RectF();
        this.f7154k = new RectF();
        this.f7155l = new Matrix();
        this.f7163t = new ArrayList();
        this.f7164v = true;
        this.f7156m = iVar;
        this.f7157n = eVar;
        a0.a.n(new StringBuilder(), eVar.f7178c, "#draw");
        if (eVar.u == e.b.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        a6.g gVar = eVar.f7183i;
        gVar.getClass();
        n nVar = new n(gVar);
        this.u = nVar;
        nVar.b(this);
        List<b6.g> list = eVar.h;
        if (list != null && !list.isEmpty()) {
            f5.c cVar = new f5.c(list);
            this.f7158o = cVar;
            Iterator it = ((List) cVar.f13590a).iterator();
            while (it.hasNext()) {
                ((x5.a) it.next()).a(this);
            }
            for (x5.a<?, ?> aVar2 : (List) this.f7158o.f13591b) {
                e(aVar2);
                aVar2.a(this);
            }
        }
        e eVar2 = this.f7157n;
        if (!eVar2.f7194t.isEmpty()) {
            x5.c cVar2 = new x5.c(eVar2.f7194t);
            this.f7159p = cVar2;
            cVar2.f35134b = true;
            cVar2.a(new c6.a(this));
            boolean z10 = this.f7159p.f().floatValue() == 1.0f;
            if (z10 != this.f7164v) {
                this.f7164v = z10;
                this.f7156m.invalidateSelf();
            }
            e(this.f7159p);
            return;
        }
        if (true != this.f7164v) {
            this.f7164v = true;
            this.f7156m.invalidateSelf();
        }
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f7156m.invalidateSelf();
    }

    @Override // z5.f
    public void c(h6.c cVar, Object obj) {
        this.u.c(cVar, obj);
    }

    @Override // w5.d
    public void d(RectF rectF, Matrix matrix, boolean z10) {
        this.h.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.f7155l;
        matrix2.set(matrix);
        if (z10) {
            List<b> list = this.f7162s;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        matrix2.preConcat(this.f7162s.get(size).u.d());
                    }
                }
            } else {
                b bVar = this.f7161r;
                if (bVar != null) {
                    matrix2.preConcat(bVar.u.d());
                }
            }
        }
        matrix2.preConcat(this.u.d());
    }

    public final void e(x5.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f7163t.add(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0301  */
    @Override // w5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        int intValue;
        boolean z10;
        boolean z11;
        float f10;
        boolean z12;
        boolean z13;
        if (this.f7164v) {
            e eVar = this.f7157n;
            if (!eVar.f7195v) {
                i();
                Matrix matrix2 = this.f7146b;
                matrix2.reset();
                matrix2.set(matrix);
                int i11 = 1;
                for (int size = this.f7162s.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(this.f7162s.get(size).u.d());
                }
                t.p();
                n nVar = this.u;
                x5.a<Integer, Integer> aVar = nVar.f35168j;
                if (aVar == null) {
                    intValue = 100;
                } else {
                    intValue = aVar.f().intValue();
                }
                int i12 = (int) ((((i10 / 255.0f) * intValue) / 100.0f) * 255.0f);
                if (this.f7160q != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && !l()) {
                    matrix2.preConcat(nVar.d());
                    k(canvas, matrix2, i12);
                    t.p();
                    t.p();
                    m();
                    return;
                }
                RectF rectF = this.h;
                d(rectF, matrix2, false);
                if (this.f7160q != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 && eVar.u != e.b.INVERT) {
                    RectF rectF2 = this.f7153j;
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.f7160q.d(rectF2, matrix, true);
                    if (!rectF.intersect(rectF2)) {
                        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                matrix2.preConcat(nVar.d());
                RectF rectF3 = this.f7152i;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                boolean l10 = l();
                Path path = this.f7145a;
                int i13 = 2;
                f5.c cVar = this.f7158o;
                if (!l10) {
                    f10 = 0.0f;
                } else {
                    int size2 = ((List) cVar.f13592c).size();
                    int i14 = 0;
                    while (true) {
                        if (i14 < size2) {
                            b6.g gVar = (b6.g) ((List) cVar.f13592c).get(i14);
                            path.set((Path) ((x5.a) ((List) cVar.f13590a).get(i14)).f());
                            path.transform(matrix2);
                            int i15 = a.f7166b[gVar.f6605a.ordinal()];
                            if (i15 == i11 || i15 == i13 || ((i15 == 3 || i15 == 4) && gVar.f6608d)) {
                                break;
                            }
                            RectF rectF4 = this.f7154k;
                            path.computeBounds(rectF4, false);
                            if (i14 == 0) {
                                rectF3.set(rectF4);
                            } else {
                                rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                            }
                            i14++;
                            i11 = 1;
                            i13 = 2;
                        } else if (!rectF.intersect(rectF3)) {
                            f10 = 0.0f;
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                    f10 = 0.0f;
                }
                if (!rectF.intersect(f10, f10, canvas.getWidth(), canvas.getHeight())) {
                    rectF.set(f10, f10, f10, f10);
                }
                t.p();
                if (!rectF.isEmpty()) {
                    v5.a aVar2 = this.f7147c;
                    aVar2.setAlpha(255);
                    PathMeasure pathMeasure = g6.g.f14642a;
                    canvas.saveLayer(rectF, aVar2);
                    t.p();
                    t.p();
                    j(canvas);
                    k(canvas, matrix2, i12);
                    t.p();
                    if (l()) {
                        v5.a aVar3 = this.f7148d;
                        canvas.saveLayer(rectF, aVar3);
                        t.p();
                        t.p();
                        int i16 = 0;
                        while (i16 < ((List) cVar.f13592c).size()) {
                            List list = (List) cVar.f13592c;
                            b6.g gVar2 = (b6.g) list.get(i16);
                            List list2 = (List) cVar.f13590a;
                            x5.a aVar4 = (x5.a) list2.get(i16);
                            x5.a aVar5 = (x5.a) ((List) cVar.f13591b).get(i16);
                            f5.c cVar2 = cVar;
                            int i17 = a.f7166b[gVar2.f6605a.ordinal()];
                            if (i17 != 1) {
                                v5.a aVar6 = this.f7149e;
                                boolean z14 = gVar2.f6608d;
                                if (i17 != 2) {
                                    if (i17 != 3) {
                                        if (i17 == 4) {
                                            if (z14) {
                                                PathMeasure pathMeasure2 = g6.g.f14642a;
                                                canvas.saveLayer(rectF, aVar2);
                                                t.p();
                                                canvas.drawRect(rectF, aVar2);
                                                path.set((Path) aVar4.f());
                                                path.transform(matrix2);
                                                aVar2.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                                canvas.drawPath(path, aVar6);
                                                canvas.restore();
                                            } else {
                                                path.set((Path) aVar4.f());
                                                path.transform(matrix2);
                                                aVar2.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                                canvas.drawPath(path, aVar2);
                                            }
                                        }
                                    } else if (z14) {
                                        PathMeasure pathMeasure3 = g6.g.f14642a;
                                        canvas.saveLayer(rectF, aVar3);
                                        t.p();
                                        canvas.drawRect(rectF, aVar2);
                                        aVar6.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                        path.set((Path) aVar4.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar6);
                                        canvas.restore();
                                    } else {
                                        PathMeasure pathMeasure4 = g6.g.f14642a;
                                        canvas.saveLayer(rectF, aVar3);
                                        t.p();
                                        path.set((Path) aVar4.f());
                                        path.transform(matrix2);
                                        aVar2.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                        canvas.drawPath(path, aVar2);
                                        canvas.restore();
                                    }
                                } else {
                                    if (i16 == 0) {
                                        aVar2.setColor(-16777216);
                                        aVar2.setAlpha(255);
                                        canvas.drawRect(rectF, aVar2);
                                    }
                                    if (z14) {
                                        PathMeasure pathMeasure5 = g6.g.f14642a;
                                        canvas.saveLayer(rectF, aVar6);
                                        t.p();
                                        canvas.drawRect(rectF, aVar2);
                                        aVar6.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                        path.set((Path) aVar4.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar6);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) aVar4.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar6);
                                    }
                                }
                            } else {
                                if (!list2.isEmpty()) {
                                    for (int i18 = 0; i18 < list.size(); i18++) {
                                        if (((b6.g) list.get(i18)).f6605a == g.a.MASK_MODE_NONE) {
                                        }
                                    }
                                    z13 = true;
                                    if (z13) {
                                        aVar2.setAlpha(255);
                                        canvas.drawRect(rectF, aVar2);
                                        i16++;
                                        cVar = cVar2;
                                    }
                                }
                                z13 = false;
                                if (z13) {
                                }
                            }
                            i16++;
                            cVar = cVar2;
                        }
                        canvas.restore();
                        t.p();
                    }
                    if (this.f7160q != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        canvas.saveLayer(rectF, this.f7150f);
                        t.p();
                        t.p();
                        j(canvas);
                        this.f7160q.f(canvas, matrix, i12);
                        canvas.restore();
                        t.p();
                        t.p();
                    }
                    canvas.restore();
                    t.p();
                }
                t.p();
                m();
                return;
            }
        }
        t.p();
    }

    @Override // w5.b
    public final String getName() {
        return this.f7157n.f7178c;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        e eVar3 = this.f7157n;
        if (!eVar.c(i10, eVar3.f7178c)) {
            return;
        }
        String str = eVar3.f7178c;
        if (!"__container".equals(str)) {
            eVar2.getClass();
            z5.e eVar4 = new z5.e(eVar2);
            eVar4.f38066a.add(str);
            if (eVar.a(i10, str)) {
                z5.e eVar5 = new z5.e(eVar4);
                eVar5.f38067b = this;
                arrayList.add(eVar5);
            }
            eVar2 = eVar4;
        }
        if (eVar.d(i10, str)) {
            o(eVar, eVar.b(i10, str) + i10, arrayList, eVar2);
        }
    }

    public final void i() {
        if (this.f7162s != null) {
            return;
        }
        if (this.f7161r == null) {
            this.f7162s = Collections.emptyList();
            return;
        }
        this.f7162s = new ArrayList();
        for (b bVar = this.f7161r; bVar != null; bVar = bVar.f7161r) {
            this.f7162s.add(bVar);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f7151g);
        t.p();
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i10);

    public final boolean l() {
        f5.c cVar = this.f7158o;
        if (cVar != null && !((List) cVar.f13590a).isEmpty()) {
            return true;
        }
        return false;
    }

    public final void m() {
        r rVar = this.f7156m.f32080b.f32050a;
        String str = this.f7157n.f7178c;
        if (rVar.f32161a) {
            HashMap hashMap = rVar.f32163c;
            g6.e eVar = (g6.e) hashMap.get(str);
            if (eVar == null) {
                eVar = new g6.e();
                hashMap.put(str, eVar);
            }
            int i10 = eVar.f14640a + 1;
            eVar.f14640a = i10;
            if (i10 == Integer.MAX_VALUE) {
                eVar.f14640a = i10 / 2;
            }
            if (str.equals("__container")) {
                Iterator it = rVar.f32162b.iterator();
                while (true) {
                    g.a aVar = (g.a) it;
                    if (aVar.hasNext()) {
                        ((r.a) aVar.next()).a();
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void n(x5.a<?, ?> aVar) {
        this.f7163t.remove(aVar);
    }

    public void p(float f10) {
        n nVar = this.u;
        x5.a<Integer, Integer> aVar = nVar.f35168j;
        if (aVar != null) {
            aVar.i(f10);
        }
        x5.a<?, Float> aVar2 = nVar.f35171m;
        if (aVar2 != null) {
            aVar2.i(f10);
        }
        x5.a<?, Float> aVar3 = nVar.f35172n;
        if (aVar3 != null) {
            aVar3.i(f10);
        }
        x5.a<PointF, PointF> aVar4 = nVar.f35165f;
        if (aVar4 != null) {
            aVar4.i(f10);
        }
        x5.a<?, PointF> aVar5 = nVar.f35166g;
        if (aVar5 != null) {
            aVar5.i(f10);
        }
        x5.a<h6.d, h6.d> aVar6 = nVar.h;
        if (aVar6 != null) {
            aVar6.i(f10);
        }
        x5.a<Float, Float> aVar7 = nVar.f35167i;
        if (aVar7 != null) {
            aVar7.i(f10);
        }
        x5.c cVar = nVar.f35169k;
        if (cVar != null) {
            cVar.i(f10);
        }
        x5.c cVar2 = nVar.f35170l;
        if (cVar2 != null) {
            cVar2.i(f10);
        }
        int i10 = 0;
        f5.c cVar3 = this.f7158o;
        if (cVar3 != null) {
            int i11 = 0;
            while (true) {
                Object obj = cVar3.f13590a;
                if (i11 >= ((List) obj).size()) {
                    break;
                }
                ((x5.a) ((List) obj).get(i11)).i(f10);
                i11++;
            }
        }
        float f11 = this.f7157n.f7187m;
        if (f11 != 0.0f) {
            f10 /= f11;
        }
        x5.c cVar4 = this.f7159p;
        if (cVar4 != null) {
            cVar4.i(f10 / f11);
        }
        b bVar = this.f7160q;
        if (bVar != null) {
            bVar.p(bVar.f7157n.f7187m * f10);
        }
        while (true) {
            ArrayList arrayList = this.f7163t;
            if (i10 < arrayList.size()) {
                ((x5.a) arrayList.get(i10)).i(f10);
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // w5.b
    public final void b(List<w5.b> list, List<w5.b> list2) {
    }

    public void o(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
    }
}
