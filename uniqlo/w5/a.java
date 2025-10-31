package w5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import b6.q;
import java.util.ArrayList;
import java.util.List;
import mp.t;
import x5.a;

/* compiled from: BaseStrokeContent.java */
/* loaded from: classes.dex */
public abstract class a implements a.InterfaceC0510a, j, d {

    /* renamed from: e, reason: collision with root package name */
    public final u5.i f33942e;

    /* renamed from: f, reason: collision with root package name */
    public final c6.b f33943f;
    public final float[] h;

    /* renamed from: i, reason: collision with root package name */
    public final v5.a f33945i;

    /* renamed from: j, reason: collision with root package name */
    public final x5.c f33946j;

    /* renamed from: k, reason: collision with root package name */
    public final x5.f f33947k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f33948l;

    /* renamed from: m, reason: collision with root package name */
    public final x5.c f33949m;

    /* renamed from: n, reason: collision with root package name */
    public x5.o f33950n;

    /* renamed from: a, reason: collision with root package name */
    public final PathMeasure f33938a = new PathMeasure();

    /* renamed from: b, reason: collision with root package name */
    public final Path f33939b = new Path();

    /* renamed from: c, reason: collision with root package name */
    public final Path f33940c = new Path();

    /* renamed from: d, reason: collision with root package name */
    public final RectF f33941d = new RectF();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f33944g = new ArrayList();

    /* compiled from: BaseStrokeContent.java */
    /* renamed from: w5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0493a {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f33951a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final r f33952b;

        public C0493a(r rVar) {
            this.f33952b = rVar;
        }
    }

    public a(u5.i iVar, c6.b bVar, Paint.Cap cap, Paint.Join join, float f10, a6.d dVar, a6.b bVar2, List<a6.b> list, a6.b bVar3) {
        v5.a aVar = new v5.a(1);
        this.f33945i = aVar;
        this.f33942e = iVar;
        this.f33943f = bVar;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f10);
        this.f33947k = (x5.f) dVar.b();
        this.f33946j = (x5.c) bVar2.b();
        if (bVar3 == null) {
            this.f33949m = null;
        } else {
            this.f33949m = (x5.c) bVar3.b();
        }
        this.f33948l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f33948l.add(list.get(i10).b());
        }
        bVar.e(this.f33947k);
        bVar.e(this.f33946j);
        for (int i11 = 0; i11 < this.f33948l.size(); i11++) {
            bVar.e((x5.a) this.f33948l.get(i11));
        }
        x5.c cVar = this.f33949m;
        if (cVar != null) {
            bVar.e(cVar);
        }
        this.f33947k.a(this);
        this.f33946j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((x5.a) this.f33948l.get(i12)).a(this);
        }
        x5.c cVar2 = this.f33949m;
        if (cVar2 != null) {
            cVar2.a(this);
        }
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f33942e.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        C0493a c0493a = null;
        r rVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            b bVar = (b) arrayList2.get(size);
            if (bVar instanceof r) {
                r rVar2 = (r) bVar;
                if (rVar2.f34057c == q.a.INDIVIDUALLY) {
                    rVar = rVar2;
                }
            }
        }
        if (rVar != null) {
            rVar.c(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f33944g;
            if (size2 < 0) {
                break;
            }
            b bVar2 = list2.get(size2);
            if (bVar2 instanceof r) {
                r rVar3 = (r) bVar2;
                if (rVar3.f34057c == q.a.INDIVIDUALLY) {
                    if (c0493a != null) {
                        arrayList.add(c0493a);
                    }
                    C0493a c0493a2 = new C0493a(rVar3);
                    rVar3.c(this);
                    c0493a = c0493a2;
                }
            }
            if (bVar2 instanceof l) {
                if (c0493a == null) {
                    c0493a = new C0493a(rVar);
                }
                c0493a.f33951a.add((l) bVar2);
            }
        }
        if (c0493a != null) {
            arrayList.add(c0493a);
        }
    }

    @Override // z5.f
    public void c(h6.c cVar, Object obj) {
        if (obj == u5.n.f32131d) {
            this.f33947k.j(cVar);
            return;
        }
        if (obj == u5.n.f32141o) {
            this.f33946j.j(cVar);
            return;
        }
        if (obj == u5.n.C) {
            x5.o oVar = this.f33950n;
            c6.b bVar = this.f33943f;
            if (oVar != null) {
                bVar.n(oVar);
            }
            if (cVar == null) {
                this.f33950n = null;
                return;
            }
            x5.o oVar2 = new x5.o(cVar, null);
            this.f33950n = oVar2;
            oVar2.a(this);
            bVar.e(this.f33950n);
        }
    }

    @Override // w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f33939b;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f33944g;
            if (i10 < arrayList.size()) {
                C0493a c0493a = (C0493a) arrayList.get(i10);
                for (int i11 = 0; i11 < c0493a.f33951a.size(); i11++) {
                    path.addPath(((l) c0493a.f33951a.get(i11)).g(), matrix);
                }
                i10++;
            } else {
                RectF rectF2 = this.f33941d;
                path.computeBounds(rectF2, false);
                float k10 = this.f33946j.k() / 2.0f;
                rectF2.set(rectF2.left - k10, rectF2.top - k10, rectF2.right + k10, rectF2.bottom + k10);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                t.p();
                return;
            }
        }
    }

    @Override // w5.d
    public void f(Canvas canvas, Matrix matrix, int i10) {
        boolean z10;
        float[] fArr;
        float floatValue;
        boolean z11;
        float f10;
        float f11;
        float f12;
        a aVar = this;
        float[] fArr2 = g6.g.f14645d;
        boolean z12 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] != fArr2[2] && fArr2[1] != fArr2[3]) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            t.p();
            return;
        }
        x5.e eVar = (x5.e) aVar.f33947k;
        float k10 = (i10 / 255.0f) * eVar.k(eVar.b(), eVar.d());
        float f13 = 100.0f;
        PointF pointF = g6.f.f14641a;
        int max = Math.max(0, Math.min(255, (int) ((k10 / 100.0f) * 255.0f)));
        v5.a aVar2 = aVar.f33945i;
        aVar2.setAlpha(max);
        aVar2.setStrokeWidth(g6.g.d(matrix) * aVar.f33946j.k());
        if (aVar2.getStrokeWidth() <= 0.0f) {
            t.p();
            return;
        }
        ArrayList arrayList = aVar.f33948l;
        if (arrayList.isEmpty()) {
            t.p();
        } else {
            float d5 = g6.g.d(matrix);
            int i11 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = aVar.h;
                if (i11 >= size) {
                    break;
                }
                float floatValue2 = ((Float) ((x5.a) arrayList.get(i11)).f()).floatValue();
                fArr[i11] = floatValue2;
                if (i11 % 2 == 0) {
                    if (floatValue2 < 1.0f) {
                        fArr[i11] = 1.0f;
                    }
                } else if (floatValue2 < 0.1f) {
                    fArr[i11] = 0.1f;
                }
                fArr[i11] = fArr[i11] * d5;
                i11++;
            }
            x5.c cVar = aVar.f33949m;
            if (cVar == null) {
                floatValue = 0.0f;
            } else {
                floatValue = cVar.f().floatValue() * d5;
            }
            aVar2.setPathEffect(new DashPathEffect(fArr, floatValue));
            t.p();
        }
        x5.o oVar = aVar.f33950n;
        if (oVar != null) {
            aVar2.setColorFilter((ColorFilter) oVar.f());
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList2 = aVar.f33944g;
            if (i12 < arrayList2.size()) {
                C0493a c0493a = (C0493a) arrayList2.get(i12);
                r rVar = c0493a.f33952b;
                Path path = aVar.f33939b;
                ArrayList arrayList3 = c0493a.f33951a;
                if (rVar != null) {
                    path.reset();
                    int size2 = arrayList3.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        } else {
                            path.addPath(((l) arrayList3.get(size2)).g(), matrix);
                        }
                    }
                    PathMeasure pathMeasure = aVar.f33938a;
                    pathMeasure.setPath(path, z12);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    r rVar2 = c0493a.f33952b;
                    float floatValue3 = (rVar2.f34060f.f().floatValue() * length) / 360.0f;
                    float floatValue4 = ((rVar2.f34058d.f().floatValue() * length) / f13) + floatValue3;
                    float floatValue5 = ((rVar2.f34059e.f().floatValue() * length) / f13) + floatValue3;
                    int size3 = arrayList3.size() - 1;
                    float f14 = 0.0f;
                    while (size3 >= 0) {
                        Path path2 = aVar.f33940c;
                        path2.set(((l) arrayList3.get(size3)).g());
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z12);
                        float length2 = pathMeasure.getLength();
                        if (floatValue5 > length) {
                            float f15 = floatValue5 - length;
                            if (f15 < f14 + length2 && f14 < f15) {
                                if (floatValue4 > length) {
                                    f12 = (floatValue4 - length) / length2;
                                } else {
                                    f12 = 0.0f;
                                }
                                g6.g.a(path2, f12, Math.min(f15 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, aVar2);
                                f14 += length2;
                                size3--;
                                aVar = this;
                                z12 = false;
                            }
                        }
                        float f16 = f14 + length2;
                        if (f16 >= floatValue4 && f14 <= floatValue5) {
                            if (f16 <= floatValue5 && floatValue4 < f14) {
                                canvas.drawPath(path2, aVar2);
                            } else {
                                if (floatValue4 < f14) {
                                    f10 = 0.0f;
                                } else {
                                    f10 = (floatValue4 - f14) / length2;
                                }
                                if (floatValue5 > f16) {
                                    f11 = 1.0f;
                                } else {
                                    f11 = (floatValue5 - f14) / length2;
                                }
                                g6.g.a(path2, f10, f11, 0.0f);
                                canvas.drawPath(path2, aVar2);
                            }
                        }
                        f14 += length2;
                        size3--;
                        aVar = this;
                        z12 = false;
                    }
                    t.p();
                    z11 = true;
                } else {
                    path.reset();
                    z11 = true;
                    for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                        path.addPath(((l) arrayList3.get(size4)).g(), matrix);
                    }
                    t.p();
                    canvas.drawPath(path, aVar2);
                    t.p();
                }
                i12++;
                aVar = this;
                z12 = false;
                f13 = 100.0f;
            } else {
                t.p();
                return;
            }
        }
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        g6.f.d(eVar, i10, arrayList, eVar2, this);
    }
}
