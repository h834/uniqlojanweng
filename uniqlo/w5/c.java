package w5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import mp.t;
import x5.a;

/* compiled from: ContentGroup.java */
/* loaded from: classes.dex */
public final class c implements d, l, a.InterfaceC0510a, z5.f {

    /* renamed from: a, reason: collision with root package name */
    public final v5.a f33953a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f33954b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f33955c;

    /* renamed from: d, reason: collision with root package name */
    public final Path f33956d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f33957e;

    /* renamed from: f, reason: collision with root package name */
    public final String f33958f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f33959g;
    public final List<b> h;

    /* renamed from: i, reason: collision with root package name */
    public final u5.i f33960i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f33961j;

    /* renamed from: k, reason: collision with root package name */
    public final x5.n f33962k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(u5.i iVar, c6.b bVar, b6.n nVar) {
        this(iVar, bVar, r3, r4, r5, r6);
        a6.g gVar;
        String str = nVar.f6639a;
        boolean z10 = nVar.f6641c;
        List<b6.b> list = nVar.f6640b;
        ArrayList arrayList = new ArrayList(list.size());
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            b a10 = list.get(i11).a(iVar, bVar);
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        while (true) {
            if (i10 >= list.size()) {
                gVar = null;
                break;
            }
            b6.b bVar2 = list.get(i10);
            if (bVar2 instanceof a6.g) {
                gVar = (a6.g) bVar2;
                break;
            }
            i10++;
        }
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f33960i.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        int size = list.size();
        List<b> list3 = this.h;
        ArrayList arrayList = new ArrayList(list3.size() + size);
        arrayList.addAll(list);
        for (int size2 = list3.size() - 1; size2 >= 0; size2--) {
            b bVar = list3.get(size2);
            bVar.b(arrayList, list3.subList(0, size2));
            arrayList.add(bVar);
        }
    }

    @Override // z5.f
    public final void c(h6.c cVar, Object obj) {
        x5.n nVar = this.f33962k;
        if (nVar != null) {
            nVar.c(cVar, obj);
        }
    }

    @Override // w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.f33955c;
        matrix2.set(matrix);
        x5.n nVar = this.f33962k;
        if (nVar != null) {
            matrix2.preConcat(nVar.d());
        }
        RectF rectF2 = this.f33957e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        List<b> list = this.h;
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                b bVar = list.get(size);
                if (bVar instanceof d) {
                    ((d) bVar).d(rectF2, matrix2, z10);
                    rectF.union(rectF2);
                }
            } else {
                return;
            }
        }
    }

    public final List<l> e() {
        if (this.f33961j == null) {
            this.f33961j = new ArrayList();
            int i10 = 0;
            while (true) {
                List<b> list = this.h;
                if (i10 >= list.size()) {
                    break;
                }
                b bVar = list.get(i10);
                if (bVar instanceof l) {
                    this.f33961j.add((l) bVar);
                }
                i10++;
            }
        }
        return this.f33961j;
    }

    @Override // w5.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        boolean z10;
        int intValue;
        if (this.f33959g) {
            return;
        }
        Matrix matrix2 = this.f33955c;
        matrix2.set(matrix);
        x5.n nVar = this.f33962k;
        if (nVar != null) {
            matrix2.preConcat(nVar.d());
            x5.a<Integer, Integer> aVar = nVar.f35168j;
            if (aVar == null) {
                intValue = 100;
            } else {
                intValue = aVar.f().intValue();
            }
            i10 = (int) ((((intValue / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z11 = this.f33960i.f32093x;
        boolean z12 = false;
        List<b> list = this.h;
        if (z11) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 < list.size()) {
                    if ((list.get(i11) instanceof d) && (i12 = i12 + 1) >= 2) {
                        z10 = true;
                        break;
                    }
                    i11++;
                } else {
                    z10 = false;
                    break;
                }
            }
            if (z10 && i10 != 255) {
                z12 = true;
            }
        }
        if (z12) {
            RectF rectF = this.f33954b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            d(rectF, matrix2, true);
            v5.a aVar2 = this.f33953a;
            aVar2.setAlpha(i10);
            PathMeasure pathMeasure = g6.g.f14642a;
            canvas.saveLayer(rectF, aVar2);
            t.p();
        }
        if (z12) {
            i10 = 255;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            b bVar = list.get(size);
            if (bVar instanceof d) {
                ((d) bVar).f(canvas, matrix2, i10);
            }
        }
        if (z12) {
            canvas.restore();
        }
    }

    @Override // w5.l
    public final Path g() {
        Matrix matrix = this.f33955c;
        matrix.reset();
        x5.n nVar = this.f33962k;
        if (nVar != null) {
            matrix.set(nVar.d());
        }
        Path path = this.f33956d;
        path.reset();
        if (this.f33959g) {
            return path;
        }
        List<b> list = this.h;
        for (int size = list.size() - 1; size >= 0; size--) {
            b bVar = list.get(size);
            if (bVar instanceof l) {
                path.addPath(((l) bVar).g(), matrix);
            }
        }
        return path;
    }

    @Override // w5.b
    public final String getName() {
        return this.f33958f;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        String str = this.f33958f;
        if (!eVar.c(i10, str)) {
            return;
        }
        if (!"__container".equals(str)) {
            eVar2.getClass();
            z5.e eVar3 = new z5.e(eVar2);
            eVar3.f38066a.add(str);
            if (eVar.a(i10, str)) {
                z5.e eVar4 = new z5.e(eVar3);
                eVar4.f38067b = this;
                arrayList.add(eVar4);
            }
            eVar2 = eVar3;
        }
        if (eVar.d(i10, str)) {
            int b9 = eVar.b(i10, str) + i10;
            int i11 = 0;
            while (true) {
                List<b> list = this.h;
                if (i11 < list.size()) {
                    b bVar = list.get(i11);
                    if (bVar instanceof z5.f) {
                        ((z5.f) bVar).h(eVar, b9, arrayList, eVar2);
                    }
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    public c(u5.i iVar, c6.b bVar, String str, boolean z10, ArrayList arrayList, a6.g gVar) {
        this.f33953a = new v5.a();
        this.f33954b = new RectF();
        this.f33955c = new Matrix();
        this.f33956d = new Path();
        this.f33957e = new RectF();
        this.f33958f = str;
        this.f33960i = iVar;
        this.f33959g = z10;
        this.h = arrayList;
        if (gVar != null) {
            x5.n nVar = new x5.n(gVar);
            this.f33962k = nVar;
            nVar.a(bVar);
            nVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar2 = (b) arrayList.get(size);
            if (bVar2 instanceof i) {
                arrayList2.add((i) bVar2);
            }
        }
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return;
            } else {
                ((i) arrayList2.get(size2)).e(arrayList.listIterator(arrayList.size()));
            }
        }
    }
}
