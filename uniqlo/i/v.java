package i;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c0;
import i.a;
import i.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m.a;
import v0.e0;
import v0.p0;
import v0.r0;
import v0.s0;

/* compiled from: WindowDecorActionBar.java */
/* loaded from: classes.dex */
public final class v extends i.a implements ActionBarOverlayLayout.d {

    /* renamed from: a, reason: collision with root package name */
    public Context f16713a;

    /* renamed from: b, reason: collision with root package name */
    public Context f16714b;

    /* renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f16715c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f16716d;

    /* renamed from: e, reason: collision with root package name */
    public c0 f16717e;

    /* renamed from: f, reason: collision with root package name */
    public ActionBarContextView f16718f;

    /* renamed from: g, reason: collision with root package name */
    public final View f16719g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public d f16720i;

    /* renamed from: j, reason: collision with root package name */
    public d f16721j;

    /* renamed from: k, reason: collision with root package name */
    public a.InterfaceC0305a f16722k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16723l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<a.b> f16724m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16725n;

    /* renamed from: o, reason: collision with root package name */
    public int f16726o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16727p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16728q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16729r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16730s;

    /* renamed from: t, reason: collision with root package name */
    public m.g f16731t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f16732v;

    /* renamed from: w, reason: collision with root package name */
    public final a f16733w;

    /* renamed from: x, reason: collision with root package name */
    public final b f16734x;

    /* renamed from: y, reason: collision with root package name */
    public final c f16735y;

    /* renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f16712z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    public class a extends r0 {
        public a() {
        }

        @Override // v0.q0
        public final void c() {
            View view;
            v vVar = v.this;
            if (vVar.f16727p && (view = vVar.f16719g) != null) {
                view.setTranslationY(0.0f);
                vVar.f16716d.setTranslationY(0.0f);
            }
            vVar.f16716d.setVisibility(8);
            vVar.f16716d.setTransitioning(false);
            vVar.f16731t = null;
            a.InterfaceC0305a interfaceC0305a = vVar.f16722k;
            if (interfaceC0305a != null) {
                interfaceC0305a.a(vVar.f16721j);
                vVar.f16721j = null;
                vVar.f16722k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = vVar.f16715c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.h.c(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    public class b extends r0 {
        public b() {
        }

        @Override // v0.q0
        public final void c() {
            v vVar = v.this;
            vVar.f16731t = null;
            vVar.f16716d.requestLayout();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    public class c implements s0 {
        public c() {
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    public class d extends m.a implements f.a {

        /* renamed from: c, reason: collision with root package name */
        public final Context f16739c;

        /* renamed from: d, reason: collision with root package name */
        public final androidx.appcompat.view.menu.f f16740d;

        /* renamed from: e, reason: collision with root package name */
        public a.InterfaceC0305a f16741e;

        /* renamed from: f, reason: collision with root package name */
        public WeakReference<View> f16742f;

        public d(Context context, g.e eVar) {
            this.f16739c = context;
            this.f16741e = eVar;
            androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
            fVar.f2224l = 1;
            this.f16740d = fVar;
            fVar.f2218e = this;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
            a.InterfaceC0305a interfaceC0305a = this.f16741e;
            if (interfaceC0305a != null) {
                return interfaceC0305a.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(@NonNull androidx.appcompat.view.menu.f fVar) {
            if (this.f16741e == null) {
                return;
            }
            i();
            androidx.appcompat.widget.c cVar = v.this.f16718f.f2494d;
            if (cVar != null) {
                cVar.l();
            }
        }

        @Override // m.a
        public final void c() {
            v vVar = v.this;
            if (vVar.f16720i != this) {
                return;
            }
            if (!(!vVar.f16728q)) {
                vVar.f16721j = this;
                vVar.f16722k = this.f16741e;
            } else {
                this.f16741e.a(this);
            }
            this.f16741e = null;
            vVar.s(false);
            ActionBarContextView actionBarContextView = vVar.f16718f;
            if (actionBarContextView.f2307s == null) {
                actionBarContextView.h();
            }
            vVar.f16715c.setHideOnContentScrollEnabled(vVar.f16732v);
            vVar.f16720i = null;
        }

        @Override // m.a
        public final View d() {
            WeakReference<View> weakReference = this.f16742f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // m.a
        public final androidx.appcompat.view.menu.f e() {
            return this.f16740d;
        }

        @Override // m.a
        public final MenuInflater f() {
            return new m.f(this.f16739c);
        }

        @Override // m.a
        public final CharSequence g() {
            return v.this.f16718f.getSubtitle();
        }

        @Override // m.a
        public final CharSequence h() {
            return v.this.f16718f.getTitle();
        }

        @Override // m.a
        public final void i() {
            if (v.this.f16720i != this) {
                return;
            }
            androidx.appcompat.view.menu.f fVar = this.f16740d;
            fVar.w();
            try {
                this.f16741e.d(this, fVar);
            } finally {
                fVar.v();
            }
        }

        @Override // m.a
        public final boolean j() {
            return v.this.f16718f.A;
        }

        @Override // m.a
        public final void k(View view) {
            v.this.f16718f.setCustomView(view);
            this.f16742f = new WeakReference<>(view);
        }

        @Override // m.a
        public final void l(int i10) {
            m(v.this.f16713a.getResources().getString(i10));
        }

        @Override // m.a
        public final void m(CharSequence charSequence) {
            v.this.f16718f.setSubtitle(charSequence);
        }

        @Override // m.a
        public final void n(int i10) {
            o(v.this.f16713a.getResources().getString(i10));
        }

        @Override // m.a
        public final void o(CharSequence charSequence) {
            v.this.f16718f.setTitle(charSequence);
        }

        @Override // m.a
        public final void p(boolean z10) {
            this.f22950b = z10;
            v.this.f16718f.setTitleOptional(z10);
        }
    }

    public v(Activity activity, boolean z10) {
        new ArrayList();
        this.f16724m = new ArrayList<>();
        this.f16726o = 0;
        this.f16727p = true;
        this.f16730s = true;
        this.f16733w = new a();
        this.f16734x = new b();
        this.f16735y = new c();
        View decorView = activity.getWindow().getDecorView();
        t(decorView);
        if (z10) {
            return;
        }
        this.f16719g = decorView.findViewById(R.id.content);
    }

    @Override // i.a
    public final boolean b() {
        c0 c0Var = this.f16717e;
        if (c0Var != null && c0Var.j()) {
            this.f16717e.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // i.a
    public final void c(boolean z10) {
        if (z10 == this.f16723l) {
            return;
        }
        this.f16723l = z10;
        ArrayList<a.b> arrayList = this.f16724m;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // i.a
    public final int d() {
        return this.f16717e.p();
    }

    @Override // i.a
    public final Context e() {
        if (this.f16714b == null) {
            TypedValue typedValue = new TypedValue();
            this.f16713a.getTheme().resolveAttribute(com.uniqlo.sg.catalogue.R.attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f16714b = new ContextThemeWrapper(this.f16713a, i10);
            } else {
                this.f16714b = this.f16713a;
            }
        }
        return this.f16714b;
    }

    @Override // i.a
    public final void g() {
        u(this.f16713a.getResources().getBoolean(com.uniqlo.sg.catalogue.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // i.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        int i11;
        d dVar = this.f16720i;
        if (dVar == null || (fVar = dVar.f16740d) == null) {
            return false;
        }
        if (keyEvent != null) {
            i11 = keyEvent.getDeviceId();
        } else {
            i11 = -1;
        }
        boolean z10 = true;
        if (KeyCharacterMap.load(i11).getKeyboardType() == 1) {
            z10 = false;
        }
        fVar.setQwertyMode(z10);
        return fVar.performShortcut(i10, keyEvent, 0);
    }

    @Override // i.a
    public final void l(boolean z10) {
        if (!this.h) {
            m(z10);
        }
    }

    @Override // i.a
    public final void m(boolean z10) {
        int i10;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        int p10 = this.f16717e.p();
        this.h = true;
        this.f16717e.k((i10 & 4) | ((-5) & p10));
    }

    @Override // i.a
    public final void n() {
        this.f16717e.k((this.f16717e.p() & (-3)) | 2);
    }

    @Override // i.a
    public final void o(boolean z10) {
        m.g gVar;
        this.u = z10;
        if (!z10 && (gVar = this.f16731t) != null) {
            gVar.a();
        }
    }

    @Override // i.a
    public final void p(String str) {
        this.f16717e.setTitle(str);
    }

    @Override // i.a
    public final void q(CharSequence charSequence) {
        this.f16717e.setWindowTitle(charSequence);
    }

    @Override // i.a
    public final m.a r(g.e eVar) {
        d dVar = this.f16720i;
        if (dVar != null) {
            dVar.c();
        }
        this.f16715c.setHideOnContentScrollEnabled(false);
        this.f16718f.h();
        d dVar2 = new d(this.f16718f.getContext(), eVar);
        androidx.appcompat.view.menu.f fVar = dVar2.f16740d;
        fVar.w();
        try {
            if (dVar2.f16741e.b(dVar2, fVar)) {
                this.f16720i = dVar2;
                dVar2.i();
                this.f16718f.f(dVar2);
                s(true);
                return dVar2;
            }
            return null;
        } finally {
            fVar.v();
        }
    }

    public final void s(boolean z10) {
        p0 o10;
        p0 e10;
        long j10;
        if (z10) {
            if (!this.f16729r) {
                this.f16729r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f16715c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                v(false);
            }
        } else if (this.f16729r) {
            this.f16729r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f16715c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            v(false);
        }
        ActionBarContainer actionBarContainer = this.f16716d;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.g.c(actionBarContainer)) {
            if (z10) {
                e10 = this.f16717e.o(4, 100L);
                o10 = this.f16718f.e(0, 200L);
            } else {
                o10 = this.f16717e.o(0, 200L);
                e10 = this.f16718f.e(8, 100L);
            }
            m.g gVar = new m.g();
            ArrayList<p0> arrayList = gVar.f23002a;
            arrayList.add(e10);
            View view = e10.f32877a.get();
            if (view != null) {
                j10 = view.animate().getDuration();
            } else {
                j10 = 0;
            }
            View view2 = o10.f32877a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j10);
            }
            arrayList.add(o10);
            gVar.b();
            return;
        }
        if (z10) {
            this.f16717e.setVisibility(4);
            this.f16718f.setVisibility(0);
        } else {
            this.f16717e.setVisibility(0);
            this.f16718f.setVisibility(8);
        }
    }

    public final void t(View view) {
        String str;
        c0 wrapper;
        boolean z10;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.uniqlo.sg.catalogue.R.id.decor_content_parent);
        this.f16715c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.uniqlo.sg.catalogue.R.id.action_bar);
        if (findViewById instanceof c0) {
            wrapper = (c0) findViewById;
        } else if (findViewById instanceof Toolbar) {
            wrapper = ((Toolbar) findViewById).getWrapper();
        } else {
            if (findViewById != null) {
                str = findViewById.getClass().getSimpleName();
            } else {
                str = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
        }
        this.f16717e = wrapper;
        this.f16718f = (ActionBarContextView) view.findViewById(com.uniqlo.sg.catalogue.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.uniqlo.sg.catalogue.R.id.action_bar_container);
        this.f16716d = actionBarContainer;
        c0 c0Var = this.f16717e;
        if (c0Var != null && this.f16718f != null && actionBarContainer != null) {
            this.f16713a = c0Var.getContext();
            if ((this.f16717e.p() & 4) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.h = true;
            }
            Context context = this.f16713a;
            if (context.getApplicationInfo().targetSdkVersion < 14) {
            }
            this.f16717e.i();
            u(context.getResources().getBoolean(com.uniqlo.sg.catalogue.R.bool.abc_action_bar_embed_tabs));
            TypedArray obtainStyledAttributes = this.f16713a.obtainStyledAttributes(null, mp.t.A, com.uniqlo.sg.catalogue.R.attr.actionBarStyle, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f16715c;
                if (actionBarOverlayLayout2.f2322p) {
                    this.f16732v = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.f16716d;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.i.s(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalStateException(v.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void u(boolean z10) {
        this.f16725n = z10;
        if (!z10) {
            this.f16717e.l();
            this.f16716d.setTabContainer(null);
        } else {
            this.f16716d.setTabContainer(null);
            this.f16717e.l();
        }
        this.f16717e.n();
        c0 c0Var = this.f16717e;
        boolean z11 = this.f16725n;
        c0Var.s(false);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f16715c;
        boolean z12 = this.f16725n;
        actionBarOverlayLayout.setHasNonEmbeddedTabs(false);
    }

    public final void v(boolean z10) {
        boolean z11;
        boolean z12 = this.f16728q;
        if (this.f16729r || !z12) {
            z11 = true;
        } else {
            z11 = false;
        }
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        View view = this.f16719g;
        final c cVar = this.f16735y;
        if (z11) {
            if (!this.f16730s) {
                this.f16730s = true;
                m.g gVar = this.f16731t;
                if (gVar != null) {
                    gVar.a();
                }
                this.f16716d.setVisibility(0);
                int i10 = this.f16726o;
                b bVar = this.f16734x;
                if (i10 == 0 && (this.u || z10)) {
                    this.f16716d.setTranslationY(0.0f);
                    float f10 = -this.f16716d.getHeight();
                    if (z10) {
                        this.f16716d.getLocationInWindow(new int[]{0, 0});
                        f10 -= r12[1];
                    }
                    this.f16716d.setTranslationY(f10);
                    m.g gVar2 = new m.g();
                    p0 a10 = e0.a(this.f16716d);
                    a10.e(0.0f);
                    final View view2 = a10.f32877a.get();
                    if (view2 != null) {
                        if (cVar != null) {
                            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener(cVar, view2) { // from class: v0.n0

                                /* renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ s0 f32874a;

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    ((View) i.v.this.f16716d.getParent()).invalidate();
                                }
                            };
                        }
                        p0.a.a(view2.animate(), animatorUpdateListener);
                    }
                    boolean z13 = gVar2.f23006e;
                    ArrayList<p0> arrayList = gVar2.f23002a;
                    if (!z13) {
                        arrayList.add(a10);
                    }
                    if (this.f16727p && view != null) {
                        view.setTranslationY(f10);
                        p0 a11 = e0.a(view);
                        a11.e(0.0f);
                        if (!gVar2.f23006e) {
                            arrayList.add(a11);
                        }
                    }
                    DecelerateInterpolator decelerateInterpolator = A;
                    boolean z14 = gVar2.f23006e;
                    if (!z14) {
                        gVar2.f23004c = decelerateInterpolator;
                    }
                    if (!z14) {
                        gVar2.f23003b = 250L;
                    }
                    if (!z14) {
                        gVar2.f23005d = bVar;
                    }
                    this.f16731t = gVar2;
                    gVar2.b();
                } else {
                    this.f16716d.setAlpha(1.0f);
                    this.f16716d.setTranslationY(0.0f);
                    if (this.f16727p && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    bVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.f16715c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.h.c(actionBarOverlayLayout);
                    return;
                }
                return;
            }
            return;
        }
        if (this.f16730s) {
            this.f16730s = false;
            m.g gVar3 = this.f16731t;
            if (gVar3 != null) {
                gVar3.a();
            }
            int i11 = this.f16726o;
            a aVar = this.f16733w;
            if (i11 == 0 && (this.u || z10)) {
                this.f16716d.setAlpha(1.0f);
                this.f16716d.setTransitioning(true);
                m.g gVar4 = new m.g();
                float f11 = -this.f16716d.getHeight();
                if (z10) {
                    this.f16716d.getLocationInWindow(new int[]{0, 0});
                    f11 -= r12[1];
                }
                p0 a12 = e0.a(this.f16716d);
                a12.e(f11);
                final View view3 = a12.f32877a.get();
                if (view3 != null) {
                    if (cVar != null) {
                        animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener(cVar, view3) { // from class: v0.n0

                            /* renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ s0 f32874a;

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                ((View) i.v.this.f16716d.getParent()).invalidate();
                            }
                        };
                    }
                    p0.a.a(view3.animate(), animatorUpdateListener);
                }
                boolean z15 = gVar4.f23006e;
                ArrayList<p0> arrayList2 = gVar4.f23002a;
                if (!z15) {
                    arrayList2.add(a12);
                }
                if (this.f16727p && view != null) {
                    p0 a13 = e0.a(view);
                    a13.e(f11);
                    if (!gVar4.f23006e) {
                        arrayList2.add(a13);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f16712z;
                boolean z16 = gVar4.f23006e;
                if (!z16) {
                    gVar4.f23004c = accelerateInterpolator;
                }
                if (!z16) {
                    gVar4.f23003b = 250L;
                }
                if (!z16) {
                    gVar4.f23005d = aVar;
                }
                this.f16731t = gVar4;
                gVar4.b();
                return;
            }
            aVar.c();
        }
    }

    public v(Dialog dialog) {
        new ArrayList();
        this.f16724m = new ArrayList<>();
        this.f16726o = 0;
        this.f16727p = true;
        this.f16730s = true;
        this.f16733w = new a();
        this.f16734x = new b();
        this.f16735y = new c();
        t(dialog.getWindow().getDecorView());
    }
}
