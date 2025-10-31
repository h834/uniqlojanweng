package uc;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.NonNull;
import bd.b;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ElevationOverlayProvider.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: f, reason: collision with root package name */
    public static final int f32487f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f32488a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32489b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32490c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32491d;

    /* renamed from: e, reason: collision with root package name */
    public final float f32492e;

    public a(@NonNull Context context) {
        boolean b9 = b.b(R.attr.elevationOverlayEnabled, context, false);
        int a10 = rc.a.a(context, R.attr.elevationOverlayColor, 0);
        int a11 = rc.a.a(context, R.attr.elevationOverlayAccentColor, 0);
        int a12 = rc.a.a(context, R.attr.colorSurface, 0);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f32488a = b9;
        this.f32489b = a10;
        this.f32490c = a11;
        this.f32491d = a12;
        this.f32492e = f10;
    }

    public final int a(int i10, float f10) {
        boolean z10;
        float f11;
        int i11;
        if (this.f32488a) {
            if (m0.a.c(i10, 255) == this.f32491d) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (this.f32492e > 0.0f && f10 > 0.0f) {
                    f11 = Math.min(((((float) Math.log1p(f10 / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
                } else {
                    f11 = 0.0f;
                }
                int alpha = Color.alpha(i10);
                int d5 = rc.a.d(f11, m0.a.c(i10, 255), this.f32489b);
                if (f11 > 0.0f && (i11 = this.f32490c) != 0) {
                    d5 = m0.a.b(m0.a.c(i11, f32487f), d5);
                }
                return m0.a.c(d5, alpha);
            }
            return i10;
        }
        return i10;
    }
}
