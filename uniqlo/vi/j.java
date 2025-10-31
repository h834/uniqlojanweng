package vi;

import android.graphics.Rect;
import ui.r;

/* compiled from: FitXYStrategy.java */
/* loaded from: classes2.dex */
public final class j extends m {
    @Override // vi.m
    public final float a(r rVar, r rVar2) {
        int i10;
        int i11 = rVar.f32632a;
        if (i11 > 0 && (i10 = rVar.f32633b) > 0) {
            int i12 = rVar2.f32632a;
            float f10 = (i11 * 1.0f) / i12;
            if (f10 < 1.0f) {
                f10 = 1.0f / f10;
            }
            float f11 = i10;
            float f12 = rVar2.f32633b;
            float f13 = (f11 * 1.0f) / f12;
            if (f13 < 1.0f) {
                f13 = 1.0f / f13;
            }
            float f14 = (1.0f / f10) / f13;
            float f15 = ((i11 * 1.0f) / f11) / ((i12 * 1.0f) / f12);
            if (f15 < 1.0f) {
                f15 = 1.0f / f15;
            }
            return (((1.0f / f15) / f15) / f15) * f14;
        }
        return 0.0f;
    }

    @Override // vi.m
    public final Rect b(r rVar, r rVar2) {
        return new Rect(0, 0, rVar2.f32632a, rVar2.f32633b);
    }
}
