package x5;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import java.util.Collections;
import x5.a;

/* compiled from: TransformKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f35160a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f35161b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f35162c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f35163d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f35164e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public a<PointF, PointF> f35165f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public a<?, PointF> f35166g;

    @NonNull
    public a<h6.d, h6.d> h;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public a<Float, Float> f35167i;

    /* renamed from: j, reason: collision with root package name */
    @NonNull
    public a<Integer, Integer> f35168j;

    /* renamed from: k, reason: collision with root package name */
    public c f35169k;

    /* renamed from: l, reason: collision with root package name */
    public c f35170l;

    /* renamed from: m, reason: collision with root package name */
    public a<?, Float> f35171m;

    /* renamed from: n, reason: collision with root package name */
    public a<?, Float> f35172n;

    public n(a6.g gVar) {
        a<PointF, PointF> b9;
        a<PointF, PointF> b10;
        a<h6.d, h6.d> b11;
        a<Float, Float> b12;
        c cVar;
        c cVar2;
        t2.c cVar3 = gVar.f326a;
        if (cVar3 == null) {
            b9 = null;
        } else {
            b9 = cVar3.b();
        }
        this.f35165f = b9;
        a6.h<PointF, PointF> hVar = gVar.f327b;
        if (hVar == null) {
            b10 = null;
        } else {
            b10 = hVar.b();
        }
        this.f35166g = b10;
        a6.a aVar = gVar.f328c;
        if (aVar == null) {
            b11 = null;
        } else {
            b11 = aVar.b();
        }
        this.h = b11;
        a6.b bVar = gVar.f329d;
        if (bVar == null) {
            b12 = null;
        } else {
            b12 = bVar.b();
        }
        this.f35167i = b12;
        a6.b bVar2 = gVar.f331f;
        if (bVar2 == null) {
            cVar = null;
        } else {
            cVar = (c) bVar2.b();
        }
        this.f35169k = cVar;
        if (cVar != null) {
            this.f35161b = new Matrix();
            this.f35162c = new Matrix();
            this.f35163d = new Matrix();
            this.f35164e = new float[9];
        } else {
            this.f35161b = null;
            this.f35162c = null;
            this.f35163d = null;
            this.f35164e = null;
        }
        a6.b bVar3 = gVar.f332g;
        if (bVar3 == null) {
            cVar2 = null;
        } else {
            cVar2 = (c) bVar3.b();
        }
        this.f35170l = cVar2;
        a6.d dVar = gVar.f330e;
        if (dVar != null) {
            this.f35168j = dVar.b();
        }
        a6.b bVar4 = gVar.h;
        if (bVar4 != null) {
            this.f35171m = bVar4.b();
        } else {
            this.f35171m = null;
        }
        a6.b bVar5 = gVar.f333i;
        if (bVar5 != null) {
            this.f35172n = bVar5.b();
        } else {
            this.f35172n = null;
        }
    }

    public final void a(c6.b bVar) {
        bVar.e(this.f35168j);
        bVar.e(this.f35171m);
        bVar.e(this.f35172n);
        bVar.e(this.f35165f);
        bVar.e(this.f35166g);
        bVar.e(this.h);
        bVar.e(this.f35167i);
        bVar.e(this.f35169k);
        bVar.e(this.f35170l);
    }

    public final void b(a.InterfaceC0510a interfaceC0510a) {
        a<Integer, Integer> aVar = this.f35168j;
        if (aVar != null) {
            aVar.a(interfaceC0510a);
        }
        a<?, Float> aVar2 = this.f35171m;
        if (aVar2 != null) {
            aVar2.a(interfaceC0510a);
        }
        a<?, Float> aVar3 = this.f35172n;
        if (aVar3 != null) {
            aVar3.a(interfaceC0510a);
        }
        a<PointF, PointF> aVar4 = this.f35165f;
        if (aVar4 != null) {
            aVar4.a(interfaceC0510a);
        }
        a<?, PointF> aVar5 = this.f35166g;
        if (aVar5 != null) {
            aVar5.a(interfaceC0510a);
        }
        a<h6.d, h6.d> aVar6 = this.h;
        if (aVar6 != null) {
            aVar6.a(interfaceC0510a);
        }
        a<Float, Float> aVar7 = this.f35167i;
        if (aVar7 != null) {
            aVar7.a(interfaceC0510a);
        }
        c cVar = this.f35169k;
        if (cVar != null) {
            cVar.a(interfaceC0510a);
        }
        c cVar2 = this.f35170l;
        if (cVar2 != null) {
            cVar2.a(interfaceC0510a);
        }
    }

    public final boolean c(h6.c cVar, Object obj) {
        c cVar2;
        c cVar3;
        a<?, Float> aVar;
        a<?, Float> aVar2;
        if (obj == u5.n.f32132e) {
            a<PointF, PointF> aVar3 = this.f35165f;
            if (aVar3 == null) {
                this.f35165f = new o(cVar, new PointF());
                return true;
            }
            aVar3.j(cVar);
            return true;
        }
        if (obj == u5.n.f32133f) {
            a<?, PointF> aVar4 = this.f35166g;
            if (aVar4 == null) {
                this.f35166g = new o(cVar, new PointF());
                return true;
            }
            aVar4.j(cVar);
            return true;
        }
        if (obj == u5.n.f32137k) {
            a<h6.d, h6.d> aVar5 = this.h;
            if (aVar5 == null) {
                this.h = new o(cVar, new h6.d());
                return true;
            }
            aVar5.j(cVar);
            return true;
        }
        if (obj == u5.n.f32138l) {
            a<Float, Float> aVar6 = this.f35167i;
            if (aVar6 == null) {
                this.f35167i = new o(cVar, Float.valueOf(0.0f));
                return true;
            }
            aVar6.j(cVar);
            return true;
        }
        if (obj == u5.n.f32130c) {
            a<Integer, Integer> aVar7 = this.f35168j;
            if (aVar7 == null) {
                this.f35168j = new o(cVar, 100);
                return true;
            }
            aVar7.j(cVar);
            return true;
        }
        if (obj == u5.n.f32150y && (aVar2 = this.f35171m) != null) {
            if (aVar2 == null) {
                this.f35171m = new o(cVar, 100);
                return true;
            }
            aVar2.j(cVar);
            return true;
        }
        if (obj == u5.n.f32151z && (aVar = this.f35172n) != null) {
            if (aVar == null) {
                this.f35172n = new o(cVar, 100);
                return true;
            }
            aVar.j(cVar);
            return true;
        }
        if (obj == u5.n.f32139m && (cVar3 = this.f35169k) != null) {
            if (cVar3 == null) {
                this.f35169k = new c(Collections.singletonList(new h6.a(Float.valueOf(0.0f))));
            }
            this.f35169k.j(cVar);
            return true;
        }
        if (obj == u5.n.f32140n && (cVar2 = this.f35170l) != null) {
            if (cVar2 == null) {
                this.f35170l = new c(Collections.singletonList(new h6.a(Float.valueOf(0.0f))));
            }
            this.f35170l.j(cVar);
            return true;
        }
        return false;
    }

    public final Matrix d() {
        float cos;
        float sin;
        float[] fArr;
        float k10;
        Matrix matrix = this.f35160a;
        matrix.reset();
        a<?, PointF> aVar = this.f35166g;
        if (aVar != null) {
            PointF f10 = aVar.f();
            float f11 = f10.x;
            if (f11 != 0.0f || f10.y != 0.0f) {
                matrix.preTranslate(f11, f10.y);
            }
        }
        a<Float, Float> aVar2 = this.f35167i;
        if (aVar2 != null) {
            if (aVar2 instanceof o) {
                k10 = aVar2.f().floatValue();
            } else {
                k10 = ((c) aVar2).k();
            }
            if (k10 != 0.0f) {
                matrix.preRotate(k10);
            }
        }
        if (this.f35169k != null) {
            if (this.f35170l == null) {
                cos = 0.0f;
            } else {
                cos = (float) Math.cos(Math.toRadians((-r2.k()) + 90.0f));
            }
            if (this.f35170l == null) {
                sin = 1.0f;
            } else {
                sin = (float) Math.sin(Math.toRadians((-r6.k()) + 90.0f));
            }
            float tan = (float) Math.tan(Math.toRadians(this.f35169k.k()));
            int i10 = 0;
            while (true) {
                fArr = this.f35164e;
                if (i10 >= 9) {
                    break;
                }
                fArr[i10] = 0.0f;
                i10++;
            }
            fArr[0] = cos;
            fArr[1] = sin;
            float f12 = -sin;
            fArr[3] = f12;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f35161b;
            matrix2.setValues(fArr);
            for (int i11 = 0; i11 < 9; i11++) {
                fArr[i11] = 0.0f;
            }
            fArr[0] = 1.0f;
            fArr[3] = tan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f35162c;
            matrix3.setValues(fArr);
            for (int i12 = 0; i12 < 9; i12++) {
                fArr[i12] = 0.0f;
            }
            fArr[0] = cos;
            fArr[1] = f12;
            fArr[3] = sin;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.f35163d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        a<h6.d, h6.d> aVar3 = this.h;
        if (aVar3 != null) {
            h6.d f13 = aVar3.f();
            float f14 = f13.f15590a;
            if (f14 != 1.0f || f13.f15591b != 1.0f) {
                matrix.preScale(f14, f13.f15591b);
            }
        }
        a<PointF, PointF> aVar4 = this.f35165f;
        if (aVar4 != null) {
            PointF f15 = aVar4.f();
            float f16 = f15.x;
            if (f16 != 0.0f || f15.y != 0.0f) {
                matrix.preTranslate(-f16, -f15.y);
            }
        }
        return matrix;
    }

    public final Matrix e(float f10) {
        PointF f11;
        h6.d f12;
        float f13;
        a<?, PointF> aVar = this.f35166g;
        PointF pointF = null;
        if (aVar == null) {
            f11 = null;
        } else {
            f11 = aVar.f();
        }
        a<h6.d, h6.d> aVar2 = this.h;
        if (aVar2 == null) {
            f12 = null;
        } else {
            f12 = aVar2.f();
        }
        Matrix matrix = this.f35160a;
        matrix.reset();
        if (f11 != null) {
            matrix.preTranslate(f11.x * f10, f11.y * f10);
        }
        if (f12 != null) {
            double d5 = f10;
            matrix.preScale((float) Math.pow(f12.f15590a, d5), (float) Math.pow(f12.f15591b, d5));
        }
        a<Float, Float> aVar3 = this.f35167i;
        if (aVar3 != null) {
            float floatValue = aVar3.f().floatValue();
            a<PointF, PointF> aVar4 = this.f35165f;
            if (aVar4 != null) {
                pointF = aVar4.f();
            }
            float f14 = floatValue * f10;
            float f15 = 0.0f;
            if (pointF == null) {
                f13 = 0.0f;
            } else {
                f13 = pointF.x;
            }
            if (pointF != null) {
                f15 = pointF.y;
            }
            matrix.preRotate(f14, f13, f15);
        }
        return matrix;
    }
}
