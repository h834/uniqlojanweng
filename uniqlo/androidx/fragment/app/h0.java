package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.d0;
import androidx.fragment.app.s0;
import androidx.lifecycle.k;
import com.uniqlo.sg.catalogue.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FragmentManager.java */
/* loaded from: classes.dex */
public abstract class h0 {
    public f.f A;
    public f.f B;
    public f.f C;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public ArrayList<androidx.fragment.app.a> J;
    public ArrayList<Boolean> K;
    public ArrayList<Fragment> L;
    public k0 M;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3419b;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f3421d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList<Fragment> f3422e;

    /* renamed from: g, reason: collision with root package name */
    public androidx.activity.w f3424g;

    /* renamed from: p, reason: collision with root package name */
    public final s f3432p;

    /* renamed from: q, reason: collision with root package name */
    public final t f3433q;
    public a0<?> u;

    /* renamed from: v, reason: collision with root package name */
    public x f3437v;

    /* renamed from: w, reason: collision with root package name */
    public Fragment f3438w;

    /* renamed from: x, reason: collision with root package name */
    public Fragment f3439x;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<p> f3418a = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final r0 f3420c = new r0();

    /* renamed from: f, reason: collision with root package name */
    public final c0 f3423f = new c0(this);
    public final b h = new b();

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f3425i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    public final Map<String, androidx.fragment.app.c> f3426j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k, reason: collision with root package name */
    public final Map<String, Bundle> f3427k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l, reason: collision with root package name */
    public final Map<String, o> f3428l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m, reason: collision with root package name */
    public final d0 f3429m = new d0(this);

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList<l0> f3430n = new CopyOnWriteArrayList<>();

    /* renamed from: o, reason: collision with root package name */
    public final e0 f3431o = new u0.a() { // from class: androidx.fragment.app.e0
        @Override // u0.a
        public final void accept(Object obj) {
            Configuration configuration = (Configuration) obj;
            h0 h0Var = h0.this;
            if (h0Var.J()) {
                for (Fragment fragment : h0Var.f3420c.f()) {
                    if (fragment != null) {
                        fragment.onConfigurationChanged(configuration);
                    }
                }
            }
        }
    };

    /* renamed from: r, reason: collision with root package name */
    public final f0 f3434r = new u0.a() { // from class: androidx.fragment.app.f0
        @Override // u0.a
        public final void accept(Object obj) {
            h0.v vVar = (h0.v) obj;
            h0 h0Var = h0.this;
            if (h0Var.J()) {
                boolean z10 = vVar.f15053a;
                for (Fragment fragment : h0Var.f3420c.f()) {
                }
            }
        }
    };

    /* renamed from: s, reason: collision with root package name */
    public final c f3435s = new c();

    /* renamed from: t, reason: collision with root package name */
    public int f3436t = -1;

    /* renamed from: y, reason: collision with root package name */
    public final d f3440y = new d();

    /* renamed from: z, reason: collision with root package name */
    public final e f3441z = new e();
    public ArrayDeque<n> D = new ArrayDeque<>();
    public final f N = new f();

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class a implements f.b<Map<String, Boolean>> {
        public a() {
        }

        @Override // f.b
        public final void b(Map<String, Boolean> map) {
            int i10;
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (((Boolean) arrayList.get(i11)).booleanValue()) {
                    i10 = 0;
                } else {
                    i10 = -1;
                }
                iArr[i11] = i10;
            }
            h0 h0Var = h0.this;
            n pollFirst = h0Var.D.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            r0 r0Var = h0Var.f3420c;
            String str = pollFirst.f3454a;
            Fragment c10 = r0Var.c(str);
            if (c10 == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                return;
            }
            c10.U(pollFirst.f3455b, strArr, iArr);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class b extends androidx.activity.p {
        public b() {
            super(false);
        }

        @Override // androidx.activity.p
        public final void a() {
            h0 h0Var = h0.this;
            h0Var.u(true);
            if (h0Var.h.f2054a) {
                h0Var.Q();
            } else {
                h0Var.f3424g.b();
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class c implements v0.m {
        public c() {
        }

        @Override // v0.m
        public final boolean a(@NonNull MenuItem menuItem) {
            return h0.this.l(menuItem);
        }

        @Override // v0.m
        public final void b(@NonNull Menu menu) {
            h0.this.m();
        }

        @Override // v0.m
        public final void c(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            h0.this.i(menu, menuInflater);
        }

        @Override // v0.m
        public final void d(@NonNull Menu menu) {
            h0.this.o();
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class d extends z {
        public d() {
        }

        @Override // androidx.fragment.app.z
        @NonNull
        public final Fragment a(@NonNull String str) {
            Context context = h0.this.u.f3339b;
            Object obj = Fragment.e0;
            try {
                return z.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e10) {
                throw new Fragment.InstantiationException(a0.f.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
            } catch (InstantiationException e11) {
                throw new Fragment.InstantiationException(a0.f.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
            } catch (NoSuchMethodException e12) {
                throw new Fragment.InstantiationException(a0.f.i("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
            } catch (InvocationTargetException e13) {
                throw new Fragment.InstantiationException(a0.f.i("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class e implements d1 {
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0.this.u(true);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class g implements androidx.lifecycle.p {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f3447a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n0 f3448b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.k f3449c;

        public g(String str, n0 n0Var, androidx.lifecycle.k kVar) {
            this.f3447a = str;
            this.f3448b = n0Var;
            this.f3449c = kVar;
        }

        @Override // androidx.lifecycle.p
        public final void f(@NonNull androidx.lifecycle.r rVar, @NonNull k.a aVar) {
            Bundle bundle;
            k.a aVar2 = k.a.ON_START;
            h0 h0Var = h0.this;
            String str = this.f3447a;
            if (aVar == aVar2 && (bundle = h0Var.f3427k.get(str)) != null) {
                this.f3448b.e(bundle, str);
                h0Var.f3427k.remove(str);
                if (h0.H(2)) {
                    Log.v("FragmentManager", "Clearing fragment result with key " + str);
                }
            }
            if (aVar == k.a.ON_DESTROY) {
                this.f3449c.c(this);
                h0Var.f3428l.remove(str);
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class h implements l0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Fragment f3451a;

        public h(Fragment fragment) {
            this.f3451a = fragment;
        }

        @Override // androidx.fragment.app.l0
        public final void b(@NonNull Fragment fragment) {
            this.f3451a.getClass();
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class i implements f.b<f.a> {
        public i() {
        }

        @Override // f.b
        public final void b(f.a aVar) {
            f.a aVar2 = aVar;
            h0 h0Var = h0.this;
            n pollFirst = h0Var.D.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            r0 r0Var = h0Var.f3420c;
            String str = pollFirst.f3454a;
            Fragment c10 = r0Var.c(str);
            if (c10 == null) {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            } else {
                c10.I(pollFirst.f3455b, aVar2.f13425a, aVar2.f13426b);
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class j implements f.b<f.a> {
        public j() {
        }

        @Override // f.b
        public final void b(f.a aVar) {
            f.a aVar2 = aVar;
            h0 h0Var = h0.this;
            n pollFirst = h0Var.D.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            r0 r0Var = h0Var.f3420c;
            String str = pollFirst.f3454a;
            Fragment c10 = r0Var.c(str);
            if (c10 == null) {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            } else {
                c10.I(pollFirst.f3455b, aVar2.f13425a, aVar2.f13426b);
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public interface k {
        int getId();
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class l extends g.a<f.i, f.a> {
        @Override // g.a
        @NonNull
        public final Intent a(@NonNull androidx.activity.k kVar, Object obj) {
            Bundle bundleExtra;
            f.i iVar = (f.i) obj;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = iVar.f13449b;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    IntentSender intentSender = iVar.f13448a;
                    Intrinsics.checkNotNullParameter(intentSender, "intentSender");
                    iVar = new f.i(intentSender, null, iVar.f13450c, iVar.f13451d);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", iVar);
            if (h0.H(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // g.a
        @NonNull
        public final Object c(Intent intent, int i10) {
            return new f.a(intent, i10);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class o implements n0 {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.k f3456a;

        /* renamed from: b, reason: collision with root package name */
        public final n0 f3457b;

        /* renamed from: c, reason: collision with root package name */
        public final androidx.lifecycle.p f3458c;

        public o(@NonNull androidx.lifecycle.k kVar, @NonNull n0 n0Var, @NonNull g gVar) {
            this.f3456a = kVar;
            this.f3457b = n0Var;
            this.f3458c = gVar;
        }

        @Override // androidx.fragment.app.n0
        public final void e(@NonNull Bundle bundle, @NonNull String str) {
            this.f3457b.e(bundle, str);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public interface p {
        boolean a(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class q implements p {

        /* renamed from: a, reason: collision with root package name */
        public final int f3459a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3460b;

        public q(int i10, int i11) {
            this.f3459a = i10;
            this.f3460b = i11;
        }

        @Override // androidx.fragment.app.h0.p
        public final boolean a(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            h0 h0Var = h0.this;
            Fragment fragment = h0Var.f3439x;
            int i10 = this.f3459a;
            if (fragment != null && i10 < 0 && fragment.t().Q()) {
                return false;
            }
            return h0Var.S(arrayList, arrayList2, i10, this.f3460b);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.fragment.app.e0] */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.fragment.app.f0] */
    public h0() {
        int i10 = 1;
        this.f3432p = new s(this, i10);
        this.f3433q = new t(this, i10);
    }

    public static boolean H(int i10) {
        if (Log.isLoggable("FragmentManager", i10)) {
            return true;
        }
        return false;
    }

    public static boolean I(@NonNull Fragment fragment) {
        boolean z10;
        if (fragment.K && fragment.L) {
            return true;
        }
        Iterator it = fragment.C.f3420c.e().iterator();
        boolean z11 = false;
        while (true) {
            if (it.hasNext()) {
                Fragment fragment2 = (Fragment) it.next();
                if (fragment2 != null) {
                    z11 = I(fragment2);
                }
                if (z11) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return true;
        }
        return false;
    }

    public static boolean K(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        if (fragment.L && (fragment.A == null || K(fragment.D))) {
            return true;
        }
        return false;
    }

    public static boolean L(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        h0 h0Var = fragment.A;
        if (fragment.equals(h0Var.f3439x) && L(h0Var.f3438w)) {
            return true;
        }
        return false;
    }

    public static void g0(@NonNull Fragment fragment) {
        if (H(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.H) {
            fragment.H = false;
            fragment.S = !fragment.S;
        }
    }

    public final void A() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            c1 c1Var = (c1) it.next();
            if (c1Var.f3371e) {
                if (H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c1Var.f3371e = false;
                c1Var.c();
            }
        }
    }

    public final Fragment B(@NonNull Bundle bundle, @NonNull String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment x10 = x(string);
        if (x10 != null) {
            return x10;
        }
        i0(new IllegalStateException(a0.a.l("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    public final ViewGroup C(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.N;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.F > 0 && this.f3437v.f()) {
            View e10 = this.f3437v.e(fragment.F);
            if (e10 instanceof ViewGroup) {
                return (ViewGroup) e10;
            }
        }
        return null;
    }

    @NonNull
    public final z D() {
        Fragment fragment = this.f3438w;
        if (fragment != null) {
            return fragment.A.D();
        }
        return this.f3440y;
    }

    @NonNull
    public final List<Fragment> E() {
        return this.f3420c.f();
    }

    @NonNull
    public final d1 F() {
        Fragment fragment = this.f3438w;
        if (fragment != null) {
            return fragment.A.F();
        }
        return this.f3441z;
    }

    public final void G(@NonNull Fragment fragment) {
        if (H(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.H) {
            fragment.H = true;
            fragment.S = true ^ fragment.S;
            f0(fragment);
        }
    }

    public final boolean J() {
        Fragment fragment = this.f3438w;
        if (fragment == null) {
            return true;
        }
        if (fragment.D() && this.f3438w.w().J()) {
            return true;
        }
        return false;
    }

    public final boolean M() {
        if (!this.F && !this.G) {
            return false;
        }
        return true;
    }

    public final void N(int i10, boolean z10) {
        HashMap<String, p0> hashMap;
        a0<?> a0Var;
        if (this.u == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (!z10 && i10 == this.f3436t) {
            return;
        }
        this.f3436t = i10;
        r0 r0Var = this.f3420c;
        Iterator<Fragment> it = r0Var.f3549a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = r0Var.f3550b;
            if (!hasNext) {
                break;
            }
            p0 p0Var = hashMap.get(it.next().f3301f);
            if (p0Var != null) {
                p0Var.k();
            }
        }
        Iterator<p0> it2 = hashMap.values().iterator();
        while (true) {
            boolean z11 = false;
            if (!it2.hasNext()) {
                break;
            }
            p0 next = it2.next();
            if (next != null) {
                next.k();
                Fragment fragment = next.f3532c;
                if (fragment.u && !fragment.F()) {
                    z11 = true;
                }
                if (z11) {
                    r0Var.h(next);
                }
            }
        }
        h0();
        if (this.E && (a0Var = this.u) != null && this.f3436t == 7) {
            a0Var.k();
            this.E = false;
        }
    }

    public final void O() {
        if (this.u == null) {
            return;
        }
        this.F = false;
        this.G = false;
        this.M.f3486q = false;
        for (Fragment fragment : this.f3420c.f()) {
            if (fragment != null) {
                fragment.C.O();
            }
        }
    }

    public final void P() {
        s(new q(-1, 0), false);
    }

    public final boolean Q() {
        return R(-1, 0);
    }

    public final boolean R(int i10, int i11) {
        u(false);
        t(true);
        Fragment fragment = this.f3439x;
        if (fragment != null && i10 < 0 && fragment.t().Q()) {
            return true;
        }
        boolean S = S(this.J, this.K, i10, i11);
        if (S) {
            this.f3419b = true;
            try {
                W(this.J, this.K);
            } finally {
                d();
            }
        }
        k0();
        q();
        this.f3420c.f3550b.values().removeAll(Collections.singleton(null));
        return S;
    }

    public final boolean S(@NonNull ArrayList arrayList, @NonNull ArrayList arrayList2, int i10, int i11) {
        boolean z10;
        if ((i11 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f3421d;
        int i12 = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i10 < 0) {
                i12 = z10 ? 0 : (-1) + this.f3421d.size();
            } else {
                int size = this.f3421d.size() - 1;
                while (size >= 0) {
                    androidx.fragment.app.a aVar = this.f3421d.get(size);
                    if (i10 >= 0 && i10 == aVar.f3337s) {
                        break;
                    }
                    size--;
                }
                if (size >= 0) {
                    if (z10) {
                        while (size > 0) {
                            int i13 = size - 1;
                            androidx.fragment.app.a aVar2 = this.f3421d.get(i13);
                            if (i10 < 0 || i10 != aVar2.f3337s) {
                                break;
                            }
                            size = i13;
                        }
                    } else if (size != this.f3421d.size() - 1) {
                        size++;
                    }
                }
                i12 = size;
            }
        }
        if (i12 < 0) {
            return false;
        }
        for (int size2 = this.f3421d.size() - 1; size2 >= i12; size2--) {
            arrayList.add(this.f3421d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void T(@NonNull Bundle bundle, @NonNull Fragment fragment, @NonNull String str) {
        if (fragment.A == this) {
            bundle.putString(str, fragment.f3301f);
        } else {
            i0(new IllegalStateException(ag.x.g("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void U(@NonNull m mVar, boolean z10) {
        this.f3429m.f3395a.add(new d0.a(mVar, z10));
    }

    public final void V(@NonNull Fragment fragment) {
        if (H(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f3312z);
        }
        boolean z10 = !fragment.F();
        if (!fragment.I || z10) {
            r0 r0Var = this.f3420c;
            synchronized (r0Var.f3549a) {
                r0Var.f3549a.remove(fragment);
            }
            fragment.f3307t = false;
            if (I(fragment)) {
                this.E = true;
            }
            fragment.u = true;
            f0(fragment);
        }
    }

    public final void W(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == arrayList2.size()) {
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                if (!arrayList.get(i10).f3569p) {
                    if (i11 != i10) {
                        w(arrayList, arrayList2, i11, i10);
                    }
                    i11 = i10 + 1;
                    if (arrayList2.get(i10).booleanValue()) {
                        while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f3569p) {
                            i11++;
                        }
                    }
                    w(arrayList, arrayList2, i10, i11);
                    i10 = i11 - 1;
                }
                i10++;
            }
            if (i11 != size) {
                w(arrayList, arrayList2, i11, size);
                return;
            }
            return;
        }
        throw new IllegalStateException("Internal error with the back stack records");
    }

    public final void X(Parcelable parcelable) {
        d0 d0Var;
        int i10;
        boolean z10;
        p0 p0Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.u.f3339b.getClassLoader());
                this.f3427k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.u.f3339b.getClassLoader());
                arrayList.add((o0) bundle.getParcelable("state"));
            }
        }
        r0 r0Var = this.f3420c;
        HashMap<String, o0> hashMap = r0Var.f3551c;
        hashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o0 o0Var = (o0) it.next();
            hashMap.put(o0Var.f3518b, o0Var);
        }
        j0 j0Var = (j0) bundle3.getParcelable("state");
        if (j0Var == null) {
            return;
        }
        HashMap<String, p0> hashMap2 = r0Var.f3550b;
        hashMap2.clear();
        Iterator<String> it2 = j0Var.f3469a.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            d0Var = this.f3429m;
            if (!hasNext) {
                break;
            }
            o0 i11 = r0Var.i(it2.next(), null);
            if (i11 != null) {
                Fragment fragment = this.M.f3481d.get(i11.f3518b);
                if (fragment != null) {
                    if (H(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    p0Var = new p0(d0Var, r0Var, fragment, i11);
                } else {
                    p0Var = new p0(this.f3429m, this.f3420c, this.u.f3339b.getClassLoader(), D(), i11);
                }
                Fragment fragment2 = p0Var.f3532c;
                fragment2.A = this;
                if (H(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.f3301f + "): " + fragment2);
                }
                p0Var.m(this.u.f3339b.getClassLoader());
                r0Var.g(p0Var);
                p0Var.f3534e = this.f3436t;
            }
        }
        k0 k0Var = this.M;
        k0Var.getClass();
        Iterator it3 = new ArrayList(k0Var.f3481d.values()).iterator();
        while (true) {
            i10 = 0;
            if (!it3.hasNext()) {
                break;
            }
            Fragment fragment3 = (Fragment) it3.next();
            if (hashMap2.get(fragment3.f3301f) != null) {
                i10 = 1;
            }
            if (i10 == 0) {
                if (H(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + j0Var.f3469a);
                }
                this.M.u(fragment3);
                fragment3.A = this;
                p0 p0Var2 = new p0(d0Var, r0Var, fragment3);
                p0Var2.f3534e = 1;
                p0Var2.k();
                fragment3.u = true;
                p0Var2.k();
            }
        }
        ArrayList<String> arrayList2 = j0Var.f3470b;
        r0Var.f3549a.clear();
        if (arrayList2 != null) {
            for (String str3 : arrayList2) {
                Fragment b9 = r0Var.b(str3);
                if (b9 != null) {
                    if (H(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + b9);
                    }
                    r0Var.a(b9);
                } else {
                    throw new IllegalStateException(a0.f.i("No instantiated fragment for (", str3, ")"));
                }
            }
        }
        if (j0Var.f3471c != null) {
            this.f3421d = new ArrayList<>(j0Var.f3471c.length);
            int i12 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = j0Var.f3471c;
                if (i12 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.b bVar = bVarArr[i12];
                bVar.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(this);
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    int[] iArr = bVar.f3347a;
                    if (i13 >= iArr.length) {
                        break;
                    }
                    s0.a aVar2 = new s0.a();
                    int i15 = i13 + 1;
                    aVar2.f3570a = iArr[i13];
                    if (H(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i14 + " base fragment #" + iArr[i15]);
                    }
                    aVar2.h = k.b.values()[bVar.f3349c[i14]];
                    aVar2.f3577i = k.b.values()[bVar.f3350d[i14]];
                    int i16 = i15 + 1;
                    if (iArr[i15] != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    aVar2.f3572c = z10;
                    int i17 = i16 + 1;
                    int i18 = iArr[i16];
                    aVar2.f3573d = i18;
                    int i19 = i17 + 1;
                    int i20 = iArr[i17];
                    aVar2.f3574e = i20;
                    int i21 = i19 + 1;
                    int i22 = iArr[i19];
                    aVar2.f3575f = i22;
                    int i23 = iArr[i21];
                    aVar2.f3576g = i23;
                    aVar.f3556b = i18;
                    aVar.f3557c = i20;
                    aVar.f3558d = i22;
                    aVar.f3559e = i23;
                    aVar.b(aVar2);
                    i14++;
                    i13 = i21 + 1;
                }
                aVar.f3560f = bVar.f3351e;
                aVar.f3562i = bVar.f3352f;
                aVar.f3561g = true;
                aVar.f3563j = bVar.f3354p;
                aVar.f3564k = bVar.f3355q;
                aVar.f3565l = bVar.f3356r;
                aVar.f3566m = bVar.f3357s;
                aVar.f3567n = bVar.f3358t;
                aVar.f3568o = bVar.u;
                aVar.f3569p = bVar.f3359v;
                aVar.f3337s = bVar.f3353i;
                int i24 = 0;
                while (true) {
                    ArrayList<String> arrayList3 = bVar.f3348b;
                    if (i24 >= arrayList3.size()) {
                        break;
                    }
                    String str4 = arrayList3.get(i24);
                    if (str4 != null) {
                        aVar.f3555a.get(i24).f3571b = x(str4);
                    }
                    i24++;
                }
                aVar.f(1);
                if (H(2)) {
                    StringBuilder l10 = a2.p.l("restoreAllState: back stack #", i12, " (index ");
                    l10.append(aVar.f3337s);
                    l10.append("): ");
                    l10.append(aVar);
                    Log.v("FragmentManager", l10.toString());
                    PrintWriter printWriter = new PrintWriter(new b1());
                    aVar.l("  ", printWriter, false);
                    printWriter.close();
                }
                this.f3421d.add(aVar);
                i12++;
            }
        } else {
            this.f3421d = null;
        }
        this.f3425i.set(j0Var.f3472d);
        String str5 = j0Var.f3473e;
        if (str5 != null) {
            Fragment x10 = x(str5);
            this.f3439x = x10;
            n(x10);
        }
        ArrayList<String> arrayList4 = j0Var.f3474f;
        if (arrayList4 != null) {
            while (i10 < arrayList4.size()) {
                this.f3426j.put(arrayList4.get(i10), j0Var.f3475i.get(i10));
                i10++;
            }
        }
        this.D = new ArrayDeque<>(j0Var.f3476p);
    }

    @NonNull
    public final Bundle Y() {
        androidx.fragment.app.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Bundle bundle = new Bundle();
        A();
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((c1) it.next()).e();
        }
        u(true);
        this.F = true;
        this.M.f3486q = true;
        r0 r0Var = this.f3420c;
        r0Var.getClass();
        HashMap<String, p0> hashMap = r0Var.f3550b;
        ArrayList<String> arrayList2 = new ArrayList<>(hashMap.size());
        for (p0 p0Var : hashMap.values()) {
            if (p0Var != null) {
                p0Var.p();
                Fragment fragment = p0Var.f3532c;
                arrayList2.add(fragment.f3301f);
                if (H(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.f3294b);
                }
            }
        }
        r0 r0Var2 = this.f3420c;
        r0Var2.getClass();
        ArrayList arrayList3 = new ArrayList(r0Var2.f3551c.values());
        if (arrayList3.isEmpty()) {
            if (H(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
        } else {
            r0 r0Var3 = this.f3420c;
            synchronized (r0Var3.f3549a) {
                bVarArr = null;
                if (r0Var3.f3549a.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList<>(r0Var3.f3549a.size());
                    Iterator<Fragment> it2 = r0Var3.f3549a.iterator();
                    while (it2.hasNext()) {
                        Fragment next = it2.next();
                        arrayList.add(next.f3301f);
                        if (H(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + next.f3301f + "): " + next);
                        }
                    }
                }
            }
            ArrayList<androidx.fragment.app.a> arrayList4 = this.f3421d;
            if (arrayList4 != null && (size = arrayList4.size()) > 0) {
                bVarArr = new androidx.fragment.app.b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    bVarArr[i10] = new androidx.fragment.app.b(this.f3421d.get(i10));
                    if (H(2)) {
                        StringBuilder l10 = a2.p.l("saveAllState: adding back stack #", i10, ": ");
                        l10.append(this.f3421d.get(i10));
                        Log.v("FragmentManager", l10.toString());
                    }
                }
            }
            j0 j0Var = new j0();
            j0Var.f3469a = arrayList2;
            j0Var.f3470b = arrayList;
            j0Var.f3471c = bVarArr;
            j0Var.f3472d = this.f3425i.get();
            Fragment fragment2 = this.f3439x;
            if (fragment2 != null) {
                j0Var.f3473e = fragment2.f3301f;
            }
            j0Var.f3474f.addAll(this.f3426j.keySet());
            j0Var.f3475i.addAll(this.f3426j.values());
            j0Var.f3476p = new ArrayList<>(this.D);
            bundle.putParcelable("state", j0Var);
            for (String str : this.f3427k.keySet()) {
                bundle.putBundle(a0.a.k("result_", str), this.f3427k.get(str));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                o0 o0Var = (o0) it3.next();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", o0Var);
                bundle.putBundle("fragment_" + o0Var.f3518b, bundle2);
            }
        }
        return bundle;
    }

    public final Fragment.f Z(@NonNull Fragment fragment) {
        Bundle o10;
        p0 p0Var = this.f3420c.f3550b.get(fragment.f3301f);
        if (p0Var != null) {
            Fragment fragment2 = p0Var.f3532c;
            if (fragment2.equals(fragment)) {
                if (fragment2.f3292a <= -1 || (o10 = p0Var.o()) == null) {
                    return null;
                }
                return new Fragment.f(o10);
            }
        }
        i0(new IllegalStateException(ag.x.g("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    public final p0 a(@NonNull Fragment fragment) {
        String str = fragment.U;
        if (str != null) {
            s1.c.d(fragment, str);
        }
        if (H(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        p0 f10 = f(fragment);
        fragment.A = this;
        r0 r0Var = this.f3420c;
        r0Var.g(f10);
        if (!fragment.I) {
            r0Var.a(fragment);
            fragment.u = false;
            if (fragment.O == null) {
                fragment.S = false;
            }
            if (I(fragment)) {
                this.E = true;
            }
        }
        return f10;
    }

    public final void a0() {
        synchronized (this.f3418a) {
            boolean z10 = true;
            if (this.f3418a.size() != 1) {
                z10 = false;
            }
            if (z10) {
                this.u.f3340c.removeCallbacks(this.N);
                this.u.f3340c.post(this.N);
                k0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@NonNull a0<?> a0Var, @NonNull x xVar, Fragment fragment) {
        String str;
        if (this.u == null) {
            this.u = a0Var;
            this.f3437v = xVar;
            this.f3438w = fragment;
            CopyOnWriteArrayList<l0> copyOnWriteArrayList = this.f3430n;
            if (fragment != null) {
                copyOnWriteArrayList.add(new h(fragment));
            } else if (a0Var instanceof l0) {
                copyOnWriteArrayList.add((l0) a0Var);
            }
            if (this.f3438w != null) {
                k0();
            }
            if (a0Var instanceof androidx.activity.y) {
                androidx.activity.y yVar = (androidx.activity.y) a0Var;
                androidx.activity.w onBackPressedDispatcher = yVar.getOnBackPressedDispatcher();
                this.f3424g = onBackPressedDispatcher;
                androidx.lifecycle.r rVar = yVar;
                if (fragment != null) {
                    rVar = fragment;
                }
                onBackPressedDispatcher.a(rVar, this.h);
            }
            int i10 = 0;
            if (fragment != null) {
                k0 k0Var = fragment.A.M;
                HashMap<String, k0> hashMap = k0Var.f3482e;
                k0 k0Var2 = hashMap.get(fragment.f3301f);
                if (k0Var2 == null) {
                    k0Var2 = new k0(k0Var.f3484i);
                    hashMap.put(fragment.f3301f, k0Var2);
                }
                this.M = k0Var2;
            } else if (a0Var instanceof androidx.lifecycle.u0) {
                this.M = (k0) new androidx.lifecycle.r0(((androidx.lifecycle.u0) a0Var).getViewModelStore(), k0.f3480r).a(k0.class);
            } else {
                this.M = new k0(false);
            }
            this.M.f3486q = M();
            this.f3420c.f3552d = this.M;
            Object obj = this.u;
            if ((obj instanceof q4.e) && fragment == null) {
                q4.c savedStateRegistry = ((q4.e) obj).getSavedStateRegistry();
                savedStateRegistry.c("android:support:fragments", new g0(this, i10));
                Bundle a10 = savedStateRegistry.a("android:support:fragments");
                if (a10 != null) {
                    X(a10);
                }
            }
            Object obj2 = this.u;
            if (obj2 instanceof f.h) {
                f.g activityResultRegistry = ((f.h) obj2).getActivityResultRegistry();
                if (fragment != null) {
                    str = a0.a.n(new StringBuilder(), fragment.f3301f, ":");
                } else {
                    str = "";
                }
                String k10 = a0.a.k("FragmentManager:", str);
                this.A = activityResultRegistry.d(a0.f.h(k10, "StartActivityForResult"), new g.e(), new i());
                this.B = activityResultRegistry.d(a0.f.h(k10, "StartIntentSenderForResult"), new l(), new j());
                this.C = activityResultRegistry.d(a0.f.h(k10, "RequestPermissions"), new g.c(), new a());
            }
            Object obj3 = this.u;
            if (obj3 instanceof j0.c) {
                ((j0.c) obj3).addOnConfigurationChangedListener(this.f3431o);
            }
            Object obj4 = this.u;
            if (obj4 instanceof j0.d) {
                ((j0.d) obj4).addOnTrimMemoryListener(this.f3432p);
            }
            Object obj5 = this.u;
            if (obj5 instanceof h0.s) {
                ((h0.s) obj5).addOnMultiWindowModeChangedListener(this.f3433q);
            }
            Object obj6 = this.u;
            if (obj6 instanceof h0.t) {
                ((h0.t) obj6).addOnPictureInPictureModeChangedListener(this.f3434r);
            }
            Object obj7 = this.u;
            if ((obj7 instanceof v0.h) && fragment == null) {
                ((v0.h) obj7).addMenuProvider(this.f3435s);
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    public final void b0(@NonNull Fragment fragment, boolean z10) {
        ViewGroup C = C(fragment);
        if (C != null && (C instanceof FragmentContainerView)) {
            ((FragmentContainerView) C).setDrawDisappearingViewsLast(!z10);
        }
    }

    public final void c(@NonNull Fragment fragment) {
        if (H(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.I) {
            fragment.I = false;
            if (!fragment.f3307t) {
                this.f3420c.a(fragment);
                if (H(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (I(fragment)) {
                    this.E = true;
                }
            }
        }
    }

    public final void c0(@NonNull String str, @NonNull androidx.lifecycle.r rVar, @NonNull n0 n0Var) {
        androidx.lifecycle.k lifecycle = rVar.getLifecycle();
        if (lifecycle.b() == k.b.DESTROYED) {
            return;
        }
        g gVar = new g(str, n0Var, lifecycle);
        lifecycle.a(gVar);
        o put = this.f3428l.put(str, new o(lifecycle, n0Var, gVar));
        if (put != null) {
            put.f3456a.c(put.f3458c);
        }
        if (H(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + n0Var);
        }
    }

    public final void d() {
        this.f3419b = false;
        this.K.clear();
        this.J.clear();
    }

    public final void d0(@NonNull Fragment fragment, @NonNull k.b bVar) {
        if (fragment.equals(x(fragment.f3301f)) && (fragment.B == null || fragment.A == this)) {
            fragment.V = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f3420c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((p0) it.next()).f3532c.N;
            if (viewGroup != null) {
                hashSet.add(c1.f(viewGroup, F()));
            }
        }
        return hashSet;
    }

    public final void e0(Fragment fragment) {
        if (fragment != null && (!fragment.equals(x(fragment.f3301f)) || (fragment.B != null && fragment.A != this))) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        Fragment fragment2 = this.f3439x;
        this.f3439x = fragment;
        n(fragment2);
        n(this.f3439x);
    }

    @NonNull
    public final p0 f(@NonNull Fragment fragment) {
        String str = fragment.f3301f;
        r0 r0Var = this.f3420c;
        p0 p0Var = r0Var.f3550b.get(str);
        if (p0Var != null) {
            return p0Var;
        }
        p0 p0Var2 = new p0(this.f3429m, r0Var, fragment);
        p0Var2.m(this.u.f3339b.getClassLoader());
        p0Var2.f3534e = this.f3436t;
        return p0Var2;
    }

    public final void f0(@NonNull Fragment fragment) {
        int i10;
        int i11;
        int i12;
        int i13;
        ViewGroup C = C(fragment);
        if (C != null) {
            Fragment.d dVar = fragment.R;
            boolean z10 = false;
            if (dVar == null) {
                i10 = 0;
            } else {
                i10 = dVar.f3317b;
            }
            if (dVar == null) {
                i11 = 0;
            } else {
                i11 = dVar.f3318c;
            }
            int i14 = i11 + i10;
            if (dVar == null) {
                i12 = 0;
            } else {
                i12 = dVar.f3319d;
            }
            int i15 = i12 + i14;
            if (dVar == null) {
                i13 = 0;
            } else {
                i13 = dVar.f3320e;
            }
            if (i13 + i15 > 0) {
                if (C.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    C.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                Fragment fragment2 = (Fragment) C.getTag(R.id.visible_removing_fragment_view_tag);
                Fragment.d dVar2 = fragment.R;
                if (dVar2 != null) {
                    z10 = dVar2.f3316a;
                }
                if (fragment2.R != null) {
                    fragment2.r().f3316a = z10;
                }
            }
        }
    }

    public final void g(@NonNull Fragment fragment) {
        if (H(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.I) {
            fragment.I = true;
            if (fragment.f3307t) {
                if (H(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                r0 r0Var = this.f3420c;
                synchronized (r0Var.f3549a) {
                    r0Var.f3549a.remove(fragment);
                }
                fragment.f3307t = false;
                if (I(fragment)) {
                    this.E = true;
                }
                f0(fragment);
            }
        }
    }

    public final boolean h() {
        if (this.f3436t < 1) {
            return false;
        }
        for (Fragment fragment : this.f3420c.f()) {
            if (fragment != null && fragment.b0()) {
                return true;
            }
        }
        return false;
    }

    public final void h0() {
        Iterator it = this.f3420c.d().iterator();
        while (it.hasNext()) {
            p0 p0Var = (p0) it.next();
            Fragment fragment = p0Var.f3532c;
            if (fragment.P) {
                if (this.f3419b) {
                    this.I = true;
                } else {
                    fragment.P = false;
                    p0Var.k();
                }
            }
        }
    }

    public final boolean i(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        boolean z10;
        boolean z11;
        if (this.f3436t < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z12 = false;
        for (Fragment fragment : this.f3420c.f()) {
            if (fragment != null && K(fragment)) {
                if (!fragment.H) {
                    if (fragment.K && fragment.L) {
                        fragment.L(menu, menuInflater);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z10 = z11 | fragment.C.i(menu, menuInflater);
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fragment);
                    z12 = true;
                }
            }
        }
        if (this.f3422e != null) {
            for (int i10 = 0; i10 < this.f3422e.size(); i10++) {
                Fragment fragment2 = this.f3422e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.getClass();
                }
            }
        }
        this.f3422e = arrayList;
        return z12;
    }

    public final void i0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new b1());
        a0<?> a0Var = this.u;
        if (a0Var != null) {
            try {
                a0Var.g(printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw illegalStateException;
            }
        }
        try {
            r("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw illegalStateException;
        }
    }

    public final void j() {
        boolean z10 = true;
        this.H = true;
        u(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((c1) it.next()).e();
        }
        a0<?> a0Var = this.u;
        boolean z11 = a0Var instanceof androidx.lifecycle.u0;
        r0 r0Var = this.f3420c;
        if (z11) {
            z10 = r0Var.f3552d.f3485p;
        } else {
            Context context = a0Var.f3339b;
            if (context instanceof Activity) {
                z10 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z10) {
            Iterator<androidx.fragment.app.c> it2 = this.f3426j.values().iterator();
            while (it2.hasNext()) {
                for (String str : it2.next().f3362a) {
                    k0 k0Var = r0Var.f3552d;
                    k0Var.getClass();
                    if (H(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    k0Var.t(str);
                }
            }
        }
        p(-1);
        Object obj = this.u;
        if (obj instanceof j0.d) {
            ((j0.d) obj).removeOnTrimMemoryListener(this.f3432p);
        }
        Object obj2 = this.u;
        if (obj2 instanceof j0.c) {
            ((j0.c) obj2).removeOnConfigurationChangedListener(this.f3431o);
        }
        Object obj3 = this.u;
        if (obj3 instanceof h0.s) {
            ((h0.s) obj3).removeOnMultiWindowModeChangedListener(this.f3433q);
        }
        Object obj4 = this.u;
        if (obj4 instanceof h0.t) {
            ((h0.t) obj4).removeOnPictureInPictureModeChangedListener(this.f3434r);
        }
        Object obj5 = this.u;
        if (obj5 instanceof v0.h) {
            ((v0.h) obj5).removeMenuProvider(this.f3435s);
        }
        this.u = null;
        this.f3437v = null;
        this.f3438w = null;
        if (this.f3424g != null) {
            Iterator<androidx.activity.d> it3 = this.h.f2055b.iterator();
            while (it3.hasNext()) {
                it3.next().cancel();
            }
            this.f3424g = null;
        }
        f.f fVar = this.A;
        if (fVar != null) {
            fVar.b();
            this.B.b();
            this.C.b();
        }
    }

    public final void j0(@NonNull m mVar) {
        d0 d0Var = this.f3429m;
        synchronized (d0Var.f3395a) {
            int size = d0Var.f3395a.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                if (d0Var.f3395a.get(i10).f3397a == mVar) {
                    d0Var.f3395a.remove(i10);
                    break;
                }
                i10++;
            }
        }
    }

    public final void k() {
        Iterator it = this.f3420c.e().iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                fragment.R(fragment.E());
                fragment.C.k();
            }
        }
    }

    public final void k0() {
        int i10;
        synchronized (this.f3418a) {
            try {
                boolean z10 = true;
                if (!this.f3418a.isEmpty()) {
                    b bVar = this.h;
                    bVar.f2054a = true;
                    Function0<Unit> function0 = bVar.f2056c;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return;
                }
                b bVar2 = this.h;
                ArrayList<androidx.fragment.app.a> arrayList = this.f3421d;
                if (arrayList != null) {
                    i10 = arrayList.size();
                } else {
                    i10 = 0;
                }
                if (i10 <= 0 || !L(this.f3438w)) {
                    z10 = false;
                }
                bVar2.f2054a = z10;
                Function0<Unit> function02 = bVar2.f2056c;
                if (function02 != null) {
                    function02.invoke();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean l(@NonNull MenuItem menuItem) {
        boolean z10;
        if (this.f3436t < 1) {
            return false;
        }
        for (Fragment fragment : this.f3420c.f()) {
            if (fragment != null) {
                if (!fragment.H) {
                    if (fragment.K && fragment.L && fragment.S(menuItem)) {
                        z10 = true;
                    } else {
                        z10 = fragment.C.l(menuItem);
                    }
                } else {
                    z10 = false;
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void m() {
        if (this.f3436t < 1) {
            return;
        }
        for (Fragment fragment : this.f3420c.f()) {
            if (fragment != null && !fragment.H) {
                fragment.C.m();
            }
        }
    }

    public final void n(Fragment fragment) {
        if (fragment != null && fragment.equals(x(fragment.f3301f))) {
            fragment.A.getClass();
            boolean L = L(fragment);
            Boolean bool = fragment.f3306s;
            if (bool == null || bool.booleanValue() != L) {
                fragment.f3306s = Boolean.valueOf(L);
                i0 i0Var = fragment.C;
                i0Var.k0();
                i0Var.n(i0Var.f3439x);
            }
        }
    }

    public final boolean o() {
        boolean z10;
        boolean z11;
        if (this.f3436t < 1) {
            return false;
        }
        boolean z12 = false;
        for (Fragment fragment : this.f3420c.f()) {
            if (fragment != null && K(fragment)) {
                if (!fragment.H) {
                    if (fragment.K && fragment.L) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z10 = fragment.C.o() | z11;
                } else {
                    z10 = false;
                }
                if (z10) {
                    z12 = true;
                }
            }
        }
        return z12;
    }

    public final void p(int i10) {
        try {
            this.f3419b = true;
            for (p0 p0Var : this.f3420c.f3550b.values()) {
                if (p0Var != null) {
                    p0Var.f3534e = i10;
                }
            }
            N(i10, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((c1) it.next()).e();
            }
            this.f3419b = false;
            u(true);
        } catch (Throwable th2) {
            this.f3419b = false;
            throw th2;
        }
    }

    public final void q() {
        if (this.I) {
            this.I = false;
            h0();
        }
    }

    public final void r(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String h10 = a0.f.h(str, "    ");
        r0 r0Var = this.f3420c;
        r0Var.getClass();
        String str2 = str + "    ";
        HashMap<String, p0> hashMap = r0Var.f3550b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (p0 p0Var : hashMap.values()) {
                printWriter.print(str);
                if (p0Var != null) {
                    Fragment fragment = p0Var.f3532c;
                    printWriter.println(fragment);
                    fragment.q(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList<Fragment> arrayList = r0Var.f3549a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size3; i10++) {
                Fragment fragment2 = arrayList.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList2 = this.f3422e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size2; i11++) {
                Fragment fragment3 = this.f3422e.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f3421d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size; i12++) {
                androidx.fragment.app.a aVar = this.f3421d.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.l(h10, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3425i.get());
        synchronized (this.f3418a) {
            int size4 = this.f3418a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i13 = 0; i13 < size4; i13++) {
                    Object obj = (p) this.f3418a.get(i13);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i13);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.u);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3437v);
        if (this.f3438w != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3438w);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3436t);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.F);
        printWriter.print(" mStopped=");
        printWriter.print(this.G);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.H);
        if (this.E) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.E);
        }
    }

    public final void s(@NonNull p pVar, boolean z10) {
        if (!z10) {
            if (this.u == null) {
                if (this.H) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (M()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f3418a) {
            if (this.u == null) {
                if (z10) {
                } else {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f3418a.add(pVar);
                a0();
            }
        }
    }

    public final void t(boolean z10) {
        if (!this.f3419b) {
            if (this.u == null) {
                if (this.H) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (Looper.myLooper() == this.u.f3340c.getLooper()) {
                if (!z10 && M()) {
                    throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
                }
                if (this.J == null) {
                    this.J = new ArrayList<>();
                    this.K = new ArrayList<>();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f3438w;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f3438w)));
            sb2.append("}");
        } else {
            a0<?> a0Var = this.u;
            if (a0Var != null) {
                sb2.append(a0Var.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.u)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final boolean u(boolean z10) {
        boolean z11;
        t(z10);
        boolean z12 = false;
        while (true) {
            ArrayList<androidx.fragment.app.a> arrayList = this.J;
            ArrayList<Boolean> arrayList2 = this.K;
            synchronized (this.f3418a) {
                if (this.f3418a.isEmpty()) {
                    z11 = false;
                } else {
                    try {
                        int size = this.f3418a.size();
                        z11 = false;
                        for (int i10 = 0; i10 < size; i10++) {
                            z11 |= this.f3418a.get(i10).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (z11) {
                z12 = true;
                this.f3419b = true;
                try {
                    W(this.J, this.K);
                } finally {
                    d();
                }
            } else {
                k0();
                q();
                this.f3420c.f3550b.values().removeAll(Collections.singleton(null));
                return z12;
            }
        }
    }

    public final void v(@NonNull p pVar, boolean z10) {
        if (z10 && (this.u == null || this.H)) {
            return;
        }
        t(z10);
        if (pVar.a(this.J, this.K)) {
            this.f3419b = true;
            try {
                W(this.J, this.K);
            } finally {
                d();
            }
        }
        k0();
        q();
        this.f3420c.f3550b.values().removeAll(Collections.singleton(null));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:178:0x0322. Please report as an issue. */
    public final void w(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i10, int i11) {
        ViewGroup viewGroup;
        r0 r0Var;
        r0 r0Var2;
        r0 r0Var3;
        int i12;
        int i13;
        int i14;
        ArrayList<androidx.fragment.app.a> arrayList3 = arrayList;
        ArrayList<Boolean> arrayList4 = arrayList2;
        boolean z10 = arrayList3.get(i10).f3569p;
        ArrayList<Fragment> arrayList5 = this.L;
        if (arrayList5 == null) {
            this.L = new ArrayList<>();
        } else {
            arrayList5.clear();
        }
        ArrayList<Fragment> arrayList6 = this.L;
        r0 r0Var4 = this.f3420c;
        arrayList6.addAll(r0Var4.f());
        Fragment fragment = this.f3439x;
        int i15 = i10;
        boolean z11 = false;
        while (true) {
            int i16 = 1;
            if (i15 < i11) {
                androidx.fragment.app.a aVar = arrayList3.get(i15);
                if (!arrayList4.get(i15).booleanValue()) {
                    ArrayList<Fragment> arrayList7 = this.L;
                    int i17 = 0;
                    while (true) {
                        ArrayList<s0.a> arrayList8 = aVar.f3555a;
                        if (i17 < arrayList8.size()) {
                            s0.a aVar2 = arrayList8.get(i17);
                            int i18 = aVar2.f3570a;
                            if (i18 != i16) {
                                if (i18 != 2) {
                                    if (i18 != 3 && i18 != 6) {
                                        if (i18 != 7) {
                                            if (i18 == 8) {
                                                arrayList8.add(i17, new s0.a(9, fragment, 0));
                                                aVar2.f3572c = true;
                                                i17++;
                                                fragment = aVar2.f3571b;
                                            }
                                        } else {
                                            r0Var3 = r0Var4;
                                            i12 = 1;
                                        }
                                    } else {
                                        arrayList7.remove(aVar2.f3571b);
                                        Fragment fragment2 = aVar2.f3571b;
                                        if (fragment2 == fragment) {
                                            arrayList8.add(i17, new s0.a(9, fragment2));
                                            i17++;
                                            r0Var3 = r0Var4;
                                            i12 = 1;
                                            fragment = null;
                                        }
                                    }
                                    r0Var3 = r0Var4;
                                    i12 = 1;
                                } else {
                                    Fragment fragment3 = aVar2.f3571b;
                                    int i19 = fragment3.F;
                                    int size = arrayList7.size() - 1;
                                    boolean z12 = false;
                                    while (size >= 0) {
                                        r0 r0Var5 = r0Var4;
                                        Fragment fragment4 = arrayList7.get(size);
                                        if (fragment4.F == i19) {
                                            if (fragment4 == fragment3) {
                                                i13 = i19;
                                                z12 = true;
                                            } else {
                                                if (fragment4 == fragment) {
                                                    i13 = i19;
                                                    i14 = 0;
                                                    arrayList8.add(i17, new s0.a(9, fragment4, 0));
                                                    i17++;
                                                    fragment = null;
                                                } else {
                                                    i13 = i19;
                                                    i14 = 0;
                                                }
                                                s0.a aVar3 = new s0.a(3, fragment4, i14);
                                                aVar3.f3573d = aVar2.f3573d;
                                                aVar3.f3575f = aVar2.f3575f;
                                                aVar3.f3574e = aVar2.f3574e;
                                                aVar3.f3576g = aVar2.f3576g;
                                                arrayList8.add(i17, aVar3);
                                                arrayList7.remove(fragment4);
                                                i17++;
                                                fragment = fragment;
                                            }
                                        } else {
                                            i13 = i19;
                                        }
                                        size--;
                                        i19 = i13;
                                        r0Var4 = r0Var5;
                                    }
                                    r0Var3 = r0Var4;
                                    i12 = 1;
                                    if (z12) {
                                        arrayList8.remove(i17);
                                        i17--;
                                    } else {
                                        aVar2.f3570a = 1;
                                        aVar2.f3572c = true;
                                        arrayList7.add(fragment3);
                                    }
                                }
                                i17 += i12;
                                i16 = i12;
                                r0Var4 = r0Var3;
                            } else {
                                r0Var3 = r0Var4;
                                i12 = i16;
                            }
                            arrayList7.add(aVar2.f3571b);
                            i17 += i12;
                            i16 = i12;
                            r0Var4 = r0Var3;
                        } else {
                            r0Var2 = r0Var4;
                        }
                    }
                } else {
                    r0Var2 = r0Var4;
                    int i20 = 1;
                    ArrayList<Fragment> arrayList9 = this.L;
                    ArrayList<s0.a> arrayList10 = aVar.f3555a;
                    int size2 = arrayList10.size() - 1;
                    while (size2 >= 0) {
                        s0.a aVar4 = arrayList10.get(size2);
                        int i21 = aVar4.f3570a;
                        if (i21 != i20) {
                            if (i21 != 3) {
                                switch (i21) {
                                    case 8:
                                        fragment = null;
                                        break;
                                    case 9:
                                        fragment = aVar4.f3571b;
                                        break;
                                    case 10:
                                        aVar4.f3577i = aVar4.h;
                                        break;
                                }
                                size2--;
                                i20 = 1;
                            }
                            arrayList9.add(aVar4.f3571b);
                            size2--;
                            i20 = 1;
                        }
                        arrayList9.remove(aVar4.f3571b);
                        size2--;
                        i20 = 1;
                    }
                }
                if (!z11 && !aVar.f3561g) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                i15++;
                arrayList3 = arrayList;
                arrayList4 = arrayList2;
                r0Var4 = r0Var2;
            } else {
                r0 r0Var6 = r0Var4;
                this.L.clear();
                if (!z10 && this.f3436t >= 1) {
                    for (int i22 = i10; i22 < i11; i22++) {
                        Iterator<s0.a> it = arrayList.get(i22).f3555a.iterator();
                        while (it.hasNext()) {
                            Fragment fragment5 = it.next().f3571b;
                            if (fragment5 != null && fragment5.A != null) {
                                r0Var = r0Var6;
                                r0Var.g(f(fragment5));
                            } else {
                                r0Var = r0Var6;
                            }
                            r0Var6 = r0Var;
                        }
                    }
                }
                for (int i23 = i10; i23 < i11; i23++) {
                    androidx.fragment.app.a aVar5 = arrayList.get(i23);
                    if (arrayList2.get(i23).booleanValue()) {
                        aVar5.f(-1);
                        ArrayList<s0.a> arrayList11 = aVar5.f3555a;
                        for (int size3 = arrayList11.size() - 1; size3 >= 0; size3--) {
                            s0.a aVar6 = arrayList11.get(size3);
                            Fragment fragment6 = aVar6.f3571b;
                            if (fragment6 != null) {
                                if (fragment6.R != null) {
                                    fragment6.r().f3316a = true;
                                }
                                int i24 = aVar5.f3560f;
                                int i25 = 8194;
                                int i26 = 4097;
                                if (i24 != 4097) {
                                    if (i24 != 8194) {
                                        i25 = 8197;
                                        i26 = 4100;
                                        if (i24 != 8197) {
                                            if (i24 != 4099) {
                                                if (i24 != 4100) {
                                                    i25 = 0;
                                                }
                                            } else {
                                                i25 = 4099;
                                            }
                                        }
                                    }
                                    i25 = i26;
                                }
                                if (fragment6.R != null || i25 != 0) {
                                    fragment6.r();
                                    fragment6.R.f3321f = i25;
                                }
                                ArrayList<String> arrayList12 = aVar5.f3568o;
                                ArrayList<String> arrayList13 = aVar5.f3567n;
                                fragment6.r();
                                Fragment.d dVar = fragment6.R;
                                dVar.f3322g = arrayList12;
                                dVar.h = arrayList13;
                            }
                            int i27 = aVar6.f3570a;
                            h0 h0Var = aVar5.f3335q;
                            switch (i27) {
                                case 1:
                                    fragment6.j0(aVar6.f3573d, aVar6.f3574e, aVar6.f3575f, aVar6.f3576g);
                                    h0Var.b0(fragment6, true);
                                    h0Var.V(fragment6);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar6.f3570a);
                                case 3:
                                    fragment6.j0(aVar6.f3573d, aVar6.f3574e, aVar6.f3575f, aVar6.f3576g);
                                    h0Var.a(fragment6);
                                    break;
                                case 4:
                                    fragment6.j0(aVar6.f3573d, aVar6.f3574e, aVar6.f3575f, aVar6.f3576g);
                                    h0Var.getClass();
                                    g0(fragment6);
                                    break;
                                case 5:
                                    fragment6.j0(aVar6.f3573d, aVar6.f3574e, aVar6.f3575f, aVar6.f3576g);
                                    h0Var.b0(fragment6, true);
                                    h0Var.G(fragment6);
                                    break;
                                case 6:
                                    fragment6.j0(aVar6.f3573d, aVar6.f3574e, aVar6.f3575f, aVar6.f3576g);
                                    h0Var.c(fragment6);
                                    break;
                                case 7:
                                    fragment6.j0(aVar6.f3573d, aVar6.f3574e, aVar6.f3575f, aVar6.f3576g);
                                    h0Var.b0(fragment6, true);
                                    h0Var.g(fragment6);
                                    break;
                                case 8:
                                    h0Var.e0(null);
                                    break;
                                case 9:
                                    h0Var.e0(fragment6);
                                    break;
                                case 10:
                                    h0Var.d0(fragment6, aVar6.h);
                                    break;
                            }
                        }
                    } else {
                        aVar5.f(1);
                        ArrayList<s0.a> arrayList14 = aVar5.f3555a;
                        int size4 = arrayList14.size();
                        for (int i28 = 0; i28 < size4; i28++) {
                            s0.a aVar7 = arrayList14.get(i28);
                            Fragment fragment7 = aVar7.f3571b;
                            if (fragment7 != null) {
                                if (fragment7.R != null) {
                                    fragment7.r().f3316a = false;
                                }
                                int i29 = aVar5.f3560f;
                                if (fragment7.R != null || i29 != 0) {
                                    fragment7.r();
                                    fragment7.R.f3321f = i29;
                                }
                                ArrayList<String> arrayList15 = aVar5.f3567n;
                                ArrayList<String> arrayList16 = aVar5.f3568o;
                                fragment7.r();
                                Fragment.d dVar2 = fragment7.R;
                                dVar2.f3322g = arrayList15;
                                dVar2.h = arrayList16;
                            }
                            int i30 = aVar7.f3570a;
                            h0 h0Var2 = aVar5.f3335q;
                            switch (i30) {
                                case 1:
                                    fragment7.j0(aVar7.f3573d, aVar7.f3574e, aVar7.f3575f, aVar7.f3576g);
                                    h0Var2.b0(fragment7, false);
                                    h0Var2.a(fragment7);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar7.f3570a);
                                case 3:
                                    fragment7.j0(aVar7.f3573d, aVar7.f3574e, aVar7.f3575f, aVar7.f3576g);
                                    h0Var2.V(fragment7);
                                case 4:
                                    fragment7.j0(aVar7.f3573d, aVar7.f3574e, aVar7.f3575f, aVar7.f3576g);
                                    h0Var2.G(fragment7);
                                case 5:
                                    fragment7.j0(aVar7.f3573d, aVar7.f3574e, aVar7.f3575f, aVar7.f3576g);
                                    h0Var2.b0(fragment7, false);
                                    g0(fragment7);
                                case 6:
                                    fragment7.j0(aVar7.f3573d, aVar7.f3574e, aVar7.f3575f, aVar7.f3576g);
                                    h0Var2.g(fragment7);
                                case 7:
                                    fragment7.j0(aVar7.f3573d, aVar7.f3574e, aVar7.f3575f, aVar7.f3576g);
                                    h0Var2.b0(fragment7, false);
                                    h0Var2.c(fragment7);
                                case 8:
                                    h0Var2.e0(fragment7);
                                case 9:
                                    h0Var2.e0(null);
                                case 10:
                                    h0Var2.d0(fragment7, aVar7.f3577i);
                            }
                        }
                    }
                }
                boolean booleanValue = arrayList2.get(i11 - 1).booleanValue();
                for (int i31 = i10; i31 < i11; i31++) {
                    androidx.fragment.app.a aVar8 = arrayList.get(i31);
                    if (booleanValue) {
                        for (int size5 = aVar8.f3555a.size() - 1; size5 >= 0; size5--) {
                            Fragment fragment8 = aVar8.f3555a.get(size5).f3571b;
                            if (fragment8 != null) {
                                f(fragment8).k();
                            }
                        }
                    } else {
                        Iterator<s0.a> it2 = aVar8.f3555a.iterator();
                        while (it2.hasNext()) {
                            Fragment fragment9 = it2.next().f3571b;
                            if (fragment9 != null) {
                                f(fragment9).k();
                            }
                        }
                    }
                }
                N(this.f3436t, true);
                HashSet hashSet = new HashSet();
                for (int i32 = i10; i32 < i11; i32++) {
                    Iterator<s0.a> it3 = arrayList.get(i32).f3555a.iterator();
                    while (it3.hasNext()) {
                        Fragment fragment10 = it3.next().f3571b;
                        if (fragment10 != null && (viewGroup = fragment10.N) != null) {
                            hashSet.add(c1.f(viewGroup, F()));
                        }
                    }
                }
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    c1 c1Var = (c1) it4.next();
                    c1Var.f3370d = booleanValue;
                    c1Var.g();
                    c1Var.c();
                }
                for (int i33 = i10; i33 < i11; i33++) {
                    androidx.fragment.app.a aVar9 = arrayList.get(i33);
                    if (arrayList2.get(i33).booleanValue() && aVar9.f3337s >= 0) {
                        aVar9.f3337s = -1;
                    }
                    aVar9.getClass();
                }
                return;
            }
        }
    }

    public final Fragment x(@NonNull String str) {
        return this.f3420c.b(str);
    }

    public final Fragment y(int i10) {
        r0 r0Var = this.f3420c;
        ArrayList<Fragment> arrayList = r0Var.f3549a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment fragment = arrayList.get(size);
                if (fragment != null && fragment.E == i10) {
                    return fragment;
                }
            } else {
                for (p0 p0Var : r0Var.f3550b.values()) {
                    if (p0Var != null) {
                        Fragment fragment2 = p0Var.f3532c;
                        if (fragment2.E == i10) {
                            return fragment2;
                        }
                    }
                }
                return null;
            }
        }
    }

    public final Fragment z(String str) {
        r0 r0Var = this.f3420c;
        if (str != null) {
            ArrayList<Fragment> arrayList = r0Var.f3549a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                Fragment fragment = arrayList.get(size);
                if (fragment != null && str.equals(fragment.G)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (p0 p0Var : r0Var.f3550b.values()) {
                if (p0Var != null) {
                    Fragment fragment2 = p0Var.f3532c;
                    if (str.equals(fragment2.G)) {
                        return fragment2;
                    }
                }
            }
        } else {
            r0Var.getClass();
        }
        return null;
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class n implements Parcelable {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public final String f3454a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3455b;

        /* compiled from: FragmentManager.java */
        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<n> {
            @Override // android.os.Parcelable.Creator
            public final n createFromParcel(Parcel parcel) {
                return new n(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final n[] newArray(int i10) {
                return new n[i10];
            }
        }

        public n(@NonNull String str, int i10) {
            this.f3454a = str;
            this.f3455b = i10;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f3454a);
            parcel.writeInt(this.f3455b);
        }

        public n(@NonNull Parcel parcel) {
            this.f3454a = parcel.readString();
            this.f3455b = parcel.readInt();
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static abstract class m {
        public void d(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        }

        public void e(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        }

        public void f(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        }

        public void i(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        }

        public void k(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        }

        public void l(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        }

        public void n(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        }

        @Deprecated
        public void a(@NonNull h0 h0Var, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void b(@NonNull h0 h0Var, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void c(@NonNull h0 h0Var, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void g(@NonNull h0 h0Var, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void h(@NonNull h0 h0Var, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void j(@NonNull h0 h0Var, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void m(@NonNull h0 h0Var, @NonNull Fragment fragment, @NonNull View view, Bundle bundle) {
        }
    }
}
