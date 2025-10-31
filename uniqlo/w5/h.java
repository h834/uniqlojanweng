package w5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: GradientStrokeContent.java */
/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: o, reason: collision with root package name */
    public final String f33996o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f33997p;

    /* renamed from: q, reason: collision with root package name */
    public final w.e<LinearGradient> f33998q;

    /* renamed from: r, reason: collision with root package name */
    public final w.e<RadialGradient> f33999r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f34000s;

    /* renamed from: t, reason: collision with root package name */
    public final b6.f f34001t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final x5.a<b6.c, b6.c> f34002v;

    /* renamed from: w, reason: collision with root package name */
    public final x5.i f34003w;

    /* renamed from: x, reason: collision with root package name */
    public final x5.i f34004x;

    /* renamed from: y, reason: collision with root package name */
    public x5.o f34005y;

    public h(u5.i iVar, c6.b bVar, b6.e eVar) {
        super(iVar, bVar, eVar.h.toPaintCap(), eVar.f6600i.toPaintJoin(), eVar.f6601j, eVar.f6596d, eVar.f6599g, eVar.f6602k, eVar.f6603l);
        this.f33998q = new w.e<>();
        this.f33999r = new w.e<>();
        this.f34000s = new RectF();
        this.f33996o = eVar.f6593a;
        this.f34001t = eVar.f6594b;
        this.f33997p = eVar.f6604m;
        this.u = (int) (iVar.f32080b.b() / 32.0f);
        x5.a<b6.c, b6.c> b9 = eVar.f6595c.b();
        this.f34002v = b9;
        b9.a(this);
        bVar.e(b9);
        x5.a<?, ?> b10 = eVar.f6597e.b();
        this.f34003w = (x5.i) b10;
        b10.a(this);
        bVar.e(b10);
        x5.a<?, ?> b11 = eVar.f6598f.b();
        this.f34004x = (x5.i) b11;
        b11.a(this);
        bVar.e(b11);
    }

    @Override // w5.a, z5.f
    public final void c(h6.c cVar, Object obj) {
        super.c(cVar, obj);
        if (obj == u5.n.D) {
            x5.o oVar = this.f34005y;
            c6.b bVar = this.f33943f;
            if (oVar != null) {
                bVar.n(oVar);
            }
            if (cVar == null) {
                this.f34005y = null;
                return;
            }
            x5.o oVar2 = new x5.o(cVar, null);
            this.f34005y = oVar2;
            oVar2.a(this);
            bVar.e(this.f34005y);
        }
    }

    public final int[] e(int[] iArr) {
        x5.o oVar = this.f34005y;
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
    @Override // w5.a, w5.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        Shader shader;
        if (this.f33997p) {
            return;
        }
        d(this.f34000s, matrix, false);
        b6.f fVar = b6.f.LINEAR;
        b6.f fVar2 = this.f34001t;
        x5.a<b6.c, b6.c> aVar = this.f34002v;
        x5.i iVar = this.f34004x;
        x5.i iVar2 = this.f34003w;
        if (fVar2 == fVar) {
            long i11 = i();
            w.e<LinearGradient> eVar = this.f33998q;
            shader = (LinearGradient) eVar.e(i11, null);
            if (shader == null) {
                PointF f10 = iVar2.f();
                PointF f11 = iVar.f();
                b6.c f12 = aVar.f();
                shader = new LinearGradient(f10.x, f10.y, f11.x, f11.y, e(f12.f6585b), f12.f6584a, Shader.TileMode.CLAMP);
                eVar.g(i11, shader);
            }
        } else {
            long i12 = i();
            w.e<RadialGradient> eVar2 = this.f33999r;
            shader = (RadialGradient) eVar2.e(i12, null);
            if (shader == null) {
                PointF f13 = iVar2.f();
                PointF f14 = iVar.f();
                b6.c f15 = aVar.f();
                int[] e10 = e(f15.f6585b);
                float[] fArr = f15.f6584a;
                shader = new RadialGradient(f13.x, f13.y, (float) Math.hypot(f14.x - r10, f14.y - r11), e10, fArr, Shader.TileMode.CLAMP);
                eVar2.g(i12, shader);
            }
        }
        shader.setLocalMatrix(matrix);
        this.f33945i.setShader(shader);
        super.f(canvas, matrix, i10);
    }

    @Override // w5.b
    public final String getName() {
        return this.f33996o;
    }

    public final int i() {
        int i10;
        float f10 = this.f34003w.f35136d;
        float f11 = this.u;
        int round = Math.round(f10 * f11);
        int round2 = Math.round(this.f34004x.f35136d * f11);
        int round3 = Math.round(this.f34002v.f35136d * f11);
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
