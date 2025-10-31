package ec;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: AnimationUtils.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f12767a = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public static final u1.b f12768b = new u1.b();

    /* renamed from: c, reason: collision with root package name */
    public static final u1.a f12769c = new u1.a();

    /* renamed from: d, reason: collision with root package name */
    public static final u1.c f12770d = new u1.c();

    /* renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f12771e = new DecelerateInterpolator();

    public static float a(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        if (f14 >= f13) {
            return f11;
        }
        return androidx.activity.b.a(f11, f10, (f14 - f12) / (f13 - f12), f10);
    }

    public static int b(float f10, int i10, int i11) {
        return Math.round(f10 * (i11 - i10)) + i10;
    }
}
