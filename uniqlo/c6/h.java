package c6;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import u5.n;
import x5.o;

/* compiled from: SolidLayer.java */
/* loaded from: classes.dex */
public final class h extends b {
    public final e A;
    public o B;

    /* renamed from: w, reason: collision with root package name */
    public final RectF f7197w;

    /* renamed from: x, reason: collision with root package name */
    public final v5.a f7198x;

    /* renamed from: y, reason: collision with root package name */
    public final float[] f7199y;

    /* renamed from: z, reason: collision with root package name */
    public final Path f7200z;

    public h(u5.i iVar, e eVar) {
        super(iVar, eVar);
        this.f7197w = new RectF();
        v5.a aVar = new v5.a();
        this.f7198x = aVar;
        this.f7199y = new float[8];
        this.f7200z = new Path();
        this.A = eVar;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(eVar.f7186l);
    }

    @Override // c6.b, z5.f
    public final void c(h6.c cVar, Object obj) {
        super.c(cVar, obj);
        if (obj == n.C) {
            if (cVar == null) {
                this.B = null;
            } else {
                this.B = new o(cVar, null);
            }
        }
    }

    @Override // c6.b, w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        super.d(rectF, matrix, z10);
        RectF rectF2 = this.f7197w;
        e eVar = this.A;
        rectF2.set(0.0f, 0.0f, eVar.f7184j, eVar.f7185k);
        this.f7155l.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // c6.b
    public final void k(Canvas canvas, Matrix matrix, int i10) {
        int intValue;
        e eVar = this.A;
        int alpha = Color.alpha(eVar.f7186l);
        if (alpha == 0) {
            return;
        }
        x5.a<Integer, Integer> aVar = this.u.f35168j;
        if (aVar == null) {
            intValue = 100;
        } else {
            intValue = aVar.f().intValue();
        }
        int i11 = (int) ((((alpha / 255.0f) * intValue) / 100.0f) * (i10 / 255.0f) * 255.0f);
        v5.a aVar2 = this.f7198x;
        aVar2.setAlpha(i11);
        o oVar = this.B;
        if (oVar != null) {
            aVar2.setColorFilter((ColorFilter) oVar.f());
        }
        if (i11 > 0) {
            float[] fArr = this.f7199y;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f10 = eVar.f7184j;
            fArr[2] = f10;
            fArr[3] = 0.0f;
            fArr[4] = f10;
            float f11 = eVar.f7185k;
            fArr[5] = f11;
            fArr[6] = 0.0f;
            fArr[7] = f11;
            matrix.mapPoints(fArr);
            Path path = this.f7200z;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, aVar2);
        }
    }
}
