package ec;

import android.animation.TypeEvaluator;
import androidx.annotation.NonNull;

/* compiled from: ArgbEvaluatorCompat.java */
/* loaded from: classes2.dex */
public final class c implements TypeEvaluator<Integer> {

    /* renamed from: a, reason: collision with root package name */
    public static final c f12772a = new c();

    @Override // android.animation.TypeEvaluator
    @NonNull
    public final Integer evaluate(float f10, Integer num, Integer num2) {
        int intValue = num.intValue();
        float f11 = ((intValue >> 24) & 255) / 255.0f;
        int intValue2 = num2.intValue();
        float f12 = ((intValue2 >> 24) & 255) / 255.0f;
        float pow = (float) Math.pow(((intValue >> 16) & 255) / 255.0f, 2.2d);
        float pow2 = (float) Math.pow(((intValue >> 8) & 255) / 255.0f, 2.2d);
        float pow3 = (float) Math.pow((intValue & 255) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(((intValue2 >> 16) & 255) / 255.0f, 2.2d);
        float pow5 = (float) Math.pow(((intValue2 >> 8) & 255) / 255.0f, 2.2d);
        float pow6 = (float) Math.pow((intValue2 & 255) / 255.0f, 2.2d);
        float a10 = androidx.activity.b.a(f12, f11, f10, f11);
        float a11 = androidx.activity.b.a(pow4, pow, f10, pow);
        float a12 = androidx.activity.b.a(pow5, pow2, f10, pow2);
        float a13 = androidx.activity.b.a(pow6, pow3, f10, pow3);
        float pow7 = ((float) Math.pow(a11, 0.45454545454545453d)) * 255.0f;
        float pow8 = ((float) Math.pow(a12, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(a13, 0.45454545454545453d)) * 255.0f) | (Math.round(pow7) << 16) | (Math.round(a10 * 255.0f) << 24) | (Math.round(pow8) << 8));
    }
}
