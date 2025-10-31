package c6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import b6.n;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: ShapeLayer.java */
/* loaded from: classes.dex */
public final class g extends b {

    /* renamed from: w, reason: collision with root package name */
    public final w5.c f7196w;

    public g(u5.i iVar, e eVar) {
        super(iVar, eVar);
        w5.c cVar = new w5.c(iVar, this, new n("__container", eVar.f7176a, false));
        this.f7196w = cVar;
        cVar.b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // c6.b, w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        super.d(rectF, matrix, z10);
        this.f7196w.d(rectF, this.f7155l, z10);
    }

    @Override // c6.b
    public final void k(@NonNull Canvas canvas, Matrix matrix, int i10) {
        this.f7196w.f(canvas, matrix, i10);
    }

    @Override // c6.b
    public final void o(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        this.f7196w.h(eVar, i10, arrayList, eVar2);
    }
}
