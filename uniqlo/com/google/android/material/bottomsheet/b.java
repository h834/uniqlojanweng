package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import ed.g;
import i.n;
import java.util.WeakHashMap;
import jc.e;
import jc.f;
import v0.e0;
import v0.p0;
import v0.t0;
import v0.v0;
import v0.x0;
import yc.d;

/* compiled from: BottomSheetDialog.java */
/* loaded from: classes2.dex */
public final class b extends n {

    /* renamed from: f, reason: collision with root package name */
    public BottomSheetBehavior<FrameLayout> f9075f;

    /* renamed from: i, reason: collision with root package name */
    public FrameLayout f9076i;

    /* renamed from: p, reason: collision with root package name */
    public CoordinatorLayout f9077p;

    /* renamed from: q, reason: collision with root package name */
    public FrameLayout f9078q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9079r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9080s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9081t;
    public C0116b u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f9082v;

    /* renamed from: w, reason: collision with root package name */
    public d f9083w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final a f9084x;

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0116b extends BottomSheetBehavior.d {

        /* renamed from: a, reason: collision with root package name */
        public final Boolean f9086a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public final v0 f9087b;

        /* renamed from: c, reason: collision with root package name */
        public Window f9088c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f9089d;

        public C0116b(FrameLayout frameLayout, v0 v0Var) {
            ColorStateList g4;
            Integer num;
            this.f9087b = v0Var;
            g gVar = BottomSheetBehavior.D(frameLayout).f9050q;
            if (gVar != null) {
                g4 = gVar.f12790a.f12810c;
            } else {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                g4 = e0.i.g(frameLayout);
            }
            if (g4 != null) {
                this.f9086a = Boolean.valueOf(rc.a.c(g4.getDefaultColor()));
                return;
            }
            ColorStateList a10 = tc.a.a(frameLayout.getBackground());
            if (a10 != null) {
                num = Integer.valueOf(a10.getDefaultColor());
            } else {
                num = null;
            }
            if (num != null) {
                this.f9086a = Boolean.valueOf(rc.a.c(num.intValue()));
            } else {
                this.f9086a = null;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void a(@NonNull View view) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NonNull View view, float f10) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void c(@NonNull View view, int i10) {
            d(view);
        }

        public final void d(View view) {
            boolean booleanValue;
            int top = view.getTop();
            v0 v0Var = this.f9087b;
            if (top < v0Var.e()) {
                Window window = this.f9088c;
                if (window != null) {
                    Boolean bool = this.f9086a;
                    if (bool == null) {
                        booleanValue = this.f9089d;
                    } else {
                        booleanValue = bool.booleanValue();
                    }
                    new x0(window, window.getDecorView()).a(booleanValue);
                }
                view.setPadding(view.getPaddingLeft(), v0Var.e() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.f9088c;
                if (window2 != null) {
                    new x0(window2, window2.getDecorView()).a(this.f9089d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        public final void e(Window window) {
            if (this.f9088c == window) {
                return;
            }
            this.f9088c = window;
            if (window != null) {
                this.f9089d = new x0(window, window.getDecorView()).f32947a.a();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(@NonNull Context context, int i10) {
        super(context, i10);
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true)) {
                i10 = typedValue.resourceId;
            } else {
                i10 = 2132017934;
            }
        }
        this.f9079r = true;
        this.f9080s = true;
        this.f9084x = new a();
        c().w(1);
        this.f9082v = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        f();
        super.cancel();
    }

    public final void e() {
        if (this.f9076i == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f9076i = frameLayout;
            this.f9077p = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f9076i.findViewById(R.id.design_bottom_sheet);
            this.f9078q = frameLayout2;
            BottomSheetBehavior<FrameLayout> D = BottomSheetBehavior.D(frameLayout2);
            this.f9075f = D;
            D.x(this.f9084x);
            this.f9075f.I(this.f9079r);
            this.f9083w = new d(this.f9075f, this.f9078q);
        }
    }

    @NonNull
    public final BottomSheetBehavior<FrameLayout> f() {
        if (this.f9075f == null) {
            e();
        }
        return this.f9075f;
    }

    public final FrameLayout g(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f9076i.findViewById(R.id.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f9082v) {
            FrameLayout frameLayout = this.f9078q;
            com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(this);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.i.u(frameLayout, aVar);
        }
        this.f9078q.removeAllViews();
        if (layoutParams == null) {
            this.f9078q.addView(view);
        } else {
            this.f9078q.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new jc.d(this));
        e0.m(this.f9078q, new e(this));
        this.f9078q.setOnTouchListener(new f());
        return this.f9076i;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        boolean z10;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (this.f9082v && Color.alpha(window.getNavigationBarColor()) < 255) {
                z10 = true;
            } else {
                z10 = false;
            }
            FrameLayout frameLayout = this.f9076i;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f9077p;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            t0.a(window, !z10);
            C0116b c0116b = this.u;
            if (c0116b != null) {
                c0116b.e(window);
            }
        }
        d dVar = this.f9083w;
        if (dVar != null) {
            boolean z11 = this.f9079r;
            View view = dVar.f37493c;
            d.a aVar = dVar.f37491a;
            if (z11) {
                if (aVar != null) {
                    aVar.b(dVar.f37492b, view, false);
                }
            } else if (aVar != null) {
                aVar.c(view);
            }
        }
    }

    @Override // i.n, androidx.activity.m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        d.a aVar;
        C0116b c0116b = this.u;
        if (c0116b != null) {
            c0116b.e(null);
        }
        d dVar = this.f9083w;
        if (dVar != null && (aVar = dVar.f37491a) != null) {
            aVar.c(dVar.f37493c);
        }
    }

    @Override // androidx.activity.m, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f9075f;
        if (bottomSheetBehavior != null && bottomSheetBehavior.T == 5) {
            bottomSheetBehavior.K(4);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z10) {
        d dVar;
        super.setCancelable(z10);
        if (this.f9079r != z10) {
            this.f9079r = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f9075f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.I(z10);
            }
            if (getWindow() != null && (dVar = this.f9083w) != null) {
                boolean z11 = this.f9079r;
                View view = dVar.f37493c;
                d.a aVar = dVar.f37491a;
                if (z11) {
                    if (aVar != null) {
                        aVar.b(dVar.f37492b, view, false);
                    }
                } else if (aVar != null) {
                    aVar.c(view);
                }
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f9079r) {
            this.f9079r = true;
        }
        this.f9080s = z10;
        this.f9081t = true;
    }

    @Override // i.n, androidx.activity.m, android.app.Dialog
    public final void setContentView(int i10) {
        super.setContentView(g(null, i10, null));
    }

    @Override // i.n, androidx.activity.m, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(g(view, 0, null));
    }

    @Override // i.n, androidx.activity.m, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(g(view, 0, layoutParams));
    }

    /* compiled from: BottomSheetDialog.java */
    /* loaded from: classes2.dex */
    public class a extends BottomSheetBehavior.d {
        public a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void c(@NonNull View view, int i10) {
            if (i10 == 5) {
                b.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NonNull View view, float f10) {
        }
    }
}
