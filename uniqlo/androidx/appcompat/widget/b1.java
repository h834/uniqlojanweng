package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c;
import com.uniqlo.sg.catalogue.R;
import i.g;

/* compiled from: ToolbarWidgetWrapper.java */
/* loaded from: classes.dex */
public final class b1 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final Toolbar f2508a;

    /* renamed from: b, reason: collision with root package name */
    public int f2509b;

    /* renamed from: c, reason: collision with root package name */
    public s0 f2510c;

    /* renamed from: d, reason: collision with root package name */
    public View f2511d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f2512e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f2513f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f2514g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f2515i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f2516j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f2517k;

    /* renamed from: l, reason: collision with root package name */
    public Window.Callback f2518l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2519m;

    /* renamed from: n, reason: collision with root package name */
    public c f2520n;

    /* renamed from: o, reason: collision with root package name */
    public int f2521o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f2522p;

    /* compiled from: ToolbarWidgetWrapper.java */
    /* loaded from: classes.dex */
    public class a extends v0.r0 {

        /* renamed from: a, reason: collision with root package name */
        public boolean f2523a = false;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2524b;

        public a(int i10) {
            this.f2524b = i10;
        }

        @Override // v0.r0, v0.q0
        public final void a(View view) {
            this.f2523a = true;
        }

        @Override // v0.r0, v0.q0
        public final void b() {
            b1.this.f2508a.setVisibility(0);
        }

        @Override // v0.q0
        public final void c() {
            if (!this.f2523a) {
                b1.this.f2508a.setVisibility(this.f2524b);
            }
        }
    }

    public b1(Toolbar toolbar, boolean z10) {
        boolean z11;
        Drawable drawable;
        this.f2521o = 0;
        this.f2508a = toolbar;
        this.f2515i = toolbar.getTitle();
        this.f2516j = toolbar.getSubtitle();
        if (this.f2515i != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.h = z11;
        this.f2514g = toolbar.getNavigationIcon();
        z0 m4 = z0.m(toolbar.getContext(), null, mp.t.A, R.attr.actionBarStyle);
        int i10 = 15;
        this.f2522p = m4.e(15);
        if (z10) {
            CharSequence k10 = m4.k(27);
            if (!TextUtils.isEmpty(k10)) {
                setTitle(k10);
            }
            CharSequence k11 = m4.k(25);
            if (!TextUtils.isEmpty(k11)) {
                this.f2516j = k11;
                if ((this.f2509b & 8) != 0) {
                    toolbar.setSubtitle(k11);
                }
            }
            Drawable e10 = m4.e(20);
            if (e10 != null) {
                this.f2513f = e10;
                t();
            }
            Drawable e11 = m4.e(17);
            if (e11 != null) {
                setIcon(e11);
            }
            if (this.f2514g == null && (drawable = this.f2522p) != null) {
                this.f2514g = drawable;
                if ((this.f2509b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            k(m4.h(10, 0));
            int i11 = m4.i(9, 0);
            if (i11 != 0) {
                View inflate = LayoutInflater.from(toolbar.getContext()).inflate(i11, (ViewGroup) toolbar, false);
                View view = this.f2511d;
                if (view != null && (this.f2509b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f2511d = inflate;
                if (inflate != null && (this.f2509b & 16) != 0) {
                    toolbar.addView(inflate);
                }
                k(this.f2509b | 16);
            }
            int layoutDimension = m4.f2766b.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int c10 = m4.c(7, -1);
            int c11 = m4.c(3, -1);
            if (c10 >= 0 || c11 >= 0) {
                int max = Math.max(c10, 0);
                int max2 = Math.max(c11, 0);
                if (toolbar.B == null) {
                    toolbar.B = new r0();
                }
                toolbar.B.a(max, max2);
            }
            int i12 = m4.i(28, 0);
            if (i12 != 0) {
                Context context = toolbar.getContext();
                toolbar.f2471t = i12;
                AppCompatTextView appCompatTextView = toolbar.f2458b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, i12);
                }
            }
            int i13 = m4.i(26, 0);
            if (i13 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.u = i13;
                AppCompatTextView appCompatTextView2 = toolbar.f2460c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, i13);
                }
            }
            int i14 = m4.i(22, 0);
            if (i14 != 0) {
                toolbar.setPopupTheme(i14);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f2522p = toolbar.getNavigationIcon();
            } else {
                i10 = 11;
            }
            this.f2509b = i10;
        }
        m4.n();
        if (R.string.abc_action_bar_up_description != this.f2521o) {
            this.f2521o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i15 = this.f2521o;
                String string = i15 != 0 ? getContext().getString(i15) : null;
                this.f2517k = string;
                if ((this.f2509b & 4) != 0) {
                    if (TextUtils.isEmpty(string)) {
                        toolbar.setNavigationContentDescription(this.f2521o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f2517k);
                    }
                }
            }
        }
        this.f2517k = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new a1(this));
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean a() {
        boolean z10;
        ActionMenuView actionMenuView = this.f2508a.f2456a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.B;
        if (cVar != null && cVar.i()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.c0
    public final void b() {
        this.f2519m = true;
    }

    @Override // androidx.appcompat.widget.c0
    public final void c(androidx.appcompat.view.menu.f fVar, g.d dVar) {
        c cVar = this.f2520n;
        Toolbar toolbar = this.f2508a;
        if (cVar == null) {
            this.f2520n = new c(toolbar.getContext());
        }
        c cVar2 = this.f2520n;
        cVar2.f2169e = dVar;
        if (fVar != null || toolbar.f2456a != null) {
            toolbar.e();
            androidx.appcompat.view.menu.f fVar2 = toolbar.f2456a.f2335x;
            if (fVar2 != fVar) {
                if (fVar2 != null) {
                    fVar2.r(toolbar.T);
                    fVar2.r(toolbar.U);
                }
                if (toolbar.U == null) {
                    toolbar.U = new Toolbar.f();
                }
                cVar2.f2533y = true;
                if (fVar != null) {
                    fVar.b(cVar2, toolbar.f2469r);
                    fVar.b(toolbar.U, toolbar.f2469r);
                } else {
                    cVar2.g(toolbar.f2469r, null);
                    toolbar.U.g(toolbar.f2469r, null);
                    cVar2.h();
                    toolbar.U.h();
                }
                toolbar.f2456a.setPopupTheme(toolbar.f2470s);
                toolbar.f2456a.setPresenter(cVar2);
                toolbar.T = cVar2;
                toolbar.s();
            }
        }
    }

    @Override // androidx.appcompat.widget.c0
    public final void collapseActionView() {
        androidx.appcompat.view.menu.h hVar;
        Toolbar.f fVar = this.f2508a.U;
        if (fVar == null) {
            hVar = null;
        } else {
            hVar = fVar.f2482b;
        }
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean d() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f2508a;
        if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f2456a) != null && actionMenuView.A) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.widget.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        boolean z10;
        boolean z11;
        ActionMenuView actionMenuView = this.f2508a.f2456a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.B;
        if (cVar != null) {
            if (cVar.C == null && !cVar.i()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                z10 = true;
                if (z10) {
                    return false;
                }
                return true;
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean f() {
        boolean z10;
        ActionMenuView actionMenuView = this.f2508a.f2456a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.B;
        if (cVar != null && cVar.b()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean g() {
        boolean z10;
        ActionMenuView actionMenuView = this.f2508a.f2456a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.B;
        if (cVar != null && cVar.l()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.c0
    public final Context getContext() {
        return this.f2508a.getContext();
    }

    @Override // androidx.appcompat.widget.c0
    public final CharSequence getTitle() {
        return this.f2508a.getTitle();
    }

    @Override // androidx.appcompat.widget.c0
    public final void h() {
        c cVar;
        ActionMenuView actionMenuView = this.f2508a.f2456a;
        if (actionMenuView != null && (cVar = actionMenuView.B) != null) {
            cVar.b();
            c.a aVar = cVar.B;
            if (aVar != null && aVar.b()) {
                aVar.f2272j.dismiss();
            }
        }
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean j() {
        Toolbar.f fVar = this.f2508a.U;
        if (fVar != null && fVar.f2482b != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.widget.c0
    public final void k(int i10) {
        View view;
        int i11 = this.f2509b ^ i10;
        this.f2509b = i10;
        if (i11 != 0) {
            int i12 = i11 & 4;
            Toolbar toolbar = this.f2508a;
            if (i12 != 0) {
                if ((i10 & 4) != 0 && (i10 & 4) != 0) {
                    if (TextUtils.isEmpty(this.f2517k)) {
                        toolbar.setNavigationContentDescription(this.f2521o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f2517k);
                    }
                }
                if ((this.f2509b & 4) != 0) {
                    Drawable drawable = this.f2514g;
                    if (drawable == null) {
                        drawable = this.f2522p;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i11 & 3) != 0) {
                t();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    toolbar.setTitle(this.f2515i);
                    toolbar.setSubtitle(this.f2516j);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) != 0 && (view = this.f2511d) != null) {
                if ((i10 & 16) != 0) {
                    toolbar.addView(view);
                } else {
                    toolbar.removeView(view);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.c0
    public final void l() {
        s0 s0Var = this.f2510c;
        if (s0Var != null) {
            ViewParent parent = s0Var.getParent();
            Toolbar toolbar = this.f2508a;
            if (parent == toolbar) {
                toolbar.removeView(this.f2510c);
            }
        }
        this.f2510c = null;
    }

    @Override // androidx.appcompat.widget.c0
    public final void m(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = j.a.a(getContext(), i10);
        } else {
            drawable = null;
        }
        this.f2513f = drawable;
        t();
    }

    @Override // androidx.appcompat.widget.c0
    public final v0.p0 o(int i10, long j10) {
        float f10;
        v0.p0 a10 = v0.e0.a(this.f2508a);
        if (i10 == 0) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        a10.a(f10);
        a10.c(j10);
        a10.d(new a(i10));
        return a10;
    }

    @Override // androidx.appcompat.widget.c0
    public final int p() {
        return this.f2509b;
    }

    @Override // androidx.appcompat.widget.c0
    public final void q() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.c0
    public final void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.c0
    public final void s(boolean z10) {
        this.f2508a.setCollapsible(z10);
    }

    @Override // androidx.appcompat.widget.c0
    public final void setIcon(int i10) {
        setIcon(i10 != 0 ? j.a.a(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.c0
    public final void setTitle(CharSequence charSequence) {
        this.h = true;
        this.f2515i = charSequence;
        if ((this.f2509b & 8) != 0) {
            Toolbar toolbar = this.f2508a;
            toolbar.setTitle(charSequence);
            if (this.h) {
                v0.e0.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // androidx.appcompat.widget.c0
    public final void setVisibility(int i10) {
        this.f2508a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.c0
    public final void setWindowCallback(Window.Callback callback) {
        this.f2518l = callback;
    }

    @Override // androidx.appcompat.widget.c0
    public final void setWindowTitle(CharSequence charSequence) {
        if (!this.h) {
            this.f2515i = charSequence;
            if ((this.f2509b & 8) != 0) {
                Toolbar toolbar = this.f2508a;
                toolbar.setTitle(charSequence);
                if (this.h) {
                    v0.e0.n(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public final void t() {
        Drawable drawable;
        int i10 = this.f2509b;
        if ((i10 & 2) != 0) {
            if ((i10 & 1) != 0) {
                drawable = this.f2513f;
                if (drawable == null) {
                    drawable = this.f2512e;
                }
            } else {
                drawable = this.f2512e;
            }
        } else {
            drawable = null;
        }
        this.f2508a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.c0
    public final void setIcon(Drawable drawable) {
        this.f2512e = drawable;
        t();
    }

    @Override // androidx.appcompat.widget.c0
    public final void i() {
    }

    @Override // androidx.appcompat.widget.c0
    public final void n() {
    }
}
