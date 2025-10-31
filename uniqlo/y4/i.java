package y4;

import android.animation.TypeEvaluator;

/* compiled from: FloatArrayEvaluator.java */
/* loaded from: classes.dex */
public final class i implements TypeEvaluator<float[]> {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f36575a;

    public i(float[] fArr) {
        this.f36575a = fArr;
    }

    @Override // android.animation.TypeEvaluator
    public final float[] evaluate(float f10, float[] fArr, float[] fArr2) {
        float[] fArr3 = fArr;
        float[] fArr4 = fArr2;
        float[] fArr5 = this.f36575a;
        if (fArr5 == null) {
            fArr5 = new float[fArr3.length];
        }
        for (int i10 = 0; i10 < fArr5.length; i10++) {
            float f11 = fArr3[i10];
            fArr5[i10] = androidx.activity.b.a(fArr4[i10], f11, f10, f11);
        }
        return fArr5;
    }
}
