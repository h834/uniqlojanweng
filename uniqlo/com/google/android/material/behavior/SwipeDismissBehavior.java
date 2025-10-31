package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.f;
import com.google.android.material.snackbar.h;
import g1.c;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w0.f;

/* loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    public g1.c f8993a;

    /* renamed from: b, reason: collision with root package name */
    public b f8994b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8995c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8996d;

    /* renamed from: e, reason: collision with root package name */
    public int f8997e = 2;

    /* renamed from: f, reason: collision with root package name */
    public final float f8998f = 0.5f;

    /* renamed from: i, reason: collision with root package name */
    public float f8999i = 0.0f;

    /* renamed from: p, reason: collision with root package name */
    public float f9000p = 0.5f;

    /* renamed from: q, reason: collision with root package name */
    public final a f9001q = new a();

    /* loaded from: classes2.dex */
    public class a extends c.AbstractC0193c {

        /* renamed from: a, reason: collision with root package name */
        public int f9002a;

        /* renamed from: b, reason: collision with root package name */
        public int f9003b = -1;

        public a() {
        }

        @Override // g1.c.AbstractC0193c
        public final int a(@NonNull View view, int i10) {
            boolean z10;
            int width;
            int width2;
            int width3;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.e.d(view) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i11 = SwipeDismissBehavior.this.f8997e;
            if (i11 == 0) {
                if (z10) {
                    width = this.f9002a - view.getWidth();
                    width2 = this.f9002a;
                } else {
                    width = this.f9002a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i11 == 1) {
                if (z10) {
                    width = this.f9002a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                } else {
                    width = this.f9002a - view.getWidth();
                    width2 = this.f9002a;
                }
            } else {
                width = this.f9002a - view.getWidth();
                width2 = view.getWidth() + this.f9002a;
            }
            return Math.min(Math.max(width, i10), width2);
        }

        @Override // g1.c.AbstractC0193c
        public final int b(@NonNull View view, int i10) {
            return view.getTop();
        }

        @Override // g1.c.AbstractC0193c
        public final int c(@NonNull View view) {
            return view.getWidth();
        }

        @Override // g1.c.AbstractC0193c
        public final void e(@NonNull View view, int i10) {
            this.f9003b = i10;
            this.f9002a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
                swipeDismissBehavior.f8996d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                swipeDismissBehavior.f8996d = false;
            }
        }

        @Override // g1.c.AbstractC0193c
        public final void f(int i10) {
            b bVar = SwipeDismissBehavior.this.f8994b;
            if (bVar != null) {
                BaseTransientBottomBar baseTransientBottomBar = ((f) bVar).f9479a;
                if (i10 != 0) {
                    if (i10 == 1 || i10 == 2) {
                        h b9 = h.b();
                        BaseTransientBottomBar.c cVar = baseTransientBottomBar.u;
                        synchronized (b9.f9482a) {
                            if (b9.c(cVar)) {
                                h.c cVar2 = b9.f9484c;
                                if (!cVar2.f9489c) {
                                    cVar2.f9489c = true;
                                    b9.f9483b.removeCallbacksAndMessages(cVar2);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                h b10 = h.b();
                BaseTransientBottomBar.c cVar3 = baseTransientBottomBar.u;
                synchronized (b10.f9482a) {
                    if (b10.c(cVar3)) {
                        h.c cVar4 = b10.f9484c;
                        if (cVar4.f9489c) {
                            cVar4.f9489c = false;
                            b10.d(cVar4);
                        }
                    }
                }
            }
        }

        @Override // g1.c.AbstractC0193c
        public final void g(@NonNull View view, int i10, int i11) {
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f10 = width * swipeDismissBehavior.f8999i;
            float width2 = view.getWidth() * swipeDismissBehavior.f9000p;
            float abs = Math.abs(i10 - this.f9002a);
            if (abs <= f10) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((abs - f10) / (width2 - f10))), 1.0f));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x0050, code lost:
        
            if (java.lang.Math.abs(r9.getLeft() - r8.f9002a) >= java.lang.Math.round(r9.getWidth() * r3.f8998f)) goto L27;
         */
        @Override // g1.c.AbstractC0193c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(@NonNull View view, float f10, float f11) {
            boolean z10;
            int i10;
            b bVar;
            boolean z11;
            this.f9003b = -1;
            int width = view.getWidth();
            boolean z12 = true;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            if (f10 != 0.0f) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.e.d(view) == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                int i11 = swipeDismissBehavior.f8997e;
                if (i11 != 2) {
                    z10 = i11 == 0 ? false : false;
                }
                z10 = true;
            }
            if (z10) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i12 = this.f9002a;
                    if (left >= i12) {
                        i10 = i12 + width;
                    }
                }
                i10 = this.f9002a - width;
            } else {
                i10 = this.f9002a;
                z12 = false;
            }
            if (swipeDismissBehavior.f8993a.q(i10, view.getTop())) {
                c cVar = new c(view, z12);
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                e0.d.m(view, cVar);
            } else if (z12 && (bVar = swipeDismissBehavior.f8994b) != null) {
                ((f) bVar).a(view);
            }
        }

        @Override // g1.c.AbstractC0193c
        public final boolean i(View view, int i10) {
            int i11 = this.f9003b;
            if ((i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.x(view)) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final View f9005a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f9006b;

        public c(View view, boolean z10) {
            this.f9005a = view;
            this.f9006b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            g1.c cVar = swipeDismissBehavior.f8993a;
            View view = this.f9005a;
            if (cVar != null && cVar.g()) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.m(view, this);
            } else if (this.f9006b && (bVar = swipeDismissBehavior.f8994b) != null) {
                ((f) bVar).a(view);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
        boolean z10 = this.f8995c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.f8995c = false;
            }
        } else {
            z10 = coordinatorLayout.p(v4, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f8995c = z10;
        }
        if (!z10) {
            return false;
        }
        if (this.f8993a == null) {
            this.f8993a = new g1.c(coordinatorLayout.getContext(), coordinatorLayout, this.f9001q);
        }
        if (!this.f8996d && this.f8993a.r(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, int i10) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.c(v4) == 0) {
            e0.d.s(v4, 1);
            e0.j(v4, 1048576);
            e0.g(v4, 0);
            if (x(v4)) {
                e0.k(v4, f.a.f33716j, new com.google.android.material.behavior.a(this));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
        if (this.f8993a != null) {
            if (!this.f8996d || motionEvent.getActionMasked() != 3) {
                this.f8993a.k(motionEvent);
                return true;
            }
            return true;
        }
        return false;
    }

    public boolean x(@NonNull View view) {
        return true;
    }
}
