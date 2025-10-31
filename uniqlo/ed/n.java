package ed;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* compiled from: ShapePath.java */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f12866a;

    /* renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f12867b;

    /* renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f12868c;

    /* renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f12869d;

    /* renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f12870e;

    /* renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f12871f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f12872g = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* compiled from: ShapePath.java */
    /* loaded from: classes2.dex */
    public static class a extends f {

        /* renamed from: c, reason: collision with root package name */
        public final c f12873c;

        public a(c cVar) {
            this.f12873c = cVar;
        }

        @Override // ed.n.f
        public final void a(Matrix matrix, @NonNull dd.a aVar, int i10, @NonNull Canvas canvas) {
            boolean z10;
            c cVar = this.f12873c;
            float f10 = cVar.f12881f;
            float f11 = cVar.f12882g;
            RectF rectF = new RectF(cVar.f12877b, cVar.f12878c, cVar.f12879d, cVar.f12880e);
            aVar.getClass();
            if (f11 < 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            Path path = aVar.f11939g;
            int[] iArr = dd.a.f11931k;
            if (z10) {
                iArr[0] = 0;
                iArr[1] = aVar.f11938f;
                iArr[2] = aVar.f11937e;
                iArr[3] = aVar.f11936d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f10, f11);
                path.close();
                float f12 = -i10;
                rectF.inset(f12, f12);
                iArr[0] = 0;
                iArr[1] = aVar.f11936d;
                iArr[2] = aVar.f11937e;
                iArr[3] = aVar.f11938f;
            }
            float width = rectF.width() / 2.0f;
            if (width > 0.0f) {
                float f13 = 1.0f - (i10 / width);
                float[] fArr = dd.a.f11932l;
                fArr[1] = f13;
                fArr[2] = ((1.0f - f13) / 2.0f) + f13;
                RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP);
                Paint paint = aVar.f11934b;
                paint.setShader(radialGradient);
                canvas.save();
                canvas.concat(matrix);
                canvas.scale(1.0f, rectF.height() / rectF.width());
                if (!z10) {
                    canvas.clipPath(path, Region.Op.DIFFERENCE);
                    canvas.drawPath(path, aVar.h);
                }
                canvas.drawArc(rectF, f10, f11, true, paint);
                canvas.restore();
            }
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes2.dex */
    public static class b extends f {

        /* renamed from: c, reason: collision with root package name */
        public final d f12874c;

        /* renamed from: d, reason: collision with root package name */
        public final float f12875d;

        /* renamed from: e, reason: collision with root package name */
        public final float f12876e;

        public b(d dVar, float f10, float f11) {
            this.f12874c = dVar;
            this.f12875d = f10;
            this.f12876e = f11;
        }

        @Override // ed.n.f
        public final void a(Matrix matrix, @NonNull dd.a aVar, int i10, @NonNull Canvas canvas) {
            d dVar = this.f12874c;
            float f10 = dVar.f12884c;
            float f11 = this.f12876e;
            float f12 = dVar.f12883b;
            float f13 = this.f12875d;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f10 - f11, f12 - f13), 0.0f);
            Matrix matrix2 = this.f12887a;
            matrix2.set(matrix);
            matrix2.preTranslate(f13, f11);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i10;
            rectF.offset(0.0f, -i10);
            int[] iArr = dd.a.f11929i;
            iArr[0] = aVar.f11938f;
            iArr[1] = aVar.f11937e;
            iArr[2] = aVar.f11936d;
            Paint paint = aVar.f11935c;
            float f14 = rectF.left;
            paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, dd.a.f11930j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            d dVar = this.f12874c;
            return (float) Math.toDegrees(Math.atan((dVar.f12884c - this.f12876e) / (dVar.f12883b - this.f12875d)));
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes2.dex */
    public static class c extends e {
        public static final RectF h = new RectF();

        /* renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f12877b;

        /* renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f12878c;

        /* renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f12879d;

        /* renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f12880e;

        /* renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f12881f;

        /* renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f12882g;

        public c(float f10, float f11, float f12, float f13) {
            this.f12877b = f10;
            this.f12878c = f11;
            this.f12879d = f12;
            this.f12880e = f13;
        }

        @Override // ed.n.e
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f12885a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(this.f12877b, this.f12878c, this.f12879d, this.f12880e);
            path.arcTo(rectF, this.f12881f, this.f12882g, false);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes2.dex */
    public static class d extends e {

        /* renamed from: b, reason: collision with root package name */
        public float f12883b;

        /* renamed from: c, reason: collision with root package name */
        public float f12884c;

        @Override // ed.n.e
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f12885a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f12883b, this.f12884c);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes2.dex */
    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f12885a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes2.dex */
    public static abstract class f {

        /* renamed from: b, reason: collision with root package name */
        public static final Matrix f12886b = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f12887a = new Matrix();

        public abstract void a(Matrix matrix, dd.a aVar, int i10, Canvas canvas);
    }

    public n() {
        e(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        boolean z10;
        float f16;
        c cVar = new c(f10, f11, f12, f13);
        cVar.f12881f = f14;
        cVar.f12882g = f15;
        this.f12872g.add(cVar);
        a aVar = new a(cVar);
        float f17 = f14 + f15;
        if (f15 < 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        if (z10) {
            f16 = (180.0f + f17) % 360.0f;
        } else {
            f16 = f17;
        }
        b(f14);
        this.h.add(aVar);
        this.f12870e = f16;
        double d5 = f17;
        this.f12868c = (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d5)))) + ((f10 + f12) * 0.5f);
        this.f12869d = (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d5)))) + ((f11 + f13) * 0.5f);
    }

    public final void b(float f10) {
        float f11 = this.f12870e;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > 180.0f) {
            return;
        }
        float f13 = this.f12868c;
        float f14 = this.f12869d;
        c cVar = new c(f13, f14, f13, f14);
        cVar.f12881f = this.f12870e;
        cVar.f12882g = f12;
        this.h.add(new a(cVar));
        this.f12870e = f10;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f12872g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) arrayList.get(i10)).a(matrix, path);
        }
    }

    public final void d(float f10, float f11) {
        d dVar = new d();
        dVar.f12883b = f10;
        dVar.f12884c = f11;
        this.f12872g.add(dVar);
        b bVar = new b(dVar, this.f12868c, this.f12869d);
        float b9 = bVar.b() + 270.0f;
        float b10 = bVar.b() + 270.0f;
        b(b9);
        this.h.add(bVar);
        this.f12870e = b10;
        this.f12868c = f10;
        this.f12869d = f11;
    }

    public final void e(float f10, float f11, float f12) {
        this.f12866a = 0.0f;
        this.f12867b = f10;
        this.f12868c = 0.0f;
        this.f12869d = f10;
        this.f12870e = f11;
        this.f12871f = (f11 + f12) % 360.0f;
        this.f12872g.clear();
        this.h.clear();
    }
}
