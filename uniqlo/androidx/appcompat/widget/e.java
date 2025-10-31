package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import v0.e0;

/* compiled from: AppCompatBackgroundHelper.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f2549a;

    /* renamed from: d, reason: collision with root package name */
    public x0 f2552d;

    /* renamed from: e, reason: collision with root package name */
    public x0 f2553e;

    /* renamed from: f, reason: collision with root package name */
    public x0 f2554f;

    /* renamed from: c, reason: collision with root package name */
    public int f2551c = -1;

    /* renamed from: b, reason: collision with root package name */
    public final i f2550b = i.a();

    public e(@NonNull View view) {
        this.f2549a = view;
    }

    public final void a() {
        boolean z10;
        View view = this.f2549a;
        Drawable background = view.getBackground();
        if (background != null) {
            boolean z11 = false;
            if (this.f2552d != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (this.f2554f == null) {
                    this.f2554f = new x0();
                }
                x0 x0Var = this.f2554f;
                x0Var.f2750a = null;
                x0Var.f2753d = false;
                x0Var.f2751b = null;
                x0Var.f2752c = false;
                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                ColorStateList g4 = e0.i.g(view);
                if (g4 != null) {
                    x0Var.f2753d = true;
                    x0Var.f2750a = g4;
                }
                PorterDuff.Mode h = e0.i.h(view);
                if (h != null) {
                    x0Var.f2752c = true;
                    x0Var.f2751b = h;
                }
                if (x0Var.f2753d || x0Var.f2752c) {
                    i.e(background, x0Var, view.getDrawableState());
                    z11 = true;
                }
                if (z11) {
                    return;
                }
            }
            x0 x0Var2 = this.f2553e;
            if (x0Var2 != null) {
                i.e(background, x0Var2, view.getDrawableState());
                return;
            }
            x0 x0Var3 = this.f2552d;
            if (x0Var3 != null) {
                i.e(background, x0Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        x0 x0Var = this.f2553e;
        if (x0Var != null) {
            return x0Var.f2750a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        x0 x0Var = this.f2553e;
        if (x0Var != null) {
            return x0Var.f2751b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i10) {
        ColorStateList h;
        View view = this.f2549a;
        Context context = view.getContext();
        int[] iArr = mp.t.f23552a0;
        z0 m4 = z0.m(context, attributeSet, iArr, i10);
        View view2 = this.f2549a;
        v0.e0.l(view2, view2.getContext(), iArr, attributeSet, m4.f2766b, i10);
        try {
            if (m4.l(0)) {
                this.f2551c = m4.i(0, -1);
                i iVar = this.f2550b;
                Context context2 = view.getContext();
                int i11 = this.f2551c;
                synchronized (iVar) {
                    h = iVar.f2584a.h(context2, i11);
                }
                if (h != null) {
                    g(h);
                }
            }
            if (m4.l(1)) {
                e0.i.q(view, m4.b(1));
            }
            if (m4.l(2)) {
                e0.i.r(view, g0.c(m4.h(2, -1), null));
            }
        } finally {
            m4.n();
        }
    }

    public final void e() {
        this.f2551c = -1;
        g(null);
        a();
    }

    public final void f(int i10) {
        ColorStateList colorStateList;
        this.f2551c = i10;
        i iVar = this.f2550b;
        if (iVar != null) {
            Context context = this.f2549a.getContext();
            synchronized (iVar) {
                colorStateList = iVar.f2584a.h(context, i10);
            }
        } else {
            colorStateList = null;
        }
        g(colorStateList);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2552d == null) {
                this.f2552d = new x0();
            }
            x0 x0Var = this.f2552d;
            x0Var.f2750a = colorStateList;
            x0Var.f2753d = true;
        } else {
            this.f2552d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f2553e == null) {
            this.f2553e = new x0();
        }
        x0 x0Var = this.f2553e;
        x0Var.f2750a = colorStateList;
        x0Var.f2753d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f2553e == null) {
            this.f2553e = new x0();
        }
        x0 x0Var = this.f2553e;
        x0Var.f2751b = mode;
        x0Var.f2752c = true;
        a();
    }
}
