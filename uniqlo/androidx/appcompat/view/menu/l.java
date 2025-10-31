package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.i0;
import androidx.appcompat.widget.o0;
import androidx.appcompat.widget.p;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: StandardMenuPopup.java */
/* loaded from: classes.dex */
public final class l extends n.d implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public int A;
    public boolean C;

    /* renamed from: b, reason: collision with root package name */
    public final Context f2276b;

    /* renamed from: c, reason: collision with root package name */
    public final f f2277c;

    /* renamed from: d, reason: collision with root package name */
    public final e f2278d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2279e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2280f;

    /* renamed from: i, reason: collision with root package name */
    public final int f2281i;

    /* renamed from: p, reason: collision with root package name */
    public final int f2282p;

    /* renamed from: q, reason: collision with root package name */
    public final o0 f2283q;

    /* renamed from: t, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2286t;
    public View u;

    /* renamed from: v, reason: collision with root package name */
    public View f2287v;

    /* renamed from: w, reason: collision with root package name */
    public j.a f2288w;

    /* renamed from: x, reason: collision with root package name */
    public ViewTreeObserver f2289x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2290y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2291z;

    /* renamed from: r, reason: collision with root package name */
    public final a f2284r = new a();

    /* renamed from: s, reason: collision with root package name */
    public final b f2285s = new b();
    public int B = 0;

    /* compiled from: StandardMenuPopup.java */
    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            l lVar = l.this;
            if (lVar.a() && !lVar.f2283q.G) {
                View view = lVar.f2287v;
                if (view != null && view.isShown()) {
                    lVar.f2283q.b();
                } else {
                    lVar.dismiss();
                }
            }
        }
    }

    public l(int i10, int i11, Context context, View view, f fVar, boolean z10) {
        this.f2276b = context;
        this.f2277c = fVar;
        this.f2279e = z10;
        this.f2278d = new e(fVar, LayoutInflater.from(context), z10, R.layout.abc_popup_menu_item_layout);
        this.f2281i = i10;
        this.f2282p = i11;
        Resources resources = context.getResources();
        this.f2280f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.u = view;
        this.f2283q = new o0(context, i10, i11);
        fVar.b(this, context);
    }

    @Override // n.f
    public final boolean a() {
        if (!this.f2290y && this.f2283q.a()) {
            return true;
        }
        return false;
    }

    @Override // n.f
    public final void b() {
        View view;
        boolean z10;
        Rect rect;
        boolean z11 = true;
        if (!a()) {
            if (!this.f2290y && (view = this.u) != null) {
                this.f2287v = view;
                o0 o0Var = this.f2283q;
                o0Var.H.setOnDismissListener(this);
                o0Var.f2649x = this;
                o0Var.G = true;
                p pVar = o0Var.H;
                pVar.setFocusable(true);
                View view2 = this.f2287v;
                if (this.f2289x == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.f2289x = viewTreeObserver;
                if (z10) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f2284r);
                }
                view2.addOnAttachStateChangeListener(this.f2285s);
                o0Var.f2648w = view2;
                o0Var.f2646t = this.B;
                boolean z12 = this.f2291z;
                Context context = this.f2276b;
                e eVar = this.f2278d;
                if (!z12) {
                    this.A = n.d.m(eVar, context, this.f2280f);
                    this.f2291z = true;
                }
                o0Var.r(this.A);
                pVar.setInputMethodMode(2);
                Rect rect2 = this.f23814a;
                if (rect2 != null) {
                    rect = new Rect(rect2);
                } else {
                    rect = null;
                }
                o0Var.F = rect;
                o0Var.b();
                i0 i0Var = o0Var.f2637c;
                i0Var.setOnKeyListener(this);
                if (this.C) {
                    f fVar = this.f2277c;
                    if (fVar.f2225m != null) {
                        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) i0Var, false);
                        TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                        if (textView != null) {
                            textView.setText(fVar.f2225m);
                        }
                        frameLayout.setEnabled(false);
                        i0Var.addHeaderView(frameLayout, null, false);
                    }
                }
                o0Var.p(eVar);
                o0Var.b();
            } else {
                z11 = false;
            }
        }
        if (z11) {
        } else {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(f fVar, boolean z10) {
        if (fVar != this.f2277c) {
            return;
        }
        dismiss();
        j.a aVar = this.f2288w;
        if (aVar != null) {
            aVar.c(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // n.f
    public final void dismiss() {
        if (a()) {
            this.f2283q.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(j.a aVar) {
        this.f2288w = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h() {
        this.f2291z = false;
        e eVar = this.f2278d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // n.f
    public final i0 i() {
        return this.f2283q.f2637c;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    @Override // androidx.appcompat.view.menu.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(m mVar) {
        boolean z10;
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f2281i, this.f2282p, this.f2276b, this.f2287v, mVar, this.f2279e);
            j.a aVar = this.f2288w;
            iVar.f2271i = aVar;
            n.d dVar = iVar.f2272j;
            if (dVar != null) {
                dVar.e(aVar);
            }
            boolean u = n.d.u(mVar);
            iVar.h = u;
            n.d dVar2 = iVar.f2272j;
            if (dVar2 != null) {
                dVar2.o(u);
            }
            iVar.f2273k = this.f2286t;
            this.f2286t = null;
            this.f2277c.c(false);
            o0 o0Var = this.f2283q;
            int i10 = o0Var.f2640f;
            int o10 = o0Var.o();
            int i11 = this.B;
            View view = this.u;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if ((Gravity.getAbsoluteGravity(i11, e0.e.d(view)) & 7) == 5) {
                i10 += this.u.getWidth();
            }
            if (!iVar.b()) {
                if (iVar.f2269f == null) {
                    z10 = false;
                    if (z10) {
                        j.a aVar2 = this.f2288w;
                        if (aVar2 != null) {
                            aVar2.d(mVar);
                        }
                        return true;
                    }
                } else {
                    iVar.d(i10, o10, true, true);
                }
            }
            z10 = true;
            if (z10) {
            }
        }
        return false;
    }

    @Override // n.d
    public final void n(View view) {
        this.u = view;
    }

    @Override // n.d
    public final void o(boolean z10) {
        this.f2278d.f2209c = z10;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f2290y = true;
        this.f2277c.c(true);
        ViewTreeObserver viewTreeObserver = this.f2289x;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2289x = this.f2287v.getViewTreeObserver();
            }
            this.f2289x.removeGlobalOnLayoutListener(this.f2284r);
            this.f2289x = null;
        }
        this.f2287v.removeOnAttachStateChangeListener(this.f2285s);
        PopupWindow.OnDismissListener onDismissListener = this.f2286t;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i10 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // n.d
    public final void p(int i10) {
        this.B = i10;
    }

    @Override // n.d
    public final void q(int i10) {
        this.f2283q.f2640f = i10;
    }

    @Override // n.d
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f2286t = onDismissListener;
    }

    @Override // n.d
    public final void s(boolean z10) {
        this.C = z10;
    }

    @Override // n.d
    public final void t(int i10) {
        this.f2283q.l(i10);
    }

    /* compiled from: StandardMenuPopup.java */
    /* loaded from: classes.dex */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l lVar = l.this;
            ViewTreeObserver viewTreeObserver = lVar.f2289x;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    lVar.f2289x = view.getViewTreeObserver();
                }
                lVar.f2289x.removeGlobalOnLayoutListener(lVar.f2284r);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }

    @Override // n.d
    public final void l(f fVar) {
    }
}
