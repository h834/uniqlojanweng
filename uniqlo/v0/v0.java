package v0;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;
import v0.d;
import v0.e0;

/* compiled from: WindowInsetsCompat.java */
/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public static final v0 f32912b;

    /* renamed from: a, reason: collision with root package name */
    public final k f32913a;

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final Field f32914a;

        /* renamed from: b, reason: collision with root package name */
        public static final Field f32915b;

        /* renamed from: c, reason: collision with root package name */
        public static final Field f32916c;

        /* renamed from: d, reason: collision with root package name */
        public static final boolean f32917d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f32914a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f32915b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f32916c = declaredField3;
                declaredField3.setAccessible(true);
                f32917d = true;
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class d extends c {
        public d() {
        }

        @Override // v0.v0.e
        public void c(int i10, @NonNull m0.b bVar) {
            this.f32923c.setInsets(m.a(i10), bVar.d());
        }

        public d(@NonNull v0 v0Var) {
            super(v0Var);
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final v0 f32924a;

        /* renamed from: b, reason: collision with root package name */
        public m0.b[] f32925b;

        public e() {
            this(new v0());
        }

        public final void a() {
            m0.b[] bVarArr = this.f32925b;
            if (bVarArr != null) {
                m0.b bVar = bVarArr[l.a(1)];
                m0.b bVar2 = this.f32925b[l.a(2)];
                v0 v0Var = this.f32924a;
                if (bVar2 == null) {
                    bVar2 = v0Var.a(2);
                }
                if (bVar == null) {
                    bVar = v0Var.a(1);
                }
                g(m0.b.a(bVar, bVar2));
                m0.b bVar3 = this.f32925b[l.a(16)];
                if (bVar3 != null) {
                    f(bVar3);
                }
                m0.b bVar4 = this.f32925b[l.a(32)];
                if (bVar4 != null) {
                    d(bVar4);
                }
                m0.b bVar5 = this.f32925b[l.a(64)];
                if (bVar5 != null) {
                    h(bVar5);
                }
            }
        }

        @NonNull
        public v0 b() {
            throw null;
        }

        public void c(int i10, @NonNull m0.b bVar) {
            if (this.f32925b == null) {
                this.f32925b = new m0.b[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f32925b[l.a(i11)] = bVar;
                }
            }
        }

        public void e(@NonNull m0.b bVar) {
            throw null;
        }

        public void g(@NonNull m0.b bVar) {
            throw null;
        }

        public e(@NonNull v0 v0Var) {
            this.f32924a = v0Var;
        }

        public void d(@NonNull m0.b bVar) {
        }

        public void f(@NonNull m0.b bVar) {
        }

        public void h(@NonNull m0.b bVar) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class f extends k {
        public static boolean h = false;

        /* renamed from: i, reason: collision with root package name */
        public static Method f32926i;

        /* renamed from: j, reason: collision with root package name */
        public static Class<?> f32927j;

        /* renamed from: k, reason: collision with root package name */
        public static Field f32928k;

        /* renamed from: l, reason: collision with root package name */
        public static Field f32929l;

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public final WindowInsets f32930c;

        /* renamed from: d, reason: collision with root package name */
        public m0.b[] f32931d;

        /* renamed from: e, reason: collision with root package name */
        public m0.b f32932e;

        /* renamed from: f, reason: collision with root package name */
        public v0 f32933f;

        /* renamed from: g, reason: collision with root package name */
        public m0.b f32934g;

        public f(@NonNull v0 v0Var, @NonNull WindowInsets windowInsets) {
            super(v0Var);
            this.f32932e = null;
            this.f32930c = windowInsets;
        }

        @NonNull
        private m0.b r(int i10, boolean z10) {
            m0.b bVar = m0.b.f23013e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    bVar = m0.b.a(bVar, s(i11, z10));
                }
            }
            return bVar;
        }

        private m0.b t() {
            v0 v0Var = this.f32933f;
            if (v0Var != null) {
                return v0Var.f32913a.h();
            }
            return m0.b.f23013e;
        }

        private m0.b u(@NonNull View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!h) {
                    v();
                }
                Method method = f32926i;
                if (method != null && f32927j != null && f32928k != null) {
                    try {
                        Object invoke = method.invoke(view, new Object[0]);
                        if (invoke == null) {
                            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                            return null;
                        }
                        Rect rect = (Rect) f32928k.get(f32929l.get(invoke));
                        if (rect == null) {
                            return null;
                        }
                        return m0.b.b(rect.left, rect.top, rect.right, rect.bottom);
                    } catch (ReflectiveOperationException e10) {
                        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                    }
                }
                return null;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        private static void v() {
            try {
                f32926i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f32927j = cls;
                f32928k = cls.getDeclaredField("mVisibleInsets");
                f32929l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f32928k.setAccessible(true);
                f32929l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            h = true;
        }

        @Override // v0.v0.k
        public void d(@NonNull View view) {
            m0.b u = u(view);
            if (u == null) {
                u = m0.b.f23013e;
            }
            w(u);
        }

        @Override // v0.v0.k
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f32934g, ((f) obj).f32934g);
        }

        @Override // v0.v0.k
        @NonNull
        public m0.b f(int i10) {
            return r(i10, false);
        }

        @Override // v0.v0.k
        @NonNull
        public final m0.b j() {
            if (this.f32932e == null) {
                WindowInsets windowInsets = this.f32930c;
                this.f32932e = m0.b.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.f32932e;
        }

        @Override // v0.v0.k
        @NonNull
        public v0 l(int i10, int i11, int i12, int i13) {
            e bVar;
            v0 i14 = v0.i(null, this.f32930c);
            int i15 = Build.VERSION.SDK_INT;
            if (i15 >= 30) {
                bVar = new d(i14);
            } else if (i15 >= 29) {
                bVar = new c(i14);
            } else {
                bVar = new b(i14);
            }
            bVar.g(v0.f(j(), i10, i11, i12, i13));
            bVar.e(v0.f(h(), i10, i11, i12, i13));
            return bVar.b();
        }

        @Override // v0.v0.k
        public boolean n() {
            return this.f32930c.isRound();
        }

        @Override // v0.v0.k
        public void o(m0.b[] bVarArr) {
            this.f32931d = bVarArr;
        }

        @Override // v0.v0.k
        public void p(v0 v0Var) {
            this.f32933f = v0Var;
        }

        @NonNull
        public m0.b s(int i10, boolean z10) {
            int i11;
            v0.d e10;
            if (i10 != 1) {
                m0.b bVar = null;
                if (i10 != 2) {
                    m0.b bVar2 = m0.b.f23013e;
                    if (i10 != 8) {
                        if (i10 != 16) {
                            if (i10 != 32) {
                                if (i10 != 64) {
                                    if (i10 != 128) {
                                        return bVar2;
                                    }
                                    v0 v0Var = this.f32933f;
                                    if (v0Var != null) {
                                        e10 = v0Var.f32913a.e();
                                    } else {
                                        e10 = e();
                                    }
                                    if (e10 != null) {
                                        DisplayCutout displayCutout = e10.f32845a;
                                        return m0.b.b(d.a.d(displayCutout), d.a.f(displayCutout), d.a.e(displayCutout), d.a.c(displayCutout));
                                    }
                                    return bVar2;
                                }
                                return k();
                            }
                            return g();
                        }
                        return i();
                    }
                    m0.b[] bVarArr = this.f32931d;
                    if (bVarArr != null) {
                        bVar = bVarArr[l.a(8)];
                    }
                    if (bVar != null) {
                        return bVar;
                    }
                    m0.b j10 = j();
                    m0.b t7 = t();
                    int i12 = j10.f23017d;
                    if (i12 > t7.f23017d) {
                        return m0.b.b(0, 0, 0, i12);
                    }
                    m0.b bVar3 = this.f32934g;
                    if (bVar3 != null && !bVar3.equals(bVar2) && (i11 = this.f32934g.f23017d) > t7.f23017d) {
                        return m0.b.b(0, 0, 0, i11);
                    }
                    return bVar2;
                }
                if (z10) {
                    m0.b t10 = t();
                    m0.b h10 = h();
                    return m0.b.b(Math.max(t10.f23014a, h10.f23014a), 0, Math.max(t10.f23016c, h10.f23016c), Math.max(t10.f23017d, h10.f23017d));
                }
                m0.b j11 = j();
                v0 v0Var2 = this.f32933f;
                if (v0Var2 != null) {
                    bVar = v0Var2.f32913a.h();
                }
                int i13 = j11.f23017d;
                if (bVar != null) {
                    i13 = Math.min(i13, bVar.f23017d);
                }
                return m0.b.b(j11.f23014a, 0, j11.f23016c, i13);
            }
            if (z10) {
                return m0.b.b(0, Math.max(t().f23015b, j().f23015b), 0, 0);
            }
            return m0.b.b(0, j().f23015b, 0, 0);
        }

        public void w(@NonNull m0.b bVar) {
            this.f32934g = bVar;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class g extends f {

        /* renamed from: m, reason: collision with root package name */
        public m0.b f32935m;

        public g(@NonNull v0 v0Var, @NonNull WindowInsets windowInsets) {
            super(v0Var, windowInsets);
            this.f32935m = null;
        }

        @Override // v0.v0.k
        @NonNull
        public v0 b() {
            return v0.i(null, this.f32930c.consumeStableInsets());
        }

        @Override // v0.v0.k
        @NonNull
        public v0 c() {
            return v0.i(null, this.f32930c.consumeSystemWindowInsets());
        }

        @Override // v0.v0.k
        @NonNull
        public final m0.b h() {
            if (this.f32935m == null) {
                WindowInsets windowInsets = this.f32930c;
                this.f32935m = m0.b.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.f32935m;
        }

        @Override // v0.v0.k
        public boolean m() {
            return this.f32930c.isConsumed();
        }

        @Override // v0.v0.k
        public void q(m0.b bVar) {
            this.f32935m = bVar;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class h extends g {
        public h(@NonNull v0 v0Var, @NonNull WindowInsets windowInsets) {
            super(v0Var, windowInsets);
        }

        @Override // v0.v0.k
        @NonNull
        public v0 a() {
            return v0.i(null, this.f32930c.consumeDisplayCutout());
        }

        @Override // v0.v0.k
        public v0.d e() {
            DisplayCutout displayCutout = this.f32930c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new v0.d(displayCutout);
        }

        @Override // v0.v0.f, v0.v0.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (Objects.equals(this.f32930c, hVar.f32930c) && Objects.equals(this.f32934g, hVar.f32934g)) {
                return true;
            }
            return false;
        }

        @Override // v0.v0.k
        public int hashCode() {
            return this.f32930c.hashCode();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static final class l {
        public static int a(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return 1;
                }
                if (i10 == 4) {
                    return 2;
                }
                if (i10 != 8) {
                    if (i10 == 16) {
                        return 4;
                    }
                    if (i10 != 32) {
                        if (i10 != 64) {
                            if (i10 != 128) {
                                if (i10 == 256) {
                                    return 8;
                                }
                                throw new IllegalArgumentException(ag.x.f("type needs to be >= FIRST and <= LAST, type=", i10));
                            }
                            return 7;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 3;
            }
            return 0;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static final class m {
        public static int a(int i10) {
            int statusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= statusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f32912b = j.f32939q;
        } else {
            f32912b = k.f32940b;
        }
    }

    public v0(@NonNull WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f32913a = new j(this, windowInsets);
        } else if (i10 >= 29) {
            this.f32913a = new i(this, windowInsets);
        } else {
            this.f32913a = new h(this, windowInsets);
        }
    }

    public static m0.b f(@NonNull m0.b bVar, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, bVar.f23014a - i10);
        int max2 = Math.max(0, bVar.f23015b - i11);
        int max3 = Math.max(0, bVar.f23016c - i12);
        int max4 = Math.max(0, bVar.f23017d - i13);
        if (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) {
            return bVar;
        }
        return m0.b.b(max, max2, max3, max4);
    }

    @NonNull
    public static v0 i(View view, @NonNull WindowInsets windowInsets) {
        windowInsets.getClass();
        v0 v0Var = new v0(windowInsets);
        if (view != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.g.b(view)) {
                v0 a10 = e0.j.a(view);
                k kVar = v0Var.f32913a;
                kVar.p(a10);
                kVar.d(view.getRootView());
            }
        }
        return v0Var;
    }

    @NonNull
    public final m0.b a(int i10) {
        return this.f32913a.f(i10);
    }

    @Deprecated
    public final int b() {
        return this.f32913a.j().f23017d;
    }

    @Deprecated
    public final int c() {
        return this.f32913a.j().f23014a;
    }

    @Deprecated
    public final int d() {
        return this.f32913a.j().f23016c;
    }

    @Deprecated
    public final int e() {
        return this.f32913a.j().f23015b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        return u0.b.a(this.f32913a, ((v0) obj).f32913a);
    }

    @NonNull
    @Deprecated
    public final v0 g(int i10, int i11, int i12, int i13) {
        e bVar;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 30) {
            bVar = new d(this);
        } else if (i14 >= 29) {
            bVar = new c(this);
        } else {
            bVar = new b(this);
        }
        bVar.g(m0.b.b(i10, i11, i12, i13));
        return bVar.b();
    }

    public final WindowInsets h() {
        k kVar = this.f32913a;
        if (kVar instanceof f) {
            return ((f) kVar).f32930c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.f32913a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class b extends e {

        /* renamed from: e, reason: collision with root package name */
        public static Field f32918e = null;

        /* renamed from: f, reason: collision with root package name */
        public static boolean f32919f = false;

        /* renamed from: g, reason: collision with root package name */
        public static Constructor<WindowInsets> f32920g = null;
        public static boolean h = false;

        /* renamed from: c, reason: collision with root package name */
        public WindowInsets f32921c;

        /* renamed from: d, reason: collision with root package name */
        public m0.b f32922d;

        public b() {
            this.f32921c = i();
        }

        private static WindowInsets i() {
            if (!f32919f) {
                try {
                    f32918e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f32919f = true;
            }
            Field field = f32918e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!h) {
                try {
                    f32920g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                h = true;
            }
            Constructor<WindowInsets> constructor = f32920g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // v0.v0.e
        @NonNull
        public v0 b() {
            a();
            v0 i10 = v0.i(null, this.f32921c);
            m0.b[] bVarArr = this.f32925b;
            k kVar = i10.f32913a;
            kVar.o(bVarArr);
            kVar.q(this.f32922d);
            return i10;
        }

        @Override // v0.v0.e
        public void e(m0.b bVar) {
            this.f32922d = bVar;
        }

        @Override // v0.v0.e
        public void g(@NonNull m0.b bVar) {
            WindowInsets windowInsets = this.f32921c;
            if (windowInsets != null) {
                this.f32921c = windowInsets.replaceSystemWindowInsets(bVar.f23014a, bVar.f23015b, bVar.f23016c, bVar.f23017d);
            }
        }

        public b(@NonNull v0 v0Var) {
            super(v0Var);
            this.f32921c = v0Var.h();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class c extends e {

        /* renamed from: c, reason: collision with root package name */
        public final WindowInsets.Builder f32923c;

        public c() {
            this.f32923c = new WindowInsets.Builder();
        }

        @Override // v0.v0.e
        @NonNull
        public v0 b() {
            WindowInsets build;
            a();
            build = this.f32923c.build();
            v0 i10 = v0.i(null, build);
            i10.f32913a.o(this.f32925b);
            return i10;
        }

        @Override // v0.v0.e
        public void d(@NonNull m0.b bVar) {
            this.f32923c.setMandatorySystemGestureInsets(bVar.d());
        }

        @Override // v0.v0.e
        public void e(@NonNull m0.b bVar) {
            this.f32923c.setStableInsets(bVar.d());
        }

        @Override // v0.v0.e
        public void f(@NonNull m0.b bVar) {
            this.f32923c.setSystemGestureInsets(bVar.d());
        }

        @Override // v0.v0.e
        public void g(@NonNull m0.b bVar) {
            this.f32923c.setSystemWindowInsets(bVar.d());
        }

        @Override // v0.v0.e
        public void h(@NonNull m0.b bVar) {
            this.f32923c.setTappableElementInsets(bVar.d());
        }

        public c(@NonNull v0 v0Var) {
            super(v0Var);
            WindowInsets.Builder builder;
            WindowInsets h = v0Var.h();
            if (h != null) {
                builder = new WindowInsets.Builder(h);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f32923c = builder;
        }
    }

    public v0() {
        this.f32913a = new k(this);
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class i extends h {

        /* renamed from: n, reason: collision with root package name */
        public m0.b f32936n;

        /* renamed from: o, reason: collision with root package name */
        public m0.b f32937o;

        /* renamed from: p, reason: collision with root package name */
        public m0.b f32938p;

        public i(@NonNull v0 v0Var, @NonNull WindowInsets windowInsets) {
            super(v0Var, windowInsets);
            this.f32936n = null;
            this.f32937o = null;
            this.f32938p = null;
        }

        @Override // v0.v0.k
        @NonNull
        public m0.b g() {
            Insets mandatorySystemGestureInsets;
            if (this.f32937o == null) {
                mandatorySystemGestureInsets = this.f32930c.getMandatorySystemGestureInsets();
                this.f32937o = m0.b.c(mandatorySystemGestureInsets);
            }
            return this.f32937o;
        }

        @Override // v0.v0.k
        @NonNull
        public m0.b i() {
            Insets systemGestureInsets;
            if (this.f32936n == null) {
                systemGestureInsets = this.f32930c.getSystemGestureInsets();
                this.f32936n = m0.b.c(systemGestureInsets);
            }
            return this.f32936n;
        }

        @Override // v0.v0.k
        @NonNull
        public m0.b k() {
            Insets tappableElementInsets;
            if (this.f32938p == null) {
                tappableElementInsets = this.f32930c.getTappableElementInsets();
                this.f32938p = m0.b.c(tappableElementInsets);
            }
            return this.f32938p;
        }

        @Override // v0.v0.f, v0.v0.k
        @NonNull
        public v0 l(int i10, int i11, int i12, int i13) {
            WindowInsets inset;
            inset = this.f32930c.inset(i10, i11, i12, i13);
            return v0.i(null, inset);
        }

        @Override // v0.v0.g, v0.v0.k
        public void q(m0.b bVar) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class j extends i {

        /* renamed from: q, reason: collision with root package name */
        @NonNull
        public static final v0 f32939q;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f32939q = v0.i(null, windowInsets);
        }

        public j(@NonNull v0 v0Var, @NonNull WindowInsets windowInsets) {
            super(v0Var, windowInsets);
        }

        @Override // v0.v0.f, v0.v0.k
        @NonNull
        public m0.b f(int i10) {
            Insets insets;
            insets = this.f32930c.getInsets(m.a(i10));
            return m0.b.c(insets);
        }

        @Override // v0.v0.f, v0.v0.k
        public final void d(@NonNull View view) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public static final v0 f32940b;

        /* renamed from: a, reason: collision with root package name */
        public final v0 f32941a;

        static {
            e bVar;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                bVar = new d();
            } else if (i10 >= 29) {
                bVar = new c();
            } else {
                bVar = new b();
            }
            f32940b = bVar.b().f32913a.a().f32913a.b().f32913a.c();
        }

        public k(@NonNull v0 v0Var) {
            this.f32941a = v0Var;
        }

        @NonNull
        public v0 a() {
            return this.f32941a;
        }

        @NonNull
        public v0 b() {
            return this.f32941a;
        }

        @NonNull
        public v0 c() {
            return this.f32941a;
        }

        public v0.d e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            if (n() == kVar.n() && m() == kVar.m() && u0.b.a(j(), kVar.j()) && u0.b.a(h(), kVar.h()) && u0.b.a(e(), kVar.e())) {
                return true;
            }
            return false;
        }

        @NonNull
        public m0.b f(int i10) {
            return m0.b.f23013e;
        }

        @NonNull
        public m0.b g() {
            return j();
        }

        @NonNull
        public m0.b h() {
            return m0.b.f23013e;
        }

        public int hashCode() {
            return u0.b.b(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
        }

        @NonNull
        public m0.b i() {
            return j();
        }

        @NonNull
        public m0.b j() {
            return m0.b.f23013e;
        }

        @NonNull
        public m0.b k() {
            return j();
        }

        @NonNull
        public v0 l(int i10, int i11, int i12, int i13) {
            return f32940b;
        }

        public boolean m() {
            return false;
        }

        public boolean n() {
            return false;
        }

        public void d(@NonNull View view) {
        }

        public void o(m0.b[] bVarArr) {
        }

        public void p(v0 v0Var) {
        }

        public void q(m0.b bVar) {
        }
    }
}
