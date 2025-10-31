package androidx.media3.common;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import xd.g0;
import xd.n0;
import xd.t;

/* compiled from: TrackSelectionParameters.java */
/* loaded from: classes.dex */
public class w implements d {
    public static final w I = new w(new a());
    public static final String J = d2.y.G(1);
    public static final String K = d2.y.G(2);
    public static final String L = d2.y.G(3);
    public static final String M = d2.y.G(4);
    public static final String N = d2.y.G(5);
    public static final String O = d2.y.G(6);
    public static final String P = d2.y.G(7);
    public static final String Q = d2.y.G(8);
    public static final String R = d2.y.G(9);
    public static final String S = d2.y.G(10);
    public static final String T = d2.y.G(11);
    public static final String U = d2.y.G(12);
    public static final String V = d2.y.G(13);
    public static final String W = d2.y.G(14);
    public static final String X = d2.y.G(15);
    public static final String Y = d2.y.G(16);
    public static final String Z = d2.y.G(17);

    /* renamed from: a0, reason: collision with root package name */
    public static final String f4262a0 = d2.y.G(18);

    /* renamed from: b0, reason: collision with root package name */
    public static final String f4263b0 = d2.y.G(19);

    /* renamed from: c0, reason: collision with root package name */
    public static final String f4264c0 = d2.y.G(20);

    /* renamed from: d0, reason: collision with root package name */
    public static final String f4265d0 = d2.y.G(21);
    public static final String e0 = d2.y.G(22);

    /* renamed from: f0, reason: collision with root package name */
    public static final String f4266f0 = d2.y.G(23);
    public static final String g0 = d2.y.G(24);

    /* renamed from: h0, reason: collision with root package name */
    public static final String f4267h0 = d2.y.G(25);

    /* renamed from: i0, reason: collision with root package name */
    public static final String f4268i0 = d2.y.G(26);
    public final xd.t<String> A;
    public final int B;
    public final int C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final xd.u<u, v> G;
    public final xd.x<Integer> H;

    /* renamed from: a, reason: collision with root package name */
    public final int f4269a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4270b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4271c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4272d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4273e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4274f;

    /* renamed from: i, reason: collision with root package name */
    public final int f4275i;

    /* renamed from: p, reason: collision with root package name */
    public final int f4276p;

    /* renamed from: q, reason: collision with root package name */
    public final int f4277q;

    /* renamed from: r, reason: collision with root package name */
    public final int f4278r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f4279s;

    /* renamed from: t, reason: collision with root package name */
    public final xd.t<String> f4280t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final xd.t<String> f4281v;

    /* renamed from: w, reason: collision with root package name */
    public final int f4282w;

    /* renamed from: x, reason: collision with root package name */
    public final int f4283x;

    /* renamed from: y, reason: collision with root package name */
    public final int f4284y;

    /* renamed from: z, reason: collision with root package name */
    public final xd.t<String> f4285z;

    public w(a aVar) {
        this.f4269a = aVar.f4286a;
        this.f4270b = aVar.f4287b;
        this.f4271c = aVar.f4288c;
        this.f4272d = aVar.f4289d;
        this.f4273e = aVar.f4290e;
        this.f4274f = aVar.f4291f;
        this.f4275i = aVar.f4292g;
        this.f4276p = aVar.h;
        this.f4277q = aVar.f4293i;
        this.f4278r = aVar.f4294j;
        this.f4279s = aVar.f4295k;
        this.f4280t = aVar.f4296l;
        this.u = aVar.f4297m;
        this.f4281v = aVar.f4298n;
        this.f4282w = aVar.f4299o;
        this.f4283x = aVar.f4300p;
        this.f4284y = aVar.f4301q;
        this.f4285z = aVar.f4302r;
        this.A = aVar.f4303s;
        this.B = aVar.f4304t;
        this.C = aVar.u;
        this.D = aVar.f4305v;
        this.E = aVar.f4306w;
        this.F = aVar.f4307x;
        this.G = xd.u.d(aVar.f4308y);
        this.H = xd.x.r(aVar.f4309z);
    }

    public a a() {
        return new a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f4269a == wVar.f4269a && this.f4270b == wVar.f4270b && this.f4271c == wVar.f4271c && this.f4272d == wVar.f4272d && this.f4273e == wVar.f4273e && this.f4274f == wVar.f4274f && this.f4275i == wVar.f4275i && this.f4276p == wVar.f4276p && this.f4279s == wVar.f4279s && this.f4277q == wVar.f4277q && this.f4278r == wVar.f4278r && this.f4280t.equals(wVar.f4280t) && this.u == wVar.u && this.f4281v.equals(wVar.f4281v) && this.f4282w == wVar.f4282w && this.f4283x == wVar.f4283x && this.f4284y == wVar.f4284y && this.f4285z.equals(wVar.f4285z) && this.A.equals(wVar.A) && this.B == wVar.B && this.C == wVar.C && this.D == wVar.D && this.E == wVar.E && this.F == wVar.F) {
            xd.u<u, v> uVar = this.G;
            uVar.getClass();
            if (g0.a(uVar, wVar.G) && this.H.equals(wVar.H)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.H.hashCode() + ((this.G.hashCode() + ((((((((((((this.A.hashCode() + ((this.f4285z.hashCode() + ((((((((this.f4281v.hashCode() + ((((this.f4280t.hashCode() + ((((((((((((((((((((((this.f4269a + 31) * 31) + this.f4270b) * 31) + this.f4271c) * 31) + this.f4272d) * 31) + this.f4273e) * 31) + this.f4274f) * 31) + this.f4275i) * 31) + this.f4276p) * 31) + (this.f4279s ? 1 : 0)) * 31) + this.f4277q) * 31) + this.f4278r) * 31)) * 31) + this.u) * 31)) * 31) + this.f4282w) * 31) + this.f4283x) * 31) + this.f4284y) * 31)) * 31)) * 31) + this.B) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31)) * 31);
    }

    /* compiled from: TrackSelectionParameters.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f4286a;

        /* renamed from: b, reason: collision with root package name */
        public int f4287b;

        /* renamed from: c, reason: collision with root package name */
        public int f4288c;

        /* renamed from: d, reason: collision with root package name */
        public int f4289d;

        /* renamed from: e, reason: collision with root package name */
        public int f4290e;

        /* renamed from: f, reason: collision with root package name */
        public int f4291f;

        /* renamed from: g, reason: collision with root package name */
        public int f4292g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f4293i;

        /* renamed from: j, reason: collision with root package name */
        public int f4294j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f4295k;

        /* renamed from: l, reason: collision with root package name */
        public xd.t<String> f4296l;

        /* renamed from: m, reason: collision with root package name */
        public int f4297m;

        /* renamed from: n, reason: collision with root package name */
        public xd.t<String> f4298n;

        /* renamed from: o, reason: collision with root package name */
        public int f4299o;

        /* renamed from: p, reason: collision with root package name */
        public int f4300p;

        /* renamed from: q, reason: collision with root package name */
        public int f4301q;

        /* renamed from: r, reason: collision with root package name */
        public xd.t<String> f4302r;

        /* renamed from: s, reason: collision with root package name */
        public xd.t<String> f4303s;

        /* renamed from: t, reason: collision with root package name */
        public int f4304t;
        public int u;

        /* renamed from: v, reason: collision with root package name */
        public boolean f4305v;

        /* renamed from: w, reason: collision with root package name */
        public boolean f4306w;

        /* renamed from: x, reason: collision with root package name */
        public boolean f4307x;

        /* renamed from: y, reason: collision with root package name */
        public HashMap<u, v> f4308y;

        /* renamed from: z, reason: collision with root package name */
        public HashSet<Integer> f4309z;

        @Deprecated
        public a() {
            this.f4286a = a.e.API_PRIORITY_OTHER;
            this.f4287b = a.e.API_PRIORITY_OTHER;
            this.f4288c = a.e.API_PRIORITY_OTHER;
            this.f4289d = a.e.API_PRIORITY_OTHER;
            this.f4293i = a.e.API_PRIORITY_OTHER;
            this.f4294j = a.e.API_PRIORITY_OTHER;
            this.f4295k = true;
            t.b bVar = xd.t.f35504b;
            n0 n0Var = n0.f35468e;
            this.f4296l = n0Var;
            this.f4297m = 0;
            this.f4298n = n0Var;
            this.f4299o = 0;
            this.f4300p = a.e.API_PRIORITY_OTHER;
            this.f4301q = a.e.API_PRIORITY_OTHER;
            this.f4302r = n0Var;
            this.f4303s = n0Var;
            this.f4304t = 0;
            this.u = 0;
            this.f4305v = false;
            this.f4306w = false;
            this.f4307x = false;
            this.f4308y = new HashMap<>();
            this.f4309z = new HashSet<>();
        }

        public static n0 d(String[] strArr) {
            t.b bVar = xd.t.f35504b;
            t.a aVar = new t.a();
            for (String str : strArr) {
                str.getClass();
                aVar.b(d2.y.L(str));
            }
            return aVar.e();
        }

        public w a() {
            return new w(this);
        }

        public a b(int i10) {
            Iterator<v> it = this.f4308y.values().iterator();
            while (it.hasNext()) {
                if (it.next().f4260a.f4242c == i10) {
                    it.remove();
                }
            }
            return this;
        }

        public final void c(w wVar) {
            this.f4286a = wVar.f4269a;
            this.f4287b = wVar.f4270b;
            this.f4288c = wVar.f4271c;
            this.f4289d = wVar.f4272d;
            this.f4290e = wVar.f4273e;
            this.f4291f = wVar.f4274f;
            this.f4292g = wVar.f4275i;
            this.h = wVar.f4276p;
            this.f4293i = wVar.f4277q;
            this.f4294j = wVar.f4278r;
            this.f4295k = wVar.f4279s;
            this.f4296l = wVar.f4280t;
            this.f4297m = wVar.u;
            this.f4298n = wVar.f4281v;
            this.f4299o = wVar.f4282w;
            this.f4300p = wVar.f4283x;
            this.f4301q = wVar.f4284y;
            this.f4302r = wVar.f4285z;
            this.f4303s = wVar.A;
            this.f4304t = wVar.B;
            this.u = wVar.C;
            this.f4305v = wVar.D;
            this.f4306w = wVar.E;
            this.f4307x = wVar.F;
            this.f4309z = new HashSet<>(wVar.H);
            this.f4308y = new HashMap<>(wVar.G);
        }

        public a e() {
            this.u = -3;
            return this;
        }

        public a f(v vVar) {
            u uVar = vVar.f4260a;
            b(uVar.f4242c);
            this.f4308y.put(uVar, vVar);
            return this;
        }

        public a g(int i10) {
            this.f4309z.remove(Integer.valueOf(i10));
            return this;
        }

        public a h(int i10, int i11, boolean z10) {
            this.f4293i = i10;
            this.f4294j = i11;
            this.f4295k = z10;
            return this;
        }

        public void i(Context context, boolean z10) {
            Display display;
            Point point;
            String A;
            String[] split;
            DisplayManager displayManager;
            int i10 = d2.y.f11361a;
            if (i10 >= 17 && (displayManager = (DisplayManager) context.getSystemService("display")) != null) {
                display = displayManager.getDisplay(0);
            } else {
                display = null;
            }
            if (display == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.getClass();
                display = windowManager.getDefaultDisplay();
            }
            if (display.getDisplayId() == 0 && d2.y.J(context)) {
                if (i10 < 28) {
                    A = d2.y.A("sys.display-size");
                } else {
                    A = d2.y.A("vendor.display-size");
                }
                if (!TextUtils.isEmpty(A)) {
                    try {
                        split = A.trim().split("x", -1);
                    } catch (NumberFormatException unused) {
                    }
                    if (split.length == 2) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            point = new Point(parseInt, parseInt2);
                            h(point.x, point.y, z10);
                        }
                    }
                    d2.k.c("Util", "Invalid display size: " + A);
                }
                if ("Sony".equals(d2.y.f11363c) && d2.y.f11364d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                    point = new Point(3840, 2160);
                    h(point.x, point.y, z10);
                }
            }
            point = new Point();
            if (i10 >= 23) {
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            } else if (i10 >= 17) {
                display.getRealSize(point);
            } else {
                display.getSize(point);
            }
            h(point.x, point.y, z10);
        }

        public a(w wVar) {
            c(wVar);
        }

        /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r7v1, types: [int[], java.io.Serializable] */
        public a(Bundle bundle) {
            n0 a10;
            String str = w.O;
            w wVar = w.I;
            this.f4286a = bundle.getInt(str, wVar.f4269a);
            this.f4287b = bundle.getInt(w.P, wVar.f4270b);
            this.f4288c = bundle.getInt(w.Q, wVar.f4271c);
            this.f4289d = bundle.getInt(w.R, wVar.f4272d);
            this.f4290e = bundle.getInt(w.S, wVar.f4273e);
            this.f4291f = bundle.getInt(w.T, wVar.f4274f);
            this.f4292g = bundle.getInt(w.U, wVar.f4275i);
            this.h = bundle.getInt(w.V, wVar.f4276p);
            this.f4293i = bundle.getInt(w.W, wVar.f4277q);
            this.f4294j = bundle.getInt(w.X, wVar.f4278r);
            this.f4295k = bundle.getBoolean(w.Y, wVar.f4279s);
            this.f4296l = xd.t.r((String[]) wd.h.a(bundle.getStringArray(w.Z), new String[0]));
            this.f4297m = bundle.getInt(w.f4267h0, wVar.u);
            this.f4298n = d((String[]) wd.h.a(bundle.getStringArray(w.J), new String[0]));
            this.f4299o = bundle.getInt(w.K, wVar.f4282w);
            this.f4300p = bundle.getInt(w.f4262a0, wVar.f4283x);
            this.f4301q = bundle.getInt(w.f4263b0, wVar.f4284y);
            this.f4302r = xd.t.r((String[]) wd.h.a(bundle.getStringArray(w.f4264c0), new String[0]));
            this.f4303s = d((String[]) wd.h.a(bundle.getStringArray(w.L), new String[0]));
            this.f4304t = bundle.getInt(w.M, wVar.B);
            this.u = bundle.getInt(w.f4268i0, wVar.C);
            this.f4305v = bundle.getBoolean(w.N, wVar.D);
            this.f4306w = bundle.getBoolean(w.f4265d0, wVar.E);
            this.f4307x = bundle.getBoolean(w.e0, wVar.F);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(w.f4266f0);
            if (parcelableArrayList == null) {
                a10 = n0.f35468e;
            } else {
                a10 = d2.a.a(v.f4259e, parcelableArrayList);
            }
            this.f4308y = new HashMap<>();
            for (int i10 = 0; i10 < a10.f35470d; i10++) {
                v vVar = (v) a10.get(i10);
                this.f4308y.put(vVar.f4260a, vVar);
            }
            int[] iArr = (int[]) wd.h.a(bundle.getIntArray(w.g0), new int[0]);
            this.f4309z = new HashSet<>();
            for (int i11 : iArr) {
                this.f4309z.add(Integer.valueOf(i11));
            }
        }
    }
}
