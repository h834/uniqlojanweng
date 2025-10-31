package i;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.d;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.f1;
import androidx.appcompat.widget.g1;
import androidx.appcompat.widget.w;
import androidx.lifecycle.k;
import com.facebook.stetho.websocket.CloseCodes;
import i.p;
import i.s;
import i.u;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import m.a;
import m.e;
import r0.h;
import v0.d0;
import v0.e0;
import v0.p0;
import v0.r0;

/* compiled from: AppCompatDelegateImpl.java */
/* loaded from: classes.dex */
public final class g extends i.f implements f.a, LayoutInflater.Factory2 {

    /* renamed from: q0, reason: collision with root package name */
    public static final w.h<String, Integer> f16602q0 = new w.h<>();

    /* renamed from: r0, reason: collision with root package name */
    public static final int[] f16603r0 = {R.attr.windowBackground};

    /* renamed from: s0, reason: collision with root package name */
    public static final boolean f16604s0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: t0, reason: collision with root package name */
    public static final boolean f16605t0 = true;
    public d A;
    public n B;
    public m.a C;
    public ActionBarContextView D;
    public PopupWindow E;
    public i.j F;
    public boolean I;
    public ViewGroup J;
    public TextView K;
    public View L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public m[] U;
    public m V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public Configuration f16606a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f16607b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f16608c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f16609d0;
    public boolean e0;

    /* renamed from: f0, reason: collision with root package name */
    public k f16610f0;
    public i g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f16611h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f16612i0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f16614k0;

    /* renamed from: l0, reason: collision with root package name */
    public Rect f16615l0;

    /* renamed from: m0, reason: collision with root package name */
    public Rect f16616m0;

    /* renamed from: n0, reason: collision with root package name */
    public p f16617n0;

    /* renamed from: o0, reason: collision with root package name */
    public OnBackInvokedDispatcher f16618o0;

    /* renamed from: p0, reason: collision with root package name */
    public OnBackInvokedCallback f16619p0;

    /* renamed from: r, reason: collision with root package name */
    public final Object f16620r;

    /* renamed from: s, reason: collision with root package name */
    public final Context f16621s;

    /* renamed from: t, reason: collision with root package name */
    public Window f16622t;
    public h u;

    /* renamed from: v, reason: collision with root package name */
    public final i.d f16623v;

    /* renamed from: w, reason: collision with root package name */
    public i.a f16624w;

    /* renamed from: x, reason: collision with root package name */
    public m.f f16625x;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f16626y;

    /* renamed from: z, reason: collision with root package name */
    public b0 f16627z;
    public p0 G = null;
    public final boolean H = true;

    /* renamed from: j0, reason: collision with root package name */
    public final a f16613j0 = new a();

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            if ((gVar.f16612i0 & 1) != 0) {
                gVar.M(0);
            }
            if ((gVar.f16612i0 & 4096) != 0) {
                gVar.M(108);
            }
            gVar.f16611h0 = false;
            gVar.f16612i0 = 0;
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class b implements i.b {
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public interface c {
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public final class d implements j.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            g.this.I(fVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback R = g.this.R();
            if (R != null) {
                R.onMenuOpened(108, fVar);
                return true;
            }
            return true;
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class e implements a.InterfaceC0305a {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0305a f16630a;

        /* compiled from: AppCompatDelegateImpl.java */
        /* loaded from: classes.dex */
        public class a extends r0 {
            public a() {
            }

            @Override // v0.q0
            public final void c() {
                e eVar = e.this;
                g.this.D.setVisibility(8);
                g gVar = g.this;
                PopupWindow popupWindow = gVar.E;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (gVar.D.getParent() instanceof View) {
                    View view = (View) gVar.D.getParent();
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.h.c(view);
                }
                gVar.D.h();
                gVar.G.d(null);
                gVar.G = null;
                ViewGroup viewGroup = gVar.J;
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                e0.h.c(viewGroup);
            }
        }

        public e(a.InterfaceC0305a interfaceC0305a) {
            this.f16630a = interfaceC0305a;
        }

        @Override // m.a.InterfaceC0305a
        public final void a(m.a aVar) {
            this.f16630a.a(aVar);
            g gVar = g.this;
            if (gVar.E != null) {
                gVar.f16622t.getDecorView().removeCallbacks(gVar.F);
            }
            if (gVar.D != null) {
                p0 p0Var = gVar.G;
                if (p0Var != null) {
                    p0Var.b();
                }
                p0 a10 = e0.a(gVar.D);
                a10.a(0.0f);
                gVar.G = a10;
                a10.d(new a());
            }
            i.d dVar = gVar.f16623v;
            if (dVar != null) {
                dVar.onSupportActionModeFinished(gVar.C);
            }
            gVar.C = null;
            ViewGroup viewGroup = gVar.J;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.h.c(viewGroup);
            gVar.Z();
        }

        @Override // m.a.InterfaceC0305a
        public final boolean b(m.a aVar, androidx.appcompat.view.menu.f fVar) {
            return this.f16630a.b(aVar, fVar);
        }

        @Override // m.a.InterfaceC0305a
        public final boolean c(m.a aVar, MenuItem menuItem) {
            return this.f16630a.c(aVar, menuItem);
        }

        @Override // m.a.InterfaceC0305a
        public final boolean d(m.a aVar, androidx.appcompat.view.menu.f fVar) {
            ViewGroup viewGroup = g.this.J;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.h.c(viewGroup);
            return this.f16630a.d(aVar, fVar);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public static class f {
        public static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }

        public static r0.h b(Configuration configuration) {
            return r0.h.a(configuration.getLocales().toLanguageTags());
        }

        public static void c(r0.h hVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(hVar.f28962a.a()));
        }

        public static void d(Configuration configuration, r0.h hVar) {
            configuration.setLocales(LocaleList.forLanguageTags(hVar.f28962a.a()));
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: i.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0230g {
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        public static OnBackInvokedCallback b(Object obj, final g gVar) {
            Objects.requireNonNull(gVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: i.l
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    g.this.U();
                }
            };
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        public static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class h extends m.h {

        /* renamed from: b, reason: collision with root package name */
        public c f16633b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f16634c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16635d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f16636e;

        public h(Window.Callback callback) {
            super(callback);
        }

        public final void a(Window.Callback callback) {
            try {
                this.f16634c = true;
                callback.onContentChanged();
            } finally {
                this.f16634c = false;
            }
        }

        @Override // m.h, android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f16635d) {
                return this.f23011a.dispatchKeyEvent(keyEvent);
            }
            if (!g.this.L(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
        
            if (r6 != false) goto L20;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
        @Override // m.h, android.view.Window.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            boolean z10;
            if (super.dispatchKeyShortcutEvent(keyEvent)) {
                return true;
            }
            int keyCode = keyEvent.getKeyCode();
            g gVar = g.this;
            gVar.S();
            i.a aVar = gVar.f16624w;
            if (aVar == null || !aVar.i(keyCode, keyEvent)) {
                m mVar = gVar.V;
                if (mVar != null && gVar.W(mVar, keyEvent.getKeyCode(), keyEvent)) {
                    m mVar2 = gVar.V;
                    if (mVar2 != null) {
                        mVar2.f16656l = true;
                    }
                } else {
                    if (gVar.V == null) {
                        m Q = gVar.Q(0);
                        gVar.X(Q, keyEvent);
                        boolean W = gVar.W(Q, keyEvent.getKeyCode(), keyEvent);
                        Q.f16655k = false;
                    }
                    z10 = false;
                    if (!z10) {
                        return true;
                    }
                    return false;
                }
            }
            z10 = true;
            if (!z10) {
            }
        }

        @Override // android.view.Window.Callback
        public final void onContentChanged() {
            if (this.f16634c) {
                this.f23011a.onContentChanged();
            }
        }

        @Override // m.h, android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 == 0 && !(menu instanceof androidx.appcompat.view.menu.f)) {
                return false;
            }
            return super.onCreatePanelMenu(i10, menu);
        }

        @Override // m.h, android.view.Window.Callback
        public final View onCreatePanelView(int i10) {
            View view;
            c cVar = this.f16633b;
            if (cVar != null) {
                s.e eVar = (s.e) cVar;
                if (i10 == 0) {
                    view = new View(s.this.f16689a.getContext());
                } else {
                    view = null;
                }
                if (view != null) {
                    return view;
                }
            }
            return super.onCreatePanelView(i10);
        }

        @Override // m.h, android.view.Window.Callback
        public final boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            g gVar = g.this;
            if (i10 == 108) {
                gVar.S();
                i.a aVar = gVar.f16624w;
                if (aVar != null) {
                    aVar.c(true);
                }
            } else {
                gVar.getClass();
            }
            return true;
        }

        @Override // m.h, android.view.Window.Callback
        public final void onPanelClosed(int i10, Menu menu) {
            if (this.f16636e) {
                this.f23011a.onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            g gVar = g.this;
            if (i10 == 108) {
                gVar.S();
                i.a aVar = gVar.f16624w;
                if (aVar != null) {
                    aVar.c(false);
                    return;
                }
                return;
            }
            if (i10 == 0) {
                m Q = gVar.Q(i10);
                if (Q.f16657m) {
                    gVar.J(Q, false);
                    return;
                }
                return;
            }
            gVar.getClass();
        }

        @Override // m.h, android.view.Window.Callback
        public final boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar;
            if (menu instanceof androidx.appcompat.view.menu.f) {
                fVar = (androidx.appcompat.view.menu.f) menu;
            } else {
                fVar = null;
            }
            if (i10 == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.f2235x = true;
            }
            c cVar = this.f16633b;
            if (cVar != null) {
                s.e eVar = (s.e) cVar;
                if (i10 == 0) {
                    s sVar = s.this;
                    if (!sVar.f16692d) {
                        sVar.f16689a.f2519m = true;
                        sVar.f16692d = true;
                    }
                }
            }
            boolean onPreparePanel = super.onPreparePanel(i10, view, menu);
            if (fVar != null) {
                fVar.f2235x = false;
            }
            return onPreparePanel;
        }

        @Override // m.h, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.f fVar = g.this.Q(0).h;
            if (fVar != null) {
                super.onProvideKeyboardShortcuts(list, fVar, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            }
        }

        @Override // android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // m.h, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            g gVar = g.this;
            if (gVar.H && i10 == 0) {
                e.a aVar = new e.a(gVar.f16621s, callback);
                m.a D = gVar.D(aVar);
                if (D != null) {
                    return aVar.e(D);
                }
                return null;
            }
            return super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class i extends j {

        /* renamed from: c, reason: collision with root package name */
        public final PowerManager f16638c;

        public i(@NonNull Context context) {
            super();
            this.f16638c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // i.g.j
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // i.g.j
        public final int c() {
            if (this.f16638c.isPowerSaveMode()) {
                return 2;
            }
            return 1;
        }

        @Override // i.g.j
        public final void d() {
            g.this.E(true, true);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public abstract class j {

        /* renamed from: a, reason: collision with root package name */
        public a f16640a;

        /* compiled from: AppCompatDelegateImpl.java */
        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                j.this.d();
            }
        }

        public j() {
        }

        public final void a() {
            a aVar = this.f16640a;
            if (aVar != null) {
                try {
                    g.this.f16621s.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.f16640a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter b9 = b();
            if (b9 != null && b9.countActions() != 0) {
                if (this.f16640a == null) {
                    this.f16640a = new a();
                }
                g.this.f16621s.registerReceiver(this.f16640a, b9);
            }
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class k extends j {

        /* renamed from: c, reason: collision with root package name */
        public final u f16643c;

        public k(@NonNull u uVar) {
            super();
            this.f16643c = uVar;
        }

        @Override // i.g.j
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // i.g.j
        public final int c() {
            boolean z10;
            Location location;
            boolean z11;
            long j10;
            long j11;
            Location location2;
            u uVar = this.f16643c;
            u.a aVar = uVar.f16709c;
            boolean z12 = false;
            if (aVar.f16711b > System.currentTimeMillis()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                z11 = aVar.f16710a;
            } else {
                Context context = uVar.f16707a;
                int a10 = j0.e.a(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location location3 = null;
                LocationManager locationManager = uVar.f16708b;
                if (a10 == 0) {
                    try {
                    } catch (Exception e10) {
                        Log.d("TwilightManager", "Failed to get last known location", e10);
                    }
                    if (locationManager.isProviderEnabled("network")) {
                        location2 = locationManager.getLastKnownLocation("network");
                        location = location2;
                    }
                    location2 = null;
                    location = location2;
                } else {
                    location = null;
                }
                if (j0.e.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            location3 = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception e11) {
                        Log.d("TwilightManager", "Failed to get last known location", e11);
                    }
                }
                if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                    location = location3;
                }
                if (location != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (t.f16702d == null) {
                        t.f16702d = new t();
                    }
                    t tVar = t.f16702d;
                    tVar.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                    tVar.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
                    if (tVar.f16705c == 1) {
                        z12 = true;
                    }
                    long j12 = tVar.f16704b;
                    long j13 = tVar.f16703a;
                    tVar.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
                    long j14 = tVar.f16704b;
                    if (j12 != -1 && j13 != -1) {
                        if (currentTimeMillis > j13) {
                            j11 = j14 + 0;
                        } else if (currentTimeMillis > j12) {
                            j11 = j13 + 0;
                        } else {
                            j11 = j12 + 0;
                        }
                        j10 = j11 + 60000;
                    } else {
                        j10 = 43200000 + currentTimeMillis;
                    }
                    aVar.f16710a = z12;
                    aVar.f16711b = j10;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i10 = Calendar.getInstance().get(11);
                    if (i10 < 6 || i10 >= 22) {
                        z12 = true;
                    }
                }
                z11 = z12;
            }
            if (!z11) {
                return 1;
            }
            return 2;
        }

        @Override // i.g.j
        public final void d() {
            g.this.E(true, true);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class l extends ContentFrameLayout {
        public l(m.c cVar) {
            super(cVar, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (!g.this.L(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            if (motionEvent.getAction() == 0) {
                int x10 = (int) motionEvent.getX();
                int y10 = (int) motionEvent.getY();
                if (x10 >= -5 && y10 >= -5 && x10 <= getWidth() + 5 && y10 <= getHeight() + 5) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    g gVar = g.this;
                    gVar.J(gVar.Q(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i10) {
            setBackgroundDrawable(j.a.a(getContext(), i10));
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public static final class m {

        /* renamed from: a, reason: collision with root package name */
        public final int f16646a;

        /* renamed from: b, reason: collision with root package name */
        public int f16647b;

        /* renamed from: c, reason: collision with root package name */
        public int f16648c;

        /* renamed from: d, reason: collision with root package name */
        public int f16649d;

        /* renamed from: e, reason: collision with root package name */
        public l f16650e;

        /* renamed from: f, reason: collision with root package name */
        public View f16651f;

        /* renamed from: g, reason: collision with root package name */
        public View f16652g;
        public androidx.appcompat.view.menu.f h;

        /* renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.d f16653i;

        /* renamed from: j, reason: collision with root package name */
        public m.c f16654j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f16655k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f16656l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f16657m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f16658n = false;

        /* renamed from: o, reason: collision with root package name */
        public boolean f16659o;

        /* renamed from: p, reason: collision with root package name */
        public Bundle f16660p;

        public m(int i10) {
            this.f16646a = i10;
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public final class n implements j.a {
        public n() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            boolean z11;
            int i10;
            m mVar;
            androidx.appcompat.view.menu.f k10 = fVar.k();
            int i11 = 0;
            if (k10 != fVar) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                fVar = k10;
            }
            g gVar = g.this;
            m[] mVarArr = gVar.U;
            if (mVarArr != null) {
                i10 = mVarArr.length;
            } else {
                i10 = 0;
            }
            while (true) {
                if (i11 < i10) {
                    mVar = mVarArr[i11];
                    if (mVar != null && mVar.h == fVar) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    mVar = null;
                    break;
                }
            }
            if (mVar != null) {
                if (z11) {
                    gVar.H(mVar.f16646a, mVar, k10);
                    gVar.J(mVar, true);
                } else {
                    gVar.J(mVar, z10);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback R;
            if (fVar == fVar.k()) {
                g gVar = g.this;
                if (gVar.O && (R = gVar.R()) != null && !gVar.Z) {
                    R.onMenuOpened(108, fVar);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    public g(Context context, Window window, i.d dVar, Object obj) {
        w.h<String, Integer> hVar;
        Integer orDefault;
        i.c cVar;
        this.f16607b0 = -100;
        this.f16621s = context;
        this.f16623v = dVar;
        this.f16620r = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (context instanceof i.c) {
                    cVar = (i.c) context;
                    break;
                } else if (!(context instanceof ContextWrapper)) {
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            cVar = null;
            if (cVar != null) {
                this.f16607b0 = cVar.getDelegate().h();
            }
        }
        if (this.f16607b0 == -100 && (orDefault = (hVar = f16602q0).getOrDefault(this.f16620r.getClass().getName(), null)) != null) {
            this.f16607b0 = orDefault.intValue();
            hVar.remove(this.f16620r.getClass().getName());
        }
        if (window != null) {
            F(window);
        }
        androidx.appcompat.widget.i.d();
    }

    public static r0.h G(@NonNull Context context) {
        r0.h hVar;
        r0.h hVar2;
        Locale locale;
        if (Build.VERSION.SDK_INT >= 33 || (hVar = i.f.f16595c) == null) {
            return null;
        }
        r0.h b9 = f.b(context.getApplicationContext().getResources().getConfiguration());
        r0.i iVar = hVar.f28962a;
        if (iVar.isEmpty()) {
            hVar2 = r0.h.f28961b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i10 = 0; i10 < b9.f28962a.size() + iVar.size(); i10++) {
                if (i10 < iVar.size()) {
                    locale = iVar.get(i10);
                } else {
                    locale = b9.f28962a.get(i10 - iVar.size());
                }
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
            }
            hVar2 = new r0.h(new r0.j(h.b.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        if (!hVar2.f28962a.isEmpty()) {
            return hVar2;
        }
        return b9;
    }

    @NonNull
    public static Configuration K(@NonNull Context context, int i10, r0.h hVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 != 1) {
            if (i10 != 2) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
                }
            } else {
                i11 = 32;
            }
        } else {
            i11 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (hVar != null) {
            f.d(configuration2, hVar);
        }
        return configuration2;
    }

    @Override // i.f
    public final void A(Toolbar toolbar) {
        CharSequence charSequence;
        Object obj = this.f16620r;
        if (!(obj instanceof Activity)) {
            return;
        }
        S();
        i.a aVar = this.f16624w;
        if (!(aVar instanceof v)) {
            this.f16625x = null;
            if (aVar != null) {
                aVar.h();
            }
            this.f16624w = null;
            if (toolbar != null) {
                if (obj instanceof Activity) {
                    charSequence = ((Activity) obj).getTitle();
                } else {
                    charSequence = this.f16626y;
                }
                s sVar = new s(toolbar, charSequence, this.u);
                this.f16624w = sVar;
                this.u.f16633b = sVar.f16691c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.u.f16633b = null;
            }
            l();
            return;
        }
        throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
    }

    @Override // i.f
    public final void B(int i10) {
        this.f16608c0 = i10;
    }

    @Override // i.f
    public final void C(CharSequence charSequence) {
        this.f16626y = charSequence;
        b0 b0Var = this.f16627z;
        if (b0Var != null) {
            b0Var.setWindowTitle(charSequence);
            return;
        }
        i.a aVar = this.f16624w;
        if (aVar != null) {
            aVar.q(charSequence);
            return;
        }
        TextView textView = this.K;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
    
        if (v0.e0.g.c(r9) != false) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    @Override // i.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m.a D(@NonNull a.InterfaceC0305a interfaceC0305a) {
        m.a aVar;
        Context context;
        m.a aVar2;
        if (interfaceC0305a != null) {
            m.a aVar3 = this.C;
            if (aVar3 != null) {
                aVar3.c();
            }
            e eVar = new e(interfaceC0305a);
            S();
            i.a aVar4 = this.f16624w;
            i.d dVar = this.f16623v;
            if (aVar4 != null) {
                m.a r10 = aVar4.r(eVar);
                this.C = r10;
                if (r10 != null && dVar != null) {
                    dVar.onSupportActionModeStarted(r10);
                }
            }
            if (this.C == null) {
                p0 p0Var = this.G;
                if (p0Var != null) {
                    p0Var.b();
                }
                m.a aVar5 = this.C;
                if (aVar5 != null) {
                    aVar5.c();
                }
                if (dVar != null && !this.Z) {
                    try {
                        aVar = dVar.onWindowStartingSupportActionMode(eVar);
                    } catch (AbstractMethodError unused) {
                    }
                    if (aVar == null) {
                        this.C = aVar;
                    } else {
                        boolean z10 = true;
                        if (this.D == null) {
                            boolean z11 = this.R;
                            Context context2 = this.f16621s;
                            if (z11) {
                                TypedValue typedValue = new TypedValue();
                                Resources.Theme theme = context2.getTheme();
                                theme.resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarTheme, typedValue, true);
                                if (typedValue.resourceId != 0) {
                                    Resources.Theme newTheme = context2.getResources().newTheme();
                                    newTheme.setTo(theme);
                                    newTheme.applyStyle(typedValue.resourceId, true);
                                    m.c cVar = new m.c(context2, 0);
                                    cVar.getTheme().setTo(newTheme);
                                    context2 = cVar;
                                }
                                this.D = new ActionBarContextView(context2, null);
                                PopupWindow popupWindow = new PopupWindow(context2, (AttributeSet) null, com.uniqlo.sg.catalogue.R.attr.actionModePopupWindowStyle);
                                this.E = popupWindow;
                                z0.i.d(popupWindow, 2);
                                this.E.setContentView(this.D);
                                this.E.setWidth(-1);
                                context2.getTheme().resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarSize, typedValue, true);
                                this.D.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context2.getResources().getDisplayMetrics()));
                                this.E.setHeight(-2);
                                this.F = new i.j(this);
                            } else {
                                ViewStubCompat viewStubCompat = (ViewStubCompat) this.J.findViewById(com.uniqlo.sg.catalogue.R.id.action_mode_bar_stub);
                                if (viewStubCompat != null) {
                                    S();
                                    i.a aVar6 = this.f16624w;
                                    if (aVar6 != null) {
                                        context = aVar6.e();
                                    } else {
                                        context = null;
                                    }
                                    if (context != null) {
                                        context2 = context;
                                    }
                                    viewStubCompat.setLayoutInflater(LayoutInflater.from(context2));
                                    this.D = (ActionBarContextView) viewStubCompat.a();
                                }
                            }
                        }
                        if (this.D != null) {
                            p0 p0Var2 = this.G;
                            if (p0Var2 != null) {
                                p0Var2.b();
                            }
                            this.D.h();
                            m.d dVar2 = new m.d(this.D.getContext(), this.D, eVar);
                            if (eVar.b(dVar2, dVar2.f22962p)) {
                                dVar2.i();
                                this.D.f(dVar2);
                                this.C = dVar2;
                                if (this.I && (r9 = this.J) != null) {
                                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                                }
                                z10 = false;
                                if (z10) {
                                    this.D.setAlpha(0.0f);
                                    p0 a10 = e0.a(this.D);
                                    a10.a(1.0f);
                                    this.G = a10;
                                    a10.d(new i.k(this));
                                } else {
                                    this.D.setAlpha(1.0f);
                                    this.D.setVisibility(0);
                                    if (this.D.getParent() instanceof View) {
                                        View view = (View) this.D.getParent();
                                        WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                                        e0.h.c(view);
                                    }
                                }
                                if (this.E != null) {
                                    this.f16622t.getDecorView().post(this.F);
                                }
                            } else {
                                this.C = null;
                            }
                        }
                    }
                    aVar2 = this.C;
                    if (aVar2 != null && dVar != null) {
                        dVar.onSupportActionModeStarted(aVar2);
                    }
                    Z();
                    this.C = this.C;
                }
                aVar = null;
                if (aVar == null) {
                }
                aVar2 = this.C;
                if (aVar2 != null) {
                    dVar.onSupportActionModeStarted(aVar2);
                }
                Z();
                this.C = this.C;
            }
            Z();
            return this.C;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(boolean z10, boolean z11) {
        r0.h hVar;
        int i10;
        Configuration configuration;
        int i11;
        int i12;
        r0.h b9;
        int i13;
        boolean z12;
        Activity activity;
        int i14;
        boolean z13 = false;
        if (this.Z) {
            return false;
        }
        int i15 = this.f16607b0;
        if (i15 == -100) {
            i15 = i.f.f16594b;
        }
        Context context = this.f16621s;
        int T = T(context, i15);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 33) {
            hVar = G(context);
        } else {
            hVar = null;
        }
        if (!z11 && hVar != null) {
            hVar = f.b(context.getResources().getConfiguration());
        }
        Configuration K = K(context, T, hVar, null, false);
        boolean z14 = this.e0;
        boolean z15 = true;
        Object obj = this.f16620r;
        if (!z14 && (obj instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i10 = 0;
                configuration = this.f16606a0;
                if (configuration == null) {
                    configuration = context.getResources().getConfiguration();
                }
                i11 = configuration.uiMode & 48;
                i12 = K.uiMode & 48;
                r0.h b10 = f.b(configuration);
                if (hVar != null) {
                    b9 = null;
                } else {
                    b9 = f.b(K);
                }
                if (i11 == i12) {
                    i13 = 512;
                } else {
                    i13 = 0;
                }
                if (b9 != null && !b10.equals(b9)) {
                    i13 = i13 | 4 | 8192;
                }
                if (((~i10) & i13) != 0 && z10 && this.X && ((f16604s0 || this.Y) && (obj instanceof Activity))) {
                    activity = (Activity) obj;
                    if (!activity.isChild()) {
                        int i17 = h0.a.f14990a;
                        activity.recreate();
                        z12 = true;
                        if (z12 && i13 != 0) {
                            if ((i13 & i10) == i13) {
                                z13 = true;
                            }
                            Resources resources = context.getResources();
                            Configuration configuration2 = new Configuration(resources.getConfiguration());
                            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i12;
                            if (b9 != null) {
                                f.d(configuration2, b9);
                            }
                            resources.updateConfiguration(configuration2, null);
                            int i18 = this.f16608c0;
                            if (i18 != 0) {
                                context.setTheme(i18);
                                context.getTheme().applyStyle(this.f16608c0, true);
                            }
                            if (z13 && (obj instanceof Activity)) {
                                Activity activity2 = (Activity) obj;
                                if (activity2 instanceof androidx.lifecycle.r) {
                                    if (((androidx.lifecycle.r) activity2).getLifecycle().b().isAtLeast(k.b.CREATED)) {
                                        activity2.onConfigurationChanged(configuration2);
                                    }
                                } else if (this.Y && !this.Z) {
                                    activity2.onConfigurationChanged(configuration2);
                                }
                            }
                        } else {
                            z15 = z12;
                        }
                        if (z15 && (obj instanceof i.c)) {
                            if ((i13 & 512) != 0) {
                                ((i.c) obj).onNightModeChanged(T);
                            }
                            if ((i13 & 4) != 0) {
                                ((i.c) obj).onLocalesChanged(hVar);
                            }
                        }
                        if (z15 && b9 != null) {
                            f.c(f.b(context.getResources().getConfiguration()));
                        }
                        if (i15 == 0) {
                            P(context).e();
                        } else {
                            k kVar = this.f16610f0;
                            if (kVar != null) {
                                kVar.a();
                            }
                        }
                        if (i15 == 3) {
                            if (this.g0 == null) {
                                this.g0 = new i(context);
                            }
                            this.g0.e();
                        } else {
                            i iVar = this.g0;
                            if (iVar != null) {
                                iVar.a();
                            }
                        }
                        return z15;
                    }
                }
                z12 = false;
                if (z12) {
                }
                z15 = z12;
                if (z15) {
                    if ((i13 & 512) != 0) {
                    }
                    if ((i13 & 4) != 0) {
                    }
                }
                if (z15) {
                    f.c(f.b(context.getResources().getConfiguration()));
                }
                if (i15 == 0) {
                }
                if (i15 == 3) {
                }
                return z15;
            }
            if (i16 >= 29) {
                i14 = 269221888;
            } else {
                i14 = 786432;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i14);
                if (activityInfo != null) {
                    this.f16609d0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f16609d0 = 0;
            }
        }
        this.e0 = true;
        i10 = this.f16609d0;
        configuration = this.f16606a0;
        if (configuration == null) {
        }
        i11 = configuration.uiMode & 48;
        i12 = K.uiMode & 48;
        r0.h b102 = f.b(configuration);
        if (hVar != null) {
        }
        if (i11 == i12) {
        }
        if (b9 != null) {
            i13 = i13 | 4 | 8192;
        }
        if (((~i10) & i13) != 0) {
            activity = (Activity) obj;
            if (!activity.isChild()) {
            }
        }
        z12 = false;
        if (z12) {
        }
        z15 = z12;
        if (z15) {
        }
        if (z15) {
        }
        if (i15 == 0) {
        }
        if (i15 == 3) {
        }
        return z15;
    }

    public final void F(@NonNull Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f16622t == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof h)) {
                h hVar = new h(callback);
                this.u = hVar;
                window.setCallback(hVar);
                Context context = this.f16621s;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, f16603r0);
                if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
                    androidx.appcompat.widget.i a10 = androidx.appcompat.widget.i.a();
                    synchronized (a10) {
                        drawable = a10.f2584a.e(resourceId, context, true);
                    }
                } else {
                    drawable = null;
                }
                if (drawable != null) {
                    window.setBackgroundDrawable(drawable);
                }
                obtainStyledAttributes.recycle();
                this.f16622t = window;
                if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedDispatcher = this.f16618o0) == null) {
                    if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f16619p0) != null) {
                        C0230g.c(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.f16619p0 = null;
                    }
                    Object obj = this.f16620r;
                    if (obj instanceof Activity) {
                        Activity activity = (Activity) obj;
                        if (activity.getWindow() != null) {
                            this.f16618o0 = C0230g.a(activity);
                            Z();
                            return;
                        }
                    }
                    this.f16618o0 = null;
                    Z();
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final void H(int i10, m mVar, androidx.appcompat.view.menu.f fVar) {
        if (fVar == null) {
            if (mVar == null && i10 >= 0) {
                m[] mVarArr = this.U;
                if (i10 < mVarArr.length) {
                    mVar = mVarArr[i10];
                }
            }
            if (mVar != null) {
                fVar = mVar.h;
            }
        }
        if ((mVar == null || mVar.f16657m) && !this.Z) {
            h hVar = this.u;
            Window.Callback callback = this.f16622t.getCallback();
            hVar.getClass();
            try {
                hVar.f16636e = true;
                callback.onPanelClosed(i10, fVar);
            } finally {
                hVar.f16636e = false;
            }
        }
    }

    public final void I(@NonNull androidx.appcompat.view.menu.f fVar) {
        if (this.T) {
            return;
        }
        this.T = true;
        this.f16627z.i();
        Window.Callback R = R();
        if (R != null && !this.Z) {
            R.onPanelClosed(108, fVar);
        }
        this.T = false;
    }

    public final void J(m mVar, boolean z10) {
        l lVar;
        b0 b0Var;
        if (z10 && mVar.f16646a == 0 && (b0Var = this.f16627z) != null && b0Var.a()) {
            I(mVar.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f16621s.getSystemService("window");
        if (windowManager != null && mVar.f16657m && (lVar = mVar.f16650e) != null) {
            windowManager.removeView(lVar);
            if (z10) {
                H(mVar.f16646a, mVar, null);
            }
        }
        mVar.f16655k = false;
        mVar.f16656l = false;
        mVar.f16657m = false;
        mVar.f16651f = null;
        mVar.f16658n = true;
        if (this.V == mVar) {
            this.V = null;
        }
        if (mVar.f16646a == 0) {
            Z();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L(KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        Object obj = this.f16620r;
        if (((obj instanceof v0.f) || (obj instanceof i.n)) && this.f16622t.getDecorView() != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        }
        boolean z13 = true;
        if (keyEvent.getKeyCode() == 82) {
            h hVar = this.u;
            Window.Callback callback = this.f16622t.getCallback();
            hVar.getClass();
            try {
                hVar.f16635d = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                hVar.f16635d = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (keyCode != 4) {
                if (keyCode != 82) {
                    return false;
                }
                if (keyEvent.getRepeatCount() == 0) {
                    m Q = Q(0);
                    if (!Q.f16657m) {
                        X(Q, keyEvent);
                    }
                }
            } else {
                if ((keyEvent.getFlags() & 128) == 0) {
                    z13 = false;
                }
                this.W = z13;
                return false;
            }
        } else if (keyCode != 4) {
            if (keyCode != 82) {
                return false;
            }
            if (this.C == null) {
                m Q2 = Q(0);
                b0 b0Var = this.f16627z;
                Context context = this.f16621s;
                if (b0Var != null && b0Var.d() && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    if (!this.f16627z.a()) {
                        if (!this.Z && X(Q2, keyEvent)) {
                            z11 = this.f16627z.g();
                        }
                        z11 = false;
                    } else {
                        z11 = this.f16627z.f();
                    }
                    if (z11) {
                    }
                } else {
                    boolean z14 = Q2.f16657m;
                    if (!z14 && !Q2.f16656l) {
                        if (Q2.f16655k) {
                            if (Q2.f16659o) {
                                Q2.f16655k = false;
                                z12 = X(Q2, keyEvent);
                            } else {
                                z12 = true;
                            }
                            if (z12) {
                                V(Q2, keyEvent);
                                z11 = true;
                            }
                        }
                        z11 = false;
                    } else {
                        J(Q2, true);
                        z11 = z14;
                    }
                    if (z11) {
                        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                        if (audioManager != null) {
                            audioManager.playSoundEffect(0);
                        } else {
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                        }
                    }
                }
            }
        } else if (!U()) {
            return false;
        }
        return true;
    }

    public final void M(int i10) {
        m Q = Q(i10);
        if (Q.h != null) {
            Bundle bundle = new Bundle();
            Q.h.t(bundle);
            if (bundle.size() > 0) {
                Q.f16660p = bundle;
            }
            Q.h.w();
            Q.h.clear();
        }
        Q.f16659o = true;
        Q.f16658n = true;
        if ((i10 == 108 || i10 == 0) && this.f16627z != null) {
            m Q2 = Q(0);
            Q2.f16655k = false;
            X(Q2, null);
        }
    }

    public final void N() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        Context context;
        if (!this.I) {
            int[] iArr = mp.t.J;
            Context context2 = this.f16621s;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    w(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    w(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    w(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    w(10);
                }
                this.R = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                O();
                this.f16622t.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (!this.S) {
                    if (this.R) {
                        viewGroup = (ViewGroup) from.inflate(com.uniqlo.sg.catalogue.R.layout.abc_dialog_title_material, (ViewGroup) null);
                        this.P = false;
                        this.O = false;
                    } else if (this.O) {
                        TypedValue typedValue = new TypedValue();
                        context2.getTheme().resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            context = new m.c(context2, typedValue.resourceId);
                        } else {
                            context = context2;
                        }
                        viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(com.uniqlo.sg.catalogue.R.layout.abc_screen_toolbar, (ViewGroup) null);
                        b0 b0Var = (b0) viewGroup.findViewById(com.uniqlo.sg.catalogue.R.id.decor_content_parent);
                        this.f16627z = b0Var;
                        b0Var.setWindowCallback(R());
                        if (this.P) {
                            this.f16627z.h(109);
                        }
                        if (this.M) {
                            this.f16627z.h(2);
                        }
                        if (this.N) {
                            this.f16627z.h(5);
                        }
                    } else {
                        viewGroup = null;
                    }
                } else {
                    viewGroup = this.Q ? (ViewGroup) from.inflate(com.uniqlo.sg.catalogue.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.uniqlo.sg.catalogue.R.layout.abc_screen_simple, (ViewGroup) null);
                }
                if (viewGroup != null) {
                    i.h hVar = new i.h(this);
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.i.u(viewGroup, hVar);
                    if (this.f16627z == null) {
                        this.K = (TextView) viewGroup.findViewById(com.uniqlo.sg.catalogue.R.id.title);
                    }
                    Method method = g1.f2575a;
                    try {
                        Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                        if (!method2.isAccessible()) {
                            method2.setAccessible(true);
                        }
                        method2.invoke(viewGroup, new Object[0]);
                    } catch (IllegalAccessException e10) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (InvocationTargetException e11) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e11);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.uniqlo.sg.catalogue.R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.f16622t.findViewById(R.id.content);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(R.id.content);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground(null);
                        }
                    }
                    this.f16622t.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new i.i(this));
                    this.J = viewGroup;
                    Object obj = this.f16620r;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f16626y;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        b0 b0Var2 = this.f16627z;
                        if (b0Var2 != null) {
                            b0Var2.setWindowTitle(charSequence);
                        } else {
                            i.a aVar = this.f16624w;
                            if (aVar != null) {
                                aVar.q(charSequence);
                            } else {
                                TextView textView = this.K;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.J.findViewById(R.id.content);
                    View decorView = this.f16622t.getDecorView();
                    contentFrameLayout2.f2377i.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                    if (e0.g.c(contentFrameLayout2)) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(122)) {
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.I = true;
                    m Q = Q(0);
                    if (!this.Z && Q.h == null) {
                        this.f16612i0 |= 4096;
                        if (!this.f16611h0) {
                            e0.d.m(this.f16622t.getDecorView(), this.f16613j0);
                            this.f16611h0 = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
                sb2.append(this.O);
                sb2.append(", windowActionBarOverlay: ");
                sb2.append(this.P);
                sb2.append(", android:windowIsFloating: ");
                sb2.append(this.R);
                sb2.append(", windowActionModeOverlay: ");
                sb2.append(this.Q);
                sb2.append(", windowNoTitle: ");
                throw new IllegalArgumentException(a0.f.m(sb2, this.S, " }"));
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void O() {
        if (this.f16622t == null) {
            Object obj = this.f16620r;
            if (obj instanceof Activity) {
                F(((Activity) obj).getWindow());
            }
        }
        if (this.f16622t != null) {
        } else {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final j P(@NonNull Context context) {
        if (this.f16610f0 == null) {
            if (u.f16706d == null) {
                Context applicationContext = context.getApplicationContext();
                u.f16706d = new u(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f16610f0 = new k(u.f16706d);
        }
        return this.f16610f0;
    }

    public final m Q(int i10) {
        m[] mVarArr = this.U;
        if (mVarArr == null || mVarArr.length <= i10) {
            m[] mVarArr2 = new m[i10 + 1];
            if (mVarArr != null) {
                System.arraycopy(mVarArr, 0, mVarArr2, 0, mVarArr.length);
            }
            this.U = mVarArr2;
            mVarArr = mVarArr2;
        }
        m mVar = mVarArr[i10];
        if (mVar == null) {
            m mVar2 = new m(i10);
            mVarArr[i10] = mVar2;
            return mVar2;
        }
        return mVar;
    }

    public final Window.Callback R() {
        return this.f16622t.getCallback();
    }

    public final void S() {
        N();
        if (this.O && this.f16624w == null) {
            Object obj = this.f16620r;
            if (obj instanceof Activity) {
                this.f16624w = new v((Activity) obj, this.P);
            } else if (obj instanceof Dialog) {
                this.f16624w = new v((Dialog) obj);
            }
            i.a aVar = this.f16624w;
            if (aVar != null) {
                aVar.l(this.f16614k0);
            }
        }
    }

    public final int T(@NonNull Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1 && i10 != 2) {
                    if (i10 == 3) {
                        if (this.g0 == null) {
                            this.g0 = new i(context);
                        }
                        return this.g0.c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return P(context).c();
            }
        }
        return i10;
    }

    public final boolean U() {
        boolean z10 = this.W;
        this.W = false;
        m Q = Q(0);
        if (Q.f16657m) {
            if (!z10) {
                J(Q, true);
            }
            return true;
        }
        m.a aVar = this.C;
        if (aVar != null) {
            aVar.c();
            return true;
        }
        S();
        i.a aVar2 = this.f16624w;
        if (aVar2 == null || !aVar2.b()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0178, code lost:
    
        if (r2.f2204f.getCount() > 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0154, code lost:
    
        if (r2 != null) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(m mVar, KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        Context context;
        int i10;
        ViewGroup.LayoutParams layoutParams;
        boolean z12;
        if (!mVar.f16657m && !this.Z) {
            Context context2 = this.f16621s;
            int i11 = mVar.f16646a;
            if (i11 == 0) {
                if ((context2.getResources().getConfiguration().screenLayout & 15) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    return;
                }
            }
            Window.Callback R = R();
            if (R != null && !R.onMenuOpened(i11, mVar.h)) {
                J(mVar, true);
                return;
            }
            WindowManager windowManager = (WindowManager) context2.getSystemService("window");
            if (windowManager == null || !X(mVar, keyEvent)) {
                return;
            }
            l lVar = mVar.f16650e;
            if (lVar != null && !mVar.f16658n) {
                View view = mVar.f16652g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                    mVar.f16656l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, 0, 0, CloseCodes.PROTOCOL_ERROR, 8519680, -3);
                    layoutParams2.gravity = mVar.f16648c;
                    layoutParams2.windowAnimations = mVar.f16649d;
                    windowManager.addView(mVar.f16650e, layoutParams2);
                    mVar.f16657m = true;
                    if (i11 != 0) {
                        Z();
                        return;
                    }
                    return;
                }
            } else {
                if (lVar == null) {
                    S();
                    i.a aVar = this.f16624w;
                    if (aVar != null) {
                        context = aVar.e();
                    } else {
                        context = null;
                    }
                    if (context != null) {
                        context2 = context;
                    }
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme newTheme = context2.getResources().newTheme();
                    newTheme.setTo(context2.getTheme());
                    newTheme.resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarPopupTheme, typedValue, true);
                    int i12 = typedValue.resourceId;
                    if (i12 != 0) {
                        newTheme.applyStyle(i12, true);
                    }
                    newTheme.resolveAttribute(com.uniqlo.sg.catalogue.R.attr.panelMenuListTheme, typedValue, true);
                    int i13 = typedValue.resourceId;
                    if (i13 != 0) {
                        newTheme.applyStyle(i13, true);
                    } else {
                        newTheme.applyStyle(2132017910, true);
                    }
                    m.c cVar = new m.c(context2, 0);
                    cVar.getTheme().setTo(newTheme);
                    mVar.f16654j = cVar;
                    TypedArray obtainStyledAttributes = cVar.obtainStyledAttributes(mp.t.J);
                    mVar.f16647b = obtainStyledAttributes.getResourceId(86, 0);
                    mVar.f16649d = obtainStyledAttributes.getResourceId(1, 0);
                    obtainStyledAttributes.recycle();
                    mVar.f16650e = new l(mVar.f16654j);
                    mVar.f16648c = 81;
                } else if (mVar.f16658n && lVar.getChildCount() > 0) {
                    mVar.f16650e.removeAllViews();
                }
                View view2 = mVar.f16652g;
                if (view2 != null) {
                    mVar.f16651f = view2;
                } else {
                    if (mVar.h != null) {
                        if (this.B == null) {
                            this.B = new n();
                        }
                        n nVar = this.B;
                        if (mVar.f16653i == null) {
                            androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(mVar.f16654j);
                            mVar.f16653i = dVar;
                            dVar.f2203e = nVar;
                            androidx.appcompat.view.menu.f fVar = mVar.h;
                            fVar.b(dVar, fVar.f2214a);
                        }
                        androidx.appcompat.view.menu.d dVar2 = mVar.f16653i;
                        l lVar2 = mVar.f16650e;
                        if (dVar2.f2202d == null) {
                            dVar2.f2202d = (ExpandedMenuView) dVar2.f2200b.inflate(com.uniqlo.sg.catalogue.R.layout.abc_expanded_menu_layout, (ViewGroup) lVar2, false);
                            if (dVar2.f2204f == null) {
                                dVar2.f2204f = new d.a();
                            }
                            dVar2.f2202d.setAdapter((ListAdapter) dVar2.f2204f);
                            dVar2.f2202d.setOnItemClickListener(dVar2);
                        }
                        ExpandedMenuView expandedMenuView = dVar2.f2202d;
                        mVar.f16651f = expandedMenuView;
                    }
                    z10 = false;
                    if (z10) {
                        if (mVar.f16651f != null) {
                            if (mVar.f16652g == null) {
                                androidx.appcompat.view.menu.d dVar3 = mVar.f16653i;
                                if (dVar3.f2204f == null) {
                                    dVar3.f2204f = new d.a();
                                }
                            }
                            z11 = true;
                            if (z11) {
                                ViewGroup.LayoutParams layoutParams3 = mVar.f16651f.getLayoutParams();
                                if (layoutParams3 == null) {
                                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                                }
                                mVar.f16650e.setBackgroundResource(mVar.f16647b);
                                ViewParent parent = mVar.f16651f.getParent();
                                if (parent instanceof ViewGroup) {
                                    ((ViewGroup) parent).removeView(mVar.f16651f);
                                }
                                mVar.f16650e.addView(mVar.f16651f, layoutParams3);
                                if (!mVar.f16651f.hasFocus()) {
                                    mVar.f16651f.requestFocus();
                                }
                            }
                        }
                        z11 = false;
                        if (z11) {
                        }
                    }
                    mVar.f16658n = true;
                    return;
                }
                z10 = true;
                if (z10) {
                }
                mVar.f16658n = true;
                return;
            }
            i10 = -2;
            mVar.f16656l = false;
            WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i10, -2, 0, 0, CloseCodes.PROTOCOL_ERROR, 8519680, -3);
            layoutParams22.gravity = mVar.f16648c;
            layoutParams22.windowAnimations = mVar.f16649d;
            windowManager.addView(mVar.f16650e, layoutParams22);
            mVar.f16657m = true;
            if (i11 != 0) {
            }
        }
    }

    public final boolean W(m mVar, int i10, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((!mVar.f16655k && !X(mVar, keyEvent)) || (fVar = mVar.h) == null) {
            return false;
        }
        return fVar.performShortcut(i10, keyEvent, 1);
    }

    public final boolean X(m mVar, KeyEvent keyEvent) {
        boolean z10;
        b0 b0Var;
        b0 b0Var2;
        Resources.Theme theme;
        int i10;
        boolean z11;
        b0 b0Var3;
        b0 b0Var4;
        if (this.Z) {
            return false;
        }
        if (mVar.f16655k) {
            return true;
        }
        m mVar2 = this.V;
        if (mVar2 != null && mVar2 != mVar) {
            J(mVar2, false);
        }
        Window.Callback R = R();
        int i11 = mVar.f16646a;
        if (R != null) {
            mVar.f16652g = R.onCreatePanelView(i11);
        }
        if (i11 != 0 && i11 != 108) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 && (b0Var4 = this.f16627z) != null) {
            b0Var4.b();
        }
        if (mVar.f16652g == null && (!z10 || !(this.f16624w instanceof s))) {
            androidx.appcompat.view.menu.f fVar = mVar.h;
            if (fVar == null || mVar.f16659o) {
                if (fVar == null) {
                    Context context = this.f16621s;
                    if ((i11 == 0 || i11 == 108) && this.f16627z != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            m.c cVar = new m.c(context, 0);
                            cVar.getTheme().setTo(theme);
                            context = cVar;
                        }
                    }
                    androidx.appcompat.view.menu.f fVar2 = new androidx.appcompat.view.menu.f(context);
                    fVar2.f2218e = this;
                    androidx.appcompat.view.menu.f fVar3 = mVar.h;
                    if (fVar2 != fVar3) {
                        if (fVar3 != null) {
                            fVar3.r(mVar.f16653i);
                        }
                        mVar.h = fVar2;
                        androidx.appcompat.view.menu.d dVar = mVar.f16653i;
                        if (dVar != null) {
                            fVar2.b(dVar, fVar2.f2214a);
                        }
                    }
                    if (mVar.h == null) {
                        return false;
                    }
                }
                if (z10 && (b0Var2 = this.f16627z) != null) {
                    if (this.A == null) {
                        this.A = new d();
                    }
                    b0Var2.c(mVar.h, this.A);
                }
                mVar.h.w();
                if (!R.onCreatePanelMenu(i11, mVar.h)) {
                    androidx.appcompat.view.menu.f fVar4 = mVar.h;
                    if (fVar4 != null) {
                        if (fVar4 != null) {
                            fVar4.r(mVar.f16653i);
                        }
                        mVar.h = null;
                    }
                    if (z10 && (b0Var = this.f16627z) != null) {
                        b0Var.c(null, this.A);
                    }
                    return false;
                }
                mVar.f16659o = false;
            }
            mVar.h.w();
            Bundle bundle = mVar.f16660p;
            if (bundle != null) {
                mVar.h.s(bundle);
                mVar.f16660p = null;
            }
            if (!R.onPreparePanel(0, mVar.f16652g, mVar.h)) {
                if (z10 && (b0Var3 = this.f16627z) != null) {
                    b0Var3.c(null, this.A);
                }
                mVar.h.v();
                return false;
            }
            if (keyEvent != null) {
                i10 = keyEvent.getDeviceId();
            } else {
                i10 = -1;
            }
            if (KeyCharacterMap.load(i10).getKeyboardType() != 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            mVar.h.setQwertyMode(z11);
            mVar.h.v();
        }
        mVar.f16655k = true;
        mVar.f16656l = false;
        this.V = mVar;
        return true;
    }

    public final void Y() {
        if (!this.I) {
        } else {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void Z() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z10 = false;
            if (this.f16618o0 != null && (Q(0).f16657m || this.C != null)) {
                z10 = true;
            }
            if (z10 && this.f16619p0 == null) {
                this.f16619p0 = C0230g.b(this.f16618o0, this);
            } else if (!z10 && (onBackInvokedCallback = this.f16619p0) != null) {
                C0230g.c(this.f16618o0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
        int i10;
        int i11;
        m mVar;
        Window.Callback R = R();
        if (R != null && !this.Z) {
            androidx.appcompat.view.menu.f k10 = fVar.k();
            m[] mVarArr = this.U;
            if (mVarArr != null) {
                i10 = mVarArr.length;
                i11 = 0;
            } else {
                i10 = 0;
                i11 = 0;
            }
            while (true) {
                if (i11 < i10) {
                    mVar = mVarArr[i11];
                    if (mVar != null && mVar.h == k10) {
                        break;
                    }
                    i11++;
                } else {
                    mVar = null;
                    break;
                }
            }
            if (mVar != null) {
                return R.onMenuItemSelected(mVar.f16646a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(@NonNull androidx.appcompat.view.menu.f fVar) {
        b0 b0Var = this.f16627z;
        if (b0Var != null && b0Var.d() && (!ViewConfiguration.get(this.f16621s).hasPermanentMenuKey() || this.f16627z.e())) {
            Window.Callback R = R();
            if (this.f16627z.a()) {
                this.f16627z.f();
                if (!this.Z) {
                    R.onPanelClosed(108, Q(0).h);
                    return;
                }
                return;
            }
            if (R != null && !this.Z) {
                if (this.f16611h0 && (1 & this.f16612i0) != 0) {
                    View decorView = this.f16622t.getDecorView();
                    a aVar = this.f16613j0;
                    decorView.removeCallbacks(aVar);
                    aVar.run();
                }
                m Q = Q(0);
                androidx.appcompat.view.menu.f fVar2 = Q.h;
                if (fVar2 != null && !Q.f16659o && R.onPreparePanel(0, Q.f16652g, fVar2)) {
                    R.onMenuOpened(108, Q.h);
                    this.f16627z.g();
                    return;
                }
                return;
            }
            return;
        }
        m Q2 = Q(0);
        Q2.f16658n = true;
        J(Q2, false);
        V(Q2, null);
    }

    @Override // i.f
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        N();
        ((ViewGroup) this.J.findViewById(R.id.content)).addView(view, layoutParams);
        this.u.a(this.f16622t.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01d8  */
    @Override // i.f
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Context d(@NonNull Context context) {
        Configuration configuration;
        boolean z10;
        this.X = true;
        int i10 = this.f16607b0;
        if (i10 == -100) {
            i10 = i.f.f16594b;
        }
        int T = T(context, i10);
        int i11 = 0;
        if (i.f.m(context) && i.f.m(context)) {
            if (r0.a.a()) {
                if (!i.f.f16598f) {
                    i.f.f16593a.execute(new i.e(context, i11));
                }
            } else {
                synchronized (i.f.f16601q) {
                    r0.h hVar = i.f.f16595c;
                    if (hVar == null) {
                        if (i.f.f16596d == null) {
                            i.f.f16596d = r0.h.a(r.b(context));
                        }
                        if (!i.f.f16596d.f28962a.isEmpty()) {
                            i.f.f16595c = i.f.f16596d;
                        }
                    } else if (!hVar.equals(i.f.f16596d)) {
                        r0.h hVar2 = i.f.f16595c;
                        i.f.f16596d = hVar2;
                        r.a(context, hVar2.f28962a.a());
                    }
                }
            }
        }
        r0.h G = G(context);
        if (f16605t0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(K(context, T, G, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof m.c) {
            try {
                ((m.c) context).a(K(context, T, G, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f16604s0) {
            return context;
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (!configuration3.equals(configuration4)) {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f10 = configuration3.fontScale;
                float f11 = configuration4.fontScale;
                if (f10 != f11) {
                    configuration.fontScale = f11;
                }
                int i12 = configuration3.mcc;
                int i13 = configuration4.mcc;
                if (i12 != i13) {
                    configuration.mcc = i13;
                }
                int i14 = configuration3.mnc;
                int i15 = configuration4.mnc;
                if (i14 != i15) {
                    configuration.mnc = i15;
                }
                f.a(configuration3, configuration4, configuration);
                int i16 = configuration3.touchscreen;
                int i17 = configuration4.touchscreen;
                if (i16 != i17) {
                    configuration.touchscreen = i17;
                }
                int i18 = configuration3.keyboard;
                int i19 = configuration4.keyboard;
                if (i18 != i19) {
                    configuration.keyboard = i19;
                }
                int i20 = configuration3.keyboardHidden;
                int i21 = configuration4.keyboardHidden;
                if (i20 != i21) {
                    configuration.keyboardHidden = i21;
                }
                int i22 = configuration3.navigation;
                int i23 = configuration4.navigation;
                if (i22 != i23) {
                    configuration.navigation = i23;
                }
                int i24 = configuration3.navigationHidden;
                int i25 = configuration4.navigationHidden;
                if (i24 != i25) {
                    configuration.navigationHidden = i25;
                }
                int i26 = configuration3.orientation;
                int i27 = configuration4.orientation;
                if (i26 != i27) {
                    configuration.orientation = i27;
                }
                int i28 = configuration3.screenLayout & 15;
                int i29 = configuration4.screenLayout & 15;
                if (i28 != i29) {
                    configuration.screenLayout |= i29;
                }
                int i30 = configuration3.screenLayout & 192;
                int i31 = configuration4.screenLayout & 192;
                if (i30 != i31) {
                    configuration.screenLayout |= i31;
                }
                int i32 = configuration3.screenLayout & 48;
                int i33 = configuration4.screenLayout & 48;
                if (i32 != i33) {
                    configuration.screenLayout |= i33;
                }
                int i34 = configuration3.screenLayout & 768;
                int i35 = configuration4.screenLayout & 768;
                if (i34 != i35) {
                    configuration.screenLayout |= i35;
                }
                int i36 = configuration3.colorMode & 3;
                int i37 = configuration4.colorMode & 3;
                if (i36 != i37) {
                    configuration.colorMode |= i37;
                }
                int i38 = configuration3.colorMode & 12;
                int i39 = configuration4.colorMode & 12;
                if (i38 != i39) {
                    configuration.colorMode |= i39;
                }
                int i40 = configuration3.uiMode & 15;
                int i41 = configuration4.uiMode & 15;
                if (i40 != i41) {
                    configuration.uiMode |= i41;
                }
                int i42 = configuration3.uiMode & 48;
                int i43 = configuration4.uiMode & 48;
                if (i42 != i43) {
                    configuration.uiMode |= i43;
                }
                int i44 = configuration3.screenWidthDp;
                int i45 = configuration4.screenWidthDp;
                if (i44 != i45) {
                    configuration.screenWidthDp = i45;
                }
                int i46 = configuration3.screenHeightDp;
                int i47 = configuration4.screenHeightDp;
                if (i46 != i47) {
                    configuration.screenHeightDp = i47;
                }
                int i48 = configuration3.smallestScreenWidthDp;
                int i49 = configuration4.smallestScreenWidthDp;
                if (i48 != i49) {
                    configuration.smallestScreenWidthDp = i49;
                }
                int i50 = configuration3.densityDpi;
                int i51 = configuration4.densityDpi;
                if (i50 != i51) {
                    configuration.densityDpi = i51;
                }
            }
        } else {
            configuration = null;
        }
        Configuration K = K(context, T, G, configuration, true);
        m.c cVar = new m.c(context, 2132017922);
        cVar.a(K);
        if (context.getTheme() != null) {
            z10 = true;
            if (z10) {
                Resources.Theme theme = cVar.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    l0.j.a(theme);
                } else {
                    synchronized (l0.i.f22024a) {
                        if (!l0.i.f22026c) {
                            try {
                                Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                                l0.i.f22025b = declaredMethod;
                                declaredMethod.setAccessible(true);
                            } catch (NoSuchMethodException e10) {
                                Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e10);
                            }
                            l0.i.f22026c = true;
                        }
                        Method method = l0.i.f22025b;
                        if (method != null) {
                            try {
                                method.invoke(theme, new Object[0]);
                            } catch (IllegalAccessException | InvocationTargetException e11) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e11);
                                l0.i.f22025b = null;
                            }
                        }
                    }
                }
            }
            return cVar;
        }
        z10 = false;
        if (z10) {
        }
        return cVar;
    }

    @Override // i.f
    public final <T extends View> T e(int i10) {
        N();
        return (T) this.f16622t.findViewById(i10);
    }

    @Override // i.f
    public final Context f() {
        return this.f16621s;
    }

    @Override // i.f
    public final b g() {
        return new b();
    }

    @Override // i.f
    public final int h() {
        return this.f16607b0;
    }

    @Override // i.f
    public final MenuInflater i() {
        Context context;
        if (this.f16625x == null) {
            S();
            i.a aVar = this.f16624w;
            if (aVar != null) {
                context = aVar.e();
            } else {
                context = this.f16621s;
            }
            this.f16625x = new m.f(context);
        }
        return this.f16625x;
    }

    @Override // i.f
    public final i.a j() {
        S();
        return this.f16624w;
    }

    @Override // i.f
    public final void k() {
        LayoutInflater from = LayoutInflater.from(this.f16621s);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof g)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // i.f
    public final void l() {
        if (this.f16624w != null) {
            S();
            if (!this.f16624w.f()) {
                this.f16612i0 |= 1;
                if (!this.f16611h0) {
                    View decorView = this.f16622t.getDecorView();
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.d.m(decorView, this.f16613j0);
                    this.f16611h0 = true;
                }
            }
        }
    }

    @Override // i.f
    public final void n(Configuration configuration) {
        if (this.O && this.I) {
            S();
            i.a aVar = this.f16624w;
            if (aVar != null) {
                aVar.g();
            }
        }
        androidx.appcompat.widget.i a10 = androidx.appcompat.widget.i.a();
        Context context = this.f16621s;
        synchronized (a10) {
            androidx.appcompat.widget.p0 p0Var = a10.f2584a;
            synchronized (p0Var) {
                w.e<WeakReference<Drawable.ConstantState>> eVar = p0Var.f2670b.get(context);
                if (eVar != null) {
                    eVar.b();
                }
            }
        }
        this.f16606a0 = new Configuration(this.f16621s.getResources().getConfiguration());
        E(false, false);
    }

    @Override // i.f
    public final void o() {
        String str;
        this.X = true;
        E(false, true);
        O();
        Object obj = this.f16620r;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = h0.h.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                i.a aVar = this.f16624w;
                if (aVar == null) {
                    this.f16614k0 = true;
                } else {
                    aVar.l(true);
                }
            }
            synchronized (i.f.f16600p) {
                i.f.v(this);
                i.f.f16599i.add(new WeakReference<>(this));
            }
        }
        this.f16606a0 = new Configuration(this.f16621s.getResources().getConfiguration());
        this.Y = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0112, code lost:
    
        if (r10.equals("ImageButton") == false) goto L80;
     */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View view2;
        if (this.f16617n0 == null) {
            int[] iArr = mp.t.J;
            Context context2 = this.f16621s;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                this.f16617n0 = new p();
            } else {
                try {
                    this.f16617n0 = (p) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    this.f16617n0 = new p();
                }
            }
        }
        p pVar = this.f16617n0;
        int i10 = f1.f2559a;
        pVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mp.t.Z, 0, 0);
        char c10 = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context cVar = (resourceId == 0 || ((context instanceof m.c) && ((m.c) context).f22952a == resourceId)) ? context : new m.c(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c10 = '\t';
                    break;
                }
                c10 = 65535;
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c10 = '\n';
                    break;
                }
                c10 = 65535;
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c10 = 11;
                    break;
                }
                c10 = 65535;
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c10 = '\f';
                    break;
                }
                c10 = 65535;
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c10 = '\r';
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        View view3 = null;
        switch (c10) {
            case 0:
                view2 = new androidx.appcompat.widget.r(cVar, attributeSet);
                break;
            case 1:
                view2 = new androidx.appcompat.widget.f(cVar, attributeSet);
                break;
            case 2:
                view2 = new androidx.appcompat.widget.o(cVar, attributeSet);
                break;
            case 3:
                AppCompatTextView e10 = pVar.e(cVar, attributeSet);
                pVar.g(e10, str);
                view2 = e10;
                break;
            case 4:
                view2 = new androidx.appcompat.widget.m(cVar, attributeSet);
                break;
            case 5:
                view2 = new androidx.appcompat.widget.t(cVar, attributeSet);
                break;
            case 6:
                view2 = new w(cVar, attributeSet, com.uniqlo.sg.catalogue.R.attr.spinnerStyle);
                break;
            case 7:
                AppCompatRadioButton d5 = pVar.d(cVar, attributeSet);
                pVar.g(d5, str);
                view2 = d5;
                break;
            case '\b':
                view2 = new a0(cVar, attributeSet);
                break;
            case '\t':
                view2 = new AppCompatImageView(cVar, attributeSet);
                break;
            case '\n':
                androidx.appcompat.widget.d a10 = pVar.a(cVar, attributeSet);
                pVar.g(a10, str);
                view2 = a10;
                break;
            case 11:
                AppCompatCheckBox c11 = pVar.c(cVar, attributeSet);
                pVar.g(c11, str);
                view2 = c11;
                break;
            case '\f':
                view2 = new androidx.appcompat.widget.j(cVar, attributeSet);
                break;
            case '\r':
                AppCompatButton b9 = pVar.b(cVar, attributeSet);
                pVar.g(b9, str);
                view2 = b9;
                break;
            default:
                view2 = null;
                break;
        }
        if (view2 == null && context != cVar) {
            Object[] objArr = pVar.f16677a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = cVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i11 = 0;
                    while (true) {
                        String[] strArr = p.f16676g;
                        if (i11 < 3) {
                            View f10 = pVar.f(cVar, str, strArr[i11]);
                            if (f10 != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view3 = f10;
                            } else {
                                i11++;
                            }
                        }
                    }
                } else {
                    View f11 = pVar.f(cVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view3 = f11;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            view2 = view3;
        }
        if (view2 != null) {
            Context context3 = view2.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.c.a(view2)) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, p.f16672c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        view2.setOnClickListener(new p.a(view2, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = cVar.obtainStyledAttributes(attributeSet, p.f16673d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z10 = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                    new d0().e(view2, Boolean.valueOf(z10));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = cVar.obtainStyledAttributes(attributeSet, p.f16674e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    e0.n(view2, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = cVar.obtainStyledAttributes(attributeSet, p.f16675f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z11 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap<View, p0> weakHashMap3 = e0.f32846a;
                    new v0.a0().e(view2, Boolean.valueOf(z11));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // i.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        i.a aVar;
        k kVar;
        i iVar;
        if (this.f16620r instanceof Activity) {
            synchronized (i.f.f16600p) {
                i.f.v(this);
            }
        }
        if (this.f16611h0) {
            this.f16622t.getDecorView().removeCallbacks(this.f16613j0);
        }
        this.Z = true;
        if (this.f16607b0 != -100) {
            Object obj = this.f16620r;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f16602q0.put(this.f16620r.getClass().getName(), Integer.valueOf(this.f16607b0));
                aVar = this.f16624w;
                if (aVar != null) {
                    aVar.h();
                }
                kVar = this.f16610f0;
                if (kVar != null) {
                    kVar.a();
                }
                iVar = this.g0;
                if (iVar == null) {
                    iVar.a();
                    return;
                }
                return;
            }
        }
        f16602q0.remove(this.f16620r.getClass().getName());
        aVar = this.f16624w;
        if (aVar != null) {
        }
        kVar = this.f16610f0;
        if (kVar != null) {
        }
        iVar = this.g0;
        if (iVar == null) {
        }
    }

    @Override // i.f
    public final void q() {
        N();
    }

    @Override // i.f
    public final void r() {
        S();
        i.a aVar = this.f16624w;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    @Override // i.f
    public final void t() {
        E(true, false);
    }

    @Override // i.f
    public final void u() {
        S();
        i.a aVar = this.f16624w;
        if (aVar != null) {
            aVar.o(false);
        }
    }

    @Override // i.f
    public final boolean w(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i10 = 108;
        } else if (i10 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i10 = 109;
        }
        if (this.S && i10 == 108) {
            return false;
        }
        if (this.O && i10 == 1) {
            this.O = false;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 5) {
                    if (i10 != 10) {
                        if (i10 != 108) {
                            if (i10 != 109) {
                                return this.f16622t.requestFeature(i10);
                            }
                            Y();
                            this.P = true;
                            return true;
                        }
                        Y();
                        this.O = true;
                        return true;
                    }
                    Y();
                    this.Q = true;
                    return true;
                }
                Y();
                this.N = true;
                return true;
            }
            Y();
            this.M = true;
            return true;
        }
        Y();
        this.S = true;
        return true;
    }

    @Override // i.f
    public final void x(int i10) {
        N();
        ViewGroup viewGroup = (ViewGroup) this.J.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f16621s).inflate(i10, viewGroup);
        this.u.a(this.f16622t.getCallback());
    }

    @Override // i.f
    public final void y(View view) {
        N();
        ViewGroup viewGroup = (ViewGroup) this.J.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.u.a(this.f16622t.getCallback());
    }

    @Override // i.f
    public final void z(View view, ViewGroup.LayoutParams layoutParams) {
        N();
        ViewGroup viewGroup = (ViewGroup) this.J.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.u.a(this.f16622t.getCallback());
    }

    @Override // i.f
    public final void s() {
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
