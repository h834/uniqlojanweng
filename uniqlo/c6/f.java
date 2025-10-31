package c6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* compiled from: NullLayer.java */
/* loaded from: classes.dex */
public final class f extends b {
    public f(u5.i iVar, e eVar) {
        super(iVar, eVar);
    }

    @Override // c6.b, w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        super.d(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // c6.b
    public final void k(Canvas canvas, Matrix matrix, int i10) {
    }
}
