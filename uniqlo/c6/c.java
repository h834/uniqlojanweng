package c6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import c6.b;
import c6.e;
import java.util.ArrayList;
import java.util.List;
import mp.t;
import u5.n;
import x5.o;

/* compiled from: CompositionLayer.java */
/* loaded from: classes.dex */
public final class c extends b {
    public final Paint A;

    /* renamed from: w, reason: collision with root package name */
    public x5.a<Float, Float> f7167w;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f7168x;

    /* renamed from: y, reason: collision with root package name */
    public final RectF f7169y;

    /* renamed from: z, reason: collision with root package name */
    public final RectF f7170z;

    /* compiled from: CompositionLayer.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7171a;

        static {
            int[] iArr = new int[e.b.values().length];
            f7171a = iArr;
            try {
                iArr[e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7171a[e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(u5.i iVar, e eVar, List<e> list, u5.c cVar) {
        super(iVar, eVar);
        b bVar;
        b gVar;
        this.f7168x = new ArrayList();
        this.f7169y = new RectF();
        this.f7170z = new RectF();
        this.A = new Paint();
        a6.b bVar2 = eVar.f7193s;
        if (bVar2 != null) {
            x5.a<Float, Float> b9 = bVar2.b();
            this.f7167w = b9;
            e(b9);
            this.f7167w.a(this);
        } else {
            this.f7167w = null;
        }
        w.e eVar2 = new w.e(cVar.f32057i.size());
        int size = list.size() - 1;
        b bVar3 = null;
        while (true) {
            if (size >= 0) {
                e eVar3 = list.get(size);
                switch (b.a.f7165a[eVar3.f7180e.ordinal()]) {
                    case 1:
                        gVar = new g(iVar, eVar3);
                        break;
                    case 2:
                        gVar = new c(iVar, eVar3, cVar.f32052c.get(eVar3.f7182g), cVar);
                        break;
                    case 3:
                        gVar = new h(iVar, eVar3);
                        break;
                    case 4:
                        gVar = new d(iVar, eVar3);
                        break;
                    case 5:
                        gVar = new f(iVar, eVar3);
                        break;
                    case 6:
                        gVar = new i(iVar, eVar3);
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown layer type ");
                        sb2.append(eVar3.f7180e);
                        g6.c.b(sb2.toString());
                        gVar = null;
                        break;
                }
                if (gVar != null) {
                    eVar2.g(gVar.f7157n.f7179d, gVar);
                    if (bVar3 != null) {
                        bVar3.f7160q = gVar;
                        bVar3 = null;
                    } else {
                        this.f7168x.add(0, gVar);
                        int i10 = a.f7171a[eVar3.u.ordinal()];
                        if (i10 == 1 || i10 == 2) {
                            bVar3 = gVar;
                        }
                    }
                }
                size--;
            } else {
                for (int i11 = 0; i11 < eVar2.j(); i11++) {
                    b bVar4 = (b) eVar2.e(eVar2.f(i11), null);
                    if (bVar4 != null && (bVar = (b) eVar2.e(bVar4.f7157n.f7181f, null)) != null) {
                        bVar4.f7161r = bVar;
                    }
                }
                return;
            }
        }
    }

    @Override // c6.b, z5.f
    public final void c(h6.c cVar, Object obj) {
        super.c(cVar, obj);
        if (obj == n.A) {
            if (cVar == null) {
                x5.a<Float, Float> aVar = this.f7167w;
                if (aVar != null) {
                    aVar.j(null);
                    return;
                }
                return;
            }
            o oVar = new o(cVar, null);
            this.f7167w = oVar;
            oVar.a(this);
            e(this.f7167w);
        }
    }

    @Override // c6.b, w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        super.d(rectF, matrix, z10);
        ArrayList arrayList = this.f7168x;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.f7169y;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((b) arrayList.get(size)).d(rectF2, this.f7155l, true);
            rectF.union(rectF2);
        }
    }

    @Override // c6.b
    public final void k(Canvas canvas, Matrix matrix, int i10) {
        boolean z10;
        boolean z11;
        RectF rectF = this.f7170z;
        e eVar = this.f7157n;
        rectF.set(0.0f, 0.0f, eVar.f7189o, eVar.f7190p);
        matrix.mapRect(rectF);
        boolean z12 = this.f7156m.f32093x;
        ArrayList arrayList = this.f7168x;
        if (z12 && arrayList.size() > 1 && i10 != 255) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Paint paint = this.A;
            paint.setAlpha(i10);
            PathMeasure pathMeasure = g6.g.f14642a;
            canvas.saveLayer(rectF, paint);
            t.p();
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!rectF.isEmpty()) {
                z11 = canvas.clipRect(rectF);
            } else {
                z11 = true;
            }
            if (z11) {
                ((b) arrayList.get(size)).f(canvas, matrix, i10);
            }
        }
        canvas.restore();
        t.p();
    }

    @Override // c6.b
    public final void o(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.f7168x;
            if (i11 < arrayList2.size()) {
                ((b) arrayList2.get(i11)).h(eVar, i10, arrayList, eVar2);
                i11++;
            } else {
                return;
            }
        }
    }

    @Override // c6.b
    public final void p(float f10) {
        super.p(f10);
        x5.a<Float, Float> aVar = this.f7167w;
        e eVar = this.f7157n;
        if (aVar != null) {
            u5.c cVar = this.f7156m.f32080b;
            f10 = ((aVar.f().floatValue() * eVar.f7177b.f32061m) - eVar.f7177b.f32059k) / ((cVar.f32060l - cVar.f32059k) + 0.01f);
        }
        if (this.f7167w == null) {
            u5.c cVar2 = eVar.f7177b;
            f10 -= eVar.f7188n / (cVar2.f32060l - cVar2.f32059k);
        }
        float f11 = eVar.f7187m;
        if (f11 != 0.0f) {
            f10 /= f11;
        }
        ArrayList arrayList = this.f7168x;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((b) arrayList.get(size)).p(f10);
            } else {
                return;
            }
        }
    }
}
