package v0;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;

/* compiled from: WindowInsetsControllerCompat.java */
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final e f32947a;

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    public static class a extends e {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final Window f32948a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public final View f32949b;

        public a(@NonNull Window window, @NonNull View view) {
            this.f32948a = window;
            this.f32949b = view;
        }

        @Override // v0.x0.e
        public final void d() {
            for (int i10 = 1; i10 <= 256; i10 <<= 1) {
                if ((8 & i10) != 0) {
                    Window window = this.f32948a;
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 8) {
                                View view = this.f32949b;
                                if (!view.isInEditMode() && !view.onCheckIsTextEditor()) {
                                    view = window.getCurrentFocus();
                                } else {
                                    view.requestFocus();
                                }
                                if (view == null) {
                                    view = window.findViewById(R.id.content);
                                }
                                if (view != null && view.hasWindowFocus()) {
                                    view.post(new w0(view, 0));
                                }
                            }
                        } else {
                            e(2);
                        }
                    } else {
                        e(4);
                        window.clearFlags(1024);
                    }
                }
            }
        }

        public final void e(int i10) {
            View decorView = this.f32948a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    public static class b extends a {
        public b(@NonNull Window window, View view) {
            super(window, view);
        }

        @Override // v0.x0.e
        public final boolean a() {
            if ((this.f32948a.getDecorView().getSystemUiVisibility() & 8192) != 0) {
                return true;
            }
            return false;
        }

        @Override // v0.x0.e
        public final void c(boolean z10) {
            if (z10) {
                Window window = this.f32948a;
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
                return;
            }
            e(8192);
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    public static class c extends b {
        public c(@NonNull Window window, View view) {
            super(window, view);
        }

        @Override // v0.x0.e
        public final void b(boolean z10) {
            if (z10) {
                Window window = this.f32948a;
                window.clearFlags(134217728);
                window.addFlags(Integer.MIN_VALUE);
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(16 | decorView.getSystemUiVisibility());
                return;
            }
            e(16);
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    public static class e {
        public boolean a() {
            throw null;
        }

        public void b(boolean z10) {
            throw null;
        }

        public void c(boolean z10) {
            throw null;
        }

        public void d() {
            throw null;
        }
    }

    @Deprecated
    public x0(@NonNull WindowInsetsController windowInsetsController) {
        this.f32947a = new d(windowInsetsController);
    }

    public final void a(boolean z10) {
        this.f32947a.c(z10);
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        public final WindowInsetsController f32950a;

        /* renamed from: b, reason: collision with root package name */
        public final Window f32951b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public d(@NonNull Window window) {
            this(r0);
            WindowInsetsController insetsController;
            insetsController = window.getInsetsController();
            this.f32951b = window;
        }

        @Override // v0.x0.e
        public final boolean a() {
            int systemBarsAppearance;
            systemBarsAppearance = this.f32950a.getSystemBarsAppearance();
            if ((systemBarsAppearance & 8) != 0) {
                return true;
            }
            return false;
        }

        @Override // v0.x0.e
        public final void b(boolean z10) {
            WindowInsetsController windowInsetsController = this.f32950a;
            Window window = this.f32951b;
            if (z10) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                }
                windowInsetsController.setSystemBarsAppearance(16, 16);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }

        @Override // v0.x0.e
        public final void c(boolean z10) {
            WindowInsetsController windowInsetsController = this.f32950a;
            Window window = this.f32951b;
            if (z10) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                }
                windowInsetsController.setSystemBarsAppearance(8, 8);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }

        @Override // v0.x0.e
        public final void d() {
            Window window = this.f32951b;
            if (window != null && Build.VERSION.SDK_INT < 32) {
                ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
            }
            this.f32950a.show(8);
        }

        public d(@NonNull WindowInsetsController windowInsetsController) {
            new w.h();
            this.f32950a = windowInsetsController;
        }
    }

    public x0(@NonNull Window window, @NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f32947a = new d(window);
        } else {
            this.f32947a = new c(window, view);
        }
    }
}
