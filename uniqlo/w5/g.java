package w5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import mp.t;
import x5.a;

/* compiled from: GradientFillContent.java */
/* loaded from: classes.dex */
public final class g implements d, a.InterfaceC0510a, j {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f33979a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f33980b;

    /* renamed from: c, reason: collision with root package name */
    public final c6.b f33981c;

    /* renamed from: d, reason: collision with root package name */
    public final w.e<LinearGradient> f33982d = new w.e<>();

    /* renamed from: e, reason: collision with root package name */
    public final w.e<RadialGradient> f33983e = new w.e<>();

    /* renamed from: f, reason: collision with root package name */
    public final Path f33984f;

    /* renamed from: g, reason: collision with root package name */
    public final v5.a f33985g;
    public final RectF h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f33986i;

    /* renamed from: j, reason: collision with root package name */
    public final b6.f f33987j;

    /* renamed from: k, reason: collision with root package name */
    public final x5.a<b6.c, b6.c> f33988k;

    /* renamed from: l, reason: collision with root package name */
    public final x5.f f33989l;

    /* renamed from: m, reason: collision with root package name */
    public final x5.i f33990m;

    /* renamed from: n, reason: collision with root package name */
    public final x5.i f33991n;

    /* renamed from: o, reason: collision with root package name */
    public x5.o f33992o;

    /* renamed from: p, reason: collision with root package name */
    public x5.o f33993p;

    /* renamed from: q, reason: collision with root package name */
    public final u5.i f33994q;

    /* renamed from: r, reason: collision with root package name */
    public final int f33995r;

    public g(u5.i iVar, c6.b bVar, b6.d dVar) {
        Path path = new Path();
        this.f33984f = path;
        this.f33985g = new v5.a(1);
        this.h = new RectF();
        this.f33986i = new ArrayList();
        this.f33981c = bVar;
        this.f33979a = dVar.f6592g;
        this.f33980b = dVar.h;
        this.f33994q = iVar;
        this.f33987j = dVar.f6586a;
        path.setFillType(dVar.f6587b);
        this.f33995r = (int) (iVar.f32080b.b() / 32.0f);
        x5.a<b6.c, b6.c> b9 = dVar.f6588c.b();
        this.f33988k = b9;
        b9.a(this);
        bVar.e(b9);
        x5.a<?, ?> b10 = dVar.f6589d.b();
        this.f33989l = (x5.f) b10;
        b10.a(this);
        bVar.e(b10);
        x5.a<?, ?> b11 = dVar.f6590e.b();
        this.f33990m = (x5.i) b11;
        b11.a(this);
        bVar.e(b11);
        x5.a<?, ?> b12 = dVar.f6591f.b();
        this.f33991n = (x5.i) b12;
        b12.a(this);
        bVar.e(b12);
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f33994q.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            b bVar = list2.get(i10);
            if (bVar instanceof l) {
                this.f33986i.add((l) bVar);
            }
        }
    }

    @Override // z5.f
    public final void c(h6.c cVar, Object obj) {
        if (obj == u5.n.f32131d) {
            this.f33989l.j(cVar);
            return;
        }
        ColorFilter colorFilter = u5.n.C;
        c6.b bVar = this.f33981c;
        if (obj == colorFilter) {
            x5.o oVar = this.f33992o;
            if (oVar != null) {
                bVar.n(oVar);
            }
            if (cVar == null) {
                this.f33992o = null;
                return;
            }
            x5.o oVar2 = new x5.o(cVar, null);
            this.f33992o = oVar2;
            oVar2.a(this);
            bVar.e(this.f33992o);
            return;
        }
        if (obj == u5.n.D) {
            x5.o oVar3 = this.f33993p;
            if (oVar3 != null) {
                bVar.n(oVar3);
            }
            if (cVar == null) {
                this.f33993p = null;
                return;
            }
            x5.o oVar4 = new x5.o(cVar, null);
            this.f33993p = oVar4;
            oVar4.a(this);
            bVar.e(this.f33993p);
        }
    }

    @Override // w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f33984f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f33986i;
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

    public final int[] e(int[] iArr) {
        x5.o oVar = this.f33993p;
        if (oVar != null) {
            Integer[] numArr = (Integer[]) oVar.f();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w5.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        Shader shader;
        if (this.f33980b) {
            return;
        }
        Path path = this.f33984f;
        path.reset();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f33986i;
            if (i11 >= arrayList.size()) {
                break;
            }
            path.addPath(((l) arrayList.get(i11)).g(), matrix);
            i11++;
        }
        path.computeBounds(this.h, false);
        b6.f fVar = b6.f.LINEAR;
        b6.f fVar2 = this.f33987j;
        x5.a<b6.c, b6.c> aVar = this.f33988k;
        x5.i iVar = this.f33991n;
        x5.i iVar2 = this.f33990m;
        if (fVar2 == fVar) {
            long i12 = i();
            w.e<LinearGradient> eVar = this.f33982d;
            shader = (LinearGradient) eVar.e(i12, null);
            if (shader == null) {
                PointF f10 = iVar2.f();
                PointF f11 = iVar.f();
                b6.c f12 = aVar.f();
                shader = new LinearGradient(f10.x, f10.y, f11.x, f11.y, e(f12.f6585b), f12.f6584a, Shader.TileMode.CLAMP);
                eVar.g(i12, shader);
            }
        } else {
            long i13 = i();
            w.e<RadialGradient> eVar2 = this.f33983e;
            shader = (RadialGradient) eVar2.e(i13, null);
            if (shader == null) {
                PointF f13 = iVar2.f();
                PointF f14 = iVar.f();
                b6.c f15 = aVar.f();
                int[] e10 = e(f15.f6585b);
                float[] fArr = f15.f6584a;
                float f16 = f13.x;
                float f17 = f13.y;
                float hypot = (float) Math.hypot(f14.x - f16, f14.y - f17);
                if (hypot <= 0.0f) {
                    hypot = 0.001f;
                }
                shader = new RadialGradient(f16, f17, hypot, e10, fArr, Shader.TileMode.CLAMP);
                eVar2.g(i13, shader);
            }
        }
        shader.setLocalMatrix(matrix);
        v5.a aVar2 = this.f33985g;
        aVar2.setShader(shader);
        x5.o oVar = this.f33992o;
        if (oVar != null) {
            aVar2.setColorFilter((ColorFilter) oVar.f());
        }
        PointF pointF = g6.f.f14641a;
        aVar2.setAlpha(Math.max(0, Math.min(255, (int) ((((i10 / 255.0f) * ((Integer) this.f33989l.f()).intValue()) / 100.0f) * 255.0f))));
        canvas.drawPath(path, aVar2);
        t.p();
    }

    @Override // w5.b
    public final String getName() {
        return this.f33979a;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        g6.f.d(eVar, i10, arrayList, eVar2, this);
    }

    public final int i() {
        int i10;
        float f10 = this.f33990m.f35136d;
        float f11 = this.f33995r;
        int round = Math.round(f10 * f11);
        int round2 = Math.round(this.f33991n.f35136d * f11);
        int round3 = Math.round(this.f33988k.f35136d * f11);
        if (round != 0) {
            i10 = round * 527;
        } else {
            i10 = 17;
        }
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        if (round3 != 0) {
            return i10 * 31 * round3;
        }
        return i10;
    }
}
