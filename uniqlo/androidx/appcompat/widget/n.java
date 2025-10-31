package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: AppCompatImageHelper.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f2657a;

    /* renamed from: b, reason: collision with root package name */
    public x0 f2658b;

    /* renamed from: c, reason: collision with root package name */
    public int f2659c = 0;

    public n(@NonNull ImageView imageView) {
        this.f2657a = imageView;
    }

    public final void a() {
        x0 x0Var;
        ImageView imageView = this.f2657a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            g0.a(drawable);
        }
        if (drawable != null && (x0Var = this.f2658b) != null) {
            i.e(drawable, x0Var, imageView.getDrawableState());
        }
    }

    public final void b(AttributeSet attributeSet, int i10) {
        int i11;
        ImageView imageView = this.f2657a;
        Context context = imageView.getContext();
        int[] iArr = mp.t.F;
        z0 m4 = z0.m(context, attributeSet, iArr, i10);
        v0.e0.l(imageView, imageView.getContext(), iArr, attributeSet, m4.f2766b, i10);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (i11 = m4.i(1, -1)) != -1 && (drawable = j.a.a(imageView.getContext(), i11)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                g0.a(drawable);
            }
            if (m4.l(2)) {
                z0.e.c(imageView, m4.b(2));
            }
            if (m4.l(3)) {
                z0.e.d(imageView, g0.c(m4.h(3, -1), null));
            }
        } finally {
            m4.n();
        }
    }

    public final void c(int i10) {
        ImageView imageView = this.f2657a;
        if (i10 != 0) {
            Drawable a10 = j.a.a(imageView.getContext(), i10);
            if (a10 != null) {
                g0.a(a10);
            }
            imageView.setImageDrawable(a10);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
