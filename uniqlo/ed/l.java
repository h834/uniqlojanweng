package ed;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import ed.g;
import java.util.ArrayList;
import java.util.BitSet;

/* compiled from: ShapeAppearancePathProvider.java */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final n[] f12852a = new n[4];

    /* renamed from: b, reason: collision with root package name */
    public final Matrix[] f12853b = new Matrix[4];

    /* renamed from: c, reason: collision with root package name */
    public final Matrix[] f12854c = new Matrix[4];

    /* renamed from: d, reason: collision with root package name */
    public final PointF f12855d = new PointF();

    /* renamed from: e, reason: collision with root package name */
    public final Path f12856e = new Path();

    /* renamed from: f, reason: collision with root package name */
    public final Path f12857f = new Path();

    /* renamed from: g, reason: collision with root package name */
    public final n f12858g = new n();
    public final float[] h = new float[2];

    /* renamed from: i, reason: collision with root package name */
    public final float[] f12859i = new float[2];

    /* renamed from: j, reason: collision with root package name */
    public final Path f12860j = new Path();

    /* renamed from: k, reason: collision with root package name */
    public final Path f12861k = new Path();

    /* renamed from: l, reason: collision with root package name */
    public final boolean f12862l = true;

    /* compiled from: ShapeAppearancePathProvider.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final l f12863a = new l();
    }

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f12852a[i10] = new n();
            this.f12853b[i10] = new Matrix();
            this.f12854c[i10] = new Matrix();
        }
    }

    public final void a(k kVar, float f10, RectF rectF, g.a aVar, @NonNull Path path) {
        int i10;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        n[] nVarArr;
        float abs;
        f fVar;
        Path path2;
        g.a aVar2;
        char c10;
        c cVar;
        d dVar;
        Path path3;
        l lVar = this;
        k kVar2 = kVar;
        g.a aVar3 = aVar;
        Path path4 = path;
        path.rewind();
        Path path5 = lVar.f12856e;
        path5.rewind();
        Path path6 = lVar.f12857f;
        path6.rewind();
        path6.addRect(rectF, Path.Direction.CW);
        int i11 = 0;
        while (true) {
            i10 = 4;
            matrixArr = lVar.f12854c;
            fArr = lVar.h;
            matrixArr2 = lVar.f12853b;
            nVarArr = lVar.f12852a;
            if (i11 >= 4) {
                break;
            }
            if (i11 == 1) {
                cVar = kVar2.f12836g;
            } else if (i11 == 2) {
                cVar = kVar2.h;
            } else if (i11 != 3) {
                cVar = kVar2.f12835f;
            } else {
                cVar = kVar2.f12834e;
            }
            if (i11 == 1) {
                dVar = kVar2.f12832c;
            } else if (i11 == 2) {
                dVar = kVar2.f12833d;
            } else if (i11 != 3) {
                dVar = kVar2.f12831b;
            } else {
                dVar = kVar2.f12830a;
            }
            n nVar = nVarArr[i11];
            dVar.getClass();
            dVar.a(f10, cVar.a(rectF), nVar);
            int i12 = i11 + 1;
            float f11 = (i12 % 4) * 90;
            matrixArr2[i11].reset();
            PointF pointF = lVar.f12855d;
            if (i11 == 1) {
                path3 = path5;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i11 == 2) {
                path3 = path5;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i11 != 3) {
                path3 = path5;
                pointF.set(rectF.right, rectF.top);
            } else {
                path3 = path5;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i11].setTranslate(pointF.x, pointF.y);
            matrixArr2[i11].preRotate(f11);
            n nVar2 = nVarArr[i11];
            fArr[0] = nVar2.f12868c;
            fArr[1] = nVar2.f12869d;
            matrixArr2[i11].mapPoints(fArr);
            matrixArr[i11].reset();
            matrixArr[i11].setTranslate(fArr[0], fArr[1]);
            matrixArr[i11].preRotate(f11);
            i11 = i12;
            path5 = path3;
        }
        Path path7 = path5;
        char c11 = 1;
        char c12 = 0;
        int i13 = 0;
        while (i13 < i10) {
            n nVar3 = nVarArr[i13];
            fArr[c12] = nVar3.f12866a;
            fArr[c11] = nVar3.f12867b;
            matrixArr2[i13].mapPoints(fArr);
            if (i13 == 0) {
                path4.moveTo(fArr[c12], fArr[c11]);
            } else {
                path4.lineTo(fArr[c12], fArr[c11]);
            }
            nVarArr[i13].c(matrixArr2[i13], path4);
            if (aVar3 != null) {
                n nVar4 = nVarArr[i13];
                Matrix matrix = matrixArr2[i13];
                g gVar = g.this;
                BitSet bitSet = gVar.f12793d;
                nVar4.getClass();
                bitSet.set(i13, false);
                nVar4.b(nVar4.f12871f);
                gVar.f12791b[i13] = new m(new ArrayList(nVar4.h), new Matrix(matrix));
            }
            int i14 = i13 + 1;
            int i15 = i14 % 4;
            n nVar5 = nVarArr[i13];
            fArr[0] = nVar5.f12868c;
            fArr[1] = nVar5.f12869d;
            matrixArr2[i13].mapPoints(fArr);
            n nVar6 = nVarArr[i15];
            float f12 = nVar6.f12866a;
            float[] fArr2 = lVar.f12859i;
            fArr2[0] = f12;
            fArr2[1] = nVar6.f12867b;
            matrixArr2[i15].mapPoints(fArr2);
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            n nVar7 = nVarArr[i13];
            fArr[0] = nVar7.f12868c;
            fArr[1] = nVar7.f12869d;
            matrixArr2[i13].mapPoints(fArr);
            if (i13 != 1 && i13 != 3) {
                abs = Math.abs(rectF.centerY() - fArr[1]);
            } else {
                abs = Math.abs(rectF.centerX() - fArr[0]);
            }
            n nVar8 = lVar.f12858g;
            nVar8.e(0.0f, 270.0f, 0.0f);
            if (i13 == 1) {
                fVar = kVar2.f12839k;
            } else if (i13 == 2) {
                fVar = kVar2.f12840l;
            } else if (i13 != 3) {
                fVar = kVar2.f12838j;
            } else {
                fVar = kVar2.f12837i;
            }
            fVar.b(max, abs, f10, nVar8);
            Path path8 = lVar.f12860j;
            path8.reset();
            nVar8.c(matrixArr[i13], path8);
            if (lVar.f12862l && (lVar.b(path8, i13) || lVar.b(path8, i15))) {
                path8.op(path8, path6, Path.Op.DIFFERENCE);
                fArr[0] = nVar8.f12866a;
                fArr[1] = nVar8.f12867b;
                matrixArr[i13].mapPoints(fArr);
                path2 = path7;
                path2.moveTo(fArr[0], fArr[1]);
                nVar8.c(matrixArr[i13], path2);
                aVar2 = aVar;
                path4 = path;
            } else {
                path2 = path7;
                path4 = path;
                nVar8.c(matrixArr[i13], path4);
                aVar2 = aVar;
            }
            if (aVar2 != null) {
                Matrix matrix2 = matrixArr[i13];
                g gVar2 = g.this;
                c10 = 0;
                gVar2.f12793d.set(i13 + 4, false);
                nVar8.b(nVar8.f12871f);
                gVar2.f12792c[i13] = new m(new ArrayList(nVar8.h), new Matrix(matrix2));
            } else {
                c10 = 0;
            }
            lVar = this;
            c12 = c10;
            aVar3 = aVar2;
            path7 = path2;
            i13 = i14;
            c11 = 1;
            i10 = 4;
            kVar2 = kVar;
        }
        Path path9 = path7;
        path.close();
        path9.close();
        if (path9.isEmpty()) {
            return;
        }
        path4.op(path9, Path.Op.UNION);
    }

    public final boolean b(Path path, int i10) {
        Path path2 = this.f12861k;
        path2.reset();
        this.f12852a[i10].c(this.f12853b[i10], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (!rectF.isEmpty()) {
            return true;
        }
        if (rectF.width() > 1.0f && rectF.height() > 1.0f) {
            return true;
        }
        return false;
    }
}
