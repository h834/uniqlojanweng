package vi;

import android.graphics.Rect;
import android.util.Log;
import ui.r;

/* compiled from: FitCenterStrategy.java */
/* loaded from: classes2.dex */
public final class i extends m {
    @Override // vi.m
    public final float a(r rVar, r rVar2) {
        if (rVar.f32632a > 0 && rVar.f32633b > 0) {
            int i10 = rVar.e(rVar2).f32632a;
            float f10 = (i10 * 1.0f) / rVar.f32632a;
            if (f10 > 1.0f) {
                f10 = (float) Math.pow(1.0f / f10, 1.1d);
            }
            float f11 = ((rVar2.f32633b * 1.0f) / r0.f32633b) * ((rVar2.f32632a * 1.0f) / i10);
            return (((1.0f / f11) / f11) / f11) * f10;
        }
        return 0.0f;
    }

    @Override // vi.m
    public final Rect b(r rVar, r rVar2) {
        r e10 = rVar.e(rVar2);
        Log.i("i", "Preview: " + rVar + "; Scaled: " + e10 + "; Want: " + rVar2);
        int i10 = e10.f32632a;
        int i11 = (i10 - rVar2.f32632a) / 2;
        int i12 = e10.f32633b;
        int i13 = (i12 - rVar2.f32633b) / 2;
        return new Rect(-i11, -i13, i10 - i11, i12 - i13);
    }
}
