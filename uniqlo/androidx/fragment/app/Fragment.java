package androidx.fragment.app;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.h0;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import s1.c;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.r, androidx.lifecycle.u0, androidx.lifecycle.h, q4.e {
    public static final Object e0 = new Object();
    public h0 A;
    public a0<?> B;
    public Fragment D;
    public int E;
    public int F;
    public String G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean M;
    public ViewGroup N;
    public View O;
    public boolean P;
    public d R;
    public boolean S;
    public boolean T;
    public String U;
    public androidx.lifecycle.t W;
    public a1 X;
    public androidx.lifecycle.l0 Z;

    /* renamed from: a0, reason: collision with root package name */
    public q4.d f3293a0;

    /* renamed from: b, reason: collision with root package name */
    public Bundle f3294b;

    /* renamed from: c, reason: collision with root package name */
    public SparseArray<Parcelable> f3296c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f3298d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f3300e;

    /* renamed from: i, reason: collision with root package name */
    public Bundle f3302i;

    /* renamed from: p, reason: collision with root package name */
    public Fragment f3303p;

    /* renamed from: r, reason: collision with root package name */
    public int f3305r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3307t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3308v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3309w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f3310x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f3311y;

    /* renamed from: z, reason: collision with root package name */
    public int f3312z;

    /* renamed from: a, reason: collision with root package name */
    public int f3292a = -1;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public String f3301f = UUID.randomUUID().toString();

    /* renamed from: q, reason: collision with root package name */
    public String f3304q = null;

    /* renamed from: s, reason: collision with root package name */
    public Boolean f3306s = null;

    @NonNull
    public i0 C = new i0();
    public boolean L = true;
    public boolean Q = true;
    public k.b V = k.b.RESUMED;
    public final androidx.lifecycle.x<androidx.lifecycle.r> Y = new androidx.lifecycle.x<>();

    /* renamed from: b0, reason: collision with root package name */
    public final AtomicInteger f3295b0 = new AtomicInteger();

    /* renamed from: c0, reason: collision with root package name */
    public final ArrayList<e> f3297c0 = new ArrayList<>();

    /* renamed from: d0, reason: collision with root package name */
    public final a f3299d0 = new a();

    /* loaded from: classes.dex */
    public static class InstantiationException extends RuntimeException {
        public InstantiationException(@NonNull String str, Exception exc) {
            super(str, exc);
        }
    }

    /* loaded from: classes.dex */
    public class a extends e {
        public a() {
        }

        @Override // androidx.fragment.app.Fragment.e
        public final void a() {
            Fragment fragment = Fragment.this;
            fragment.f3293a0.a();
            androidx.lifecycle.h0.b(fragment);
        }
    }

    /* loaded from: classes.dex */
    public class b extends x {
        public b() {
        }

        @Override // androidx.fragment.app.x
        public final View e(int i10) {
            Fragment fragment = Fragment.this;
            View view = fragment.O;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException(ag.x.g("Fragment ", fragment, " does not have a view"));
        }

        @Override // androidx.fragment.app.x
        public final boolean f() {
            if (Fragment.this.O != null) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class c implements q.a<Void, f.g> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Fragment f3315a;

        public c(dp.b bVar) {
            this.f3315a = bVar;
        }

        @Override // q.a, la.p.a, fq.c, ba.g
        public final Object apply(Object obj) {
            Fragment fragment = this.f3315a;
            Object obj2 = fragment.B;
            if (obj2 instanceof f.h) {
                return ((f.h) obj2).getActivityResultRegistry();
            }
            return fragment.f0().getActivityResultRegistry();
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public boolean f3316a;

        /* renamed from: b, reason: collision with root package name */
        public int f3317b;

        /* renamed from: c, reason: collision with root package name */
        public int f3318c;

        /* renamed from: d, reason: collision with root package name */
        public int f3319d;

        /* renamed from: e, reason: collision with root package name */
        public int f3320e;

        /* renamed from: f, reason: collision with root package name */
        public int f3321f;

        /* renamed from: g, reason: collision with root package name */
        public ArrayList<String> f3322g;
        public ArrayList<String> h;

        /* renamed from: i, reason: collision with root package name */
        public Object f3323i = null;

        /* renamed from: j, reason: collision with root package name */
        public final Object f3324j;

        /* renamed from: k, reason: collision with root package name */
        public final Object f3325k;

        /* renamed from: l, reason: collision with root package name */
        public Object f3326l;

        /* renamed from: m, reason: collision with root package name */
        public Object f3327m;

        /* renamed from: n, reason: collision with root package name */
        public float f3328n;

        /* renamed from: o, reason: collision with root package name */
        public View f3329o;

        public d() {
            Object obj = Fragment.e0;
            this.f3324j = obj;
            this.f3325k = obj;
            this.f3326l = null;
            this.f3327m = obj;
            this.f3328n = 1.0f;
            this.f3329o = null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {
        public abstract void a();
    }

    public Fragment() {
        B();
    }

    @NonNull
    public final a1 A() {
        a1 a1Var = this.X;
        if (a1Var != null) {
            return a1Var;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public final void B() {
        this.W = new androidx.lifecycle.t(this);
        Intrinsics.checkNotNullParameter(this, "owner");
        this.f3293a0 = new q4.d(this);
        this.Z = null;
        ArrayList<e> arrayList = this.f3297c0;
        a aVar = this.f3299d0;
        if (!arrayList.contains(aVar)) {
            if (this.f3292a >= 0) {
                aVar.a();
            } else {
                arrayList.add(aVar);
            }
        }
    }

    public final void C() {
        B();
        this.U = this.f3301f;
        this.f3301f = UUID.randomUUID().toString();
        this.f3307t = false;
        this.u = false;
        this.f3308v = false;
        this.f3309w = false;
        this.f3310x = false;
        this.f3312z = 0;
        this.A = null;
        this.C = new i0();
        this.B = null;
        this.E = 0;
        this.F = 0;
        this.G = null;
        this.H = false;
        this.I = false;
    }

    public final boolean D() {
        if (this.B != null && this.f3307t) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        boolean E;
        if (!this.H) {
            h0 h0Var = this.A;
            if (h0Var == null) {
                return false;
            }
            Fragment fragment = this.D;
            h0Var.getClass();
            if (fragment == null) {
                E = false;
            } else {
                E = fragment.E();
            }
            if (!E) {
                return false;
            }
        }
        return true;
    }

    public final boolean F() {
        if (this.f3312z > 0) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        if (this.f3292a >= 7) {
            return true;
        }
        return false;
    }

    @Deprecated
    public void H() {
        this.M = true;
    }

    @Deprecated
    public void I(int i10, int i11, Intent intent) {
        if (h0.H(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    public void J(@NonNull Context context) {
        Activity activity;
        this.M = true;
        a0<?> a0Var = this.B;
        if (a0Var == null) {
            activity = null;
        } else {
            activity = a0Var.f3338a;
        }
        if (activity != null) {
            this.M = true;
        }
    }

    public void K(Bundle bundle) {
        boolean z10;
        Parcelable parcelable;
        this.M = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.C.X(parcelable);
            i0 i0Var = this.C;
            i0Var.F = false;
            i0Var.G = false;
            i0Var.M.f3486q = false;
            i0Var.p(1);
        }
        i0 i0Var2 = this.C;
        if (i0Var2.f3436t >= 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            i0Var2.F = false;
            i0Var2.G = false;
            i0Var2.M.f3486q = false;
            i0Var2.p(1);
        }
    }

    public View M(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void N() {
        this.M = true;
    }

    public void O() {
        this.M = true;
    }

    public void P() {
        this.M = true;
    }

    @NonNull
    public LayoutInflater Q(Bundle bundle) {
        a0<?> a0Var = this.B;
        if (a0Var != null) {
            LayoutInflater i10 = a0Var.i();
            i10.setFactory2(this.C.f3423f);
            return i10;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public boolean S(@NonNull MenuItem menuItem) {
        return false;
    }

    public void T() {
        this.M = true;
    }

    public void V() {
        this.M = true;
    }

    public void X() {
        this.M = true;
    }

    public void Y() {
        this.M = true;
    }

    public void a0(Bundle bundle) {
        this.M = true;
    }

    public final boolean b0() {
        if (!this.H) {
            return this.C.h();
        }
        return false;
    }

    public void c0(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.C.O();
        boolean z10 = true;
        this.f3311y = true;
        this.X = new a1(this, getViewModelStore());
        View M = M(layoutInflater, viewGroup, bundle);
        this.O = M;
        if (M != null) {
            this.X.b();
            androidx.lifecycle.v0.a(this.O, this.X);
            View view = this.O;
            a1 a1Var = this.X;
            Intrinsics.checkNotNullParameter(view, "<this>");
            view.setTag(R.id.view_tree_view_model_store_owner, a1Var);
            q4.f.a(this.O, this.X);
            this.Y.h(this.X);
            return;
        }
        if (this.X.f3345d == null) {
            z10 = false;
        }
        if (!z10) {
            this.X = null;
            return;
        }
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    @NonNull
    public final <I, O> f.c<I> d0(@NonNull g.a<I, O> aVar, @NonNull f.b<O> bVar) {
        dp.b bVar2 = (dp.b) this;
        c cVar = new c(bVar2);
        if (this.f3292a <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            q qVar = new q(bVar2, cVar, atomicReference, aVar, bVar);
            if (this.f3292a >= 0) {
                qVar.a();
            } else {
                this.f3297c0.add(qVar);
            }
            return new o(atomicReference);
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
    }

    @Deprecated
    public final void e0(int i10, @NonNull String[] strArr) {
        if (this.B != null) {
            h0 w10 = w();
            if (w10.C != null) {
                w10.D.addLast(new h0.n(this.f3301f, i10));
                w10.C.a(strArr);
                return;
            }
            w10.u.getClass();
            return;
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " not attached to Activity"));
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @NonNull
    public final v f0() {
        v s10 = s();
        if (s10 != null) {
            return s10;
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " not attached to an activity."));
    }

    @NonNull
    public final Context g0() {
        Context u = u();
        if (u != null) {
            return u;
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " not attached to a context."));
    }

    @Override // androidx.lifecycle.h
    @NonNull
    public final w1.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = g0().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        if (application == null && h0.H(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + g0().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        w1.b bVar = new w1.b();
        if (application != null) {
            bVar.b(androidx.lifecycle.q0.f3754a, application);
        }
        bVar.b(androidx.lifecycle.h0.f3718a, this);
        bVar.b(androidx.lifecycle.h0.f3719b, this);
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            bVar.b(androidx.lifecycle.h0.f3720c, bundle);
        }
        return bVar;
    }

    @Override // androidx.lifecycle.h
    @NonNull
    public final r0.b getDefaultViewModelProviderFactory() {
        Application application;
        if (this.A != null) {
            if (this.Z == null) {
                Context applicationContext = g0().getApplicationContext();
                while (true) {
                    if (applicationContext instanceof ContextWrapper) {
                        if (applicationContext instanceof Application) {
                            application = (Application) applicationContext;
                            break;
                        }
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    } else {
                        application = null;
                        break;
                    }
                }
                if (application == null && h0.H(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + g0().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                this.Z = new androidx.lifecycle.l0(application, this, this.f3302i);
            }
            return this.Z;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // androidx.lifecycle.r
    @NonNull
    public final androidx.lifecycle.k getLifecycle() {
        return this.W;
    }

    @Override // q4.e
    @NonNull
    public final q4.c getSavedStateRegistry() {
        return this.f3293a0.f28099b;
    }

    @Override // androidx.lifecycle.u0
    @NonNull
    public final androidx.lifecycle.t0 getViewModelStore() {
        if (this.A != null) {
            if (v() != k.b.INITIALIZED.ordinal()) {
                HashMap<String, androidx.lifecycle.t0> hashMap = this.A.M.f3483f;
                androidx.lifecycle.t0 t0Var = hashMap.get(this.f3301f);
                if (t0Var == null) {
                    androidx.lifecycle.t0 t0Var2 = new androidx.lifecycle.t0();
                    hashMap.put(this.f3301f, t0Var2);
                    return t0Var2;
                }
                return t0Var;
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @NonNull
    public final Fragment h0() {
        Fragment fragment = this.D;
        if (fragment == null) {
            if (u() == null) {
                throw new IllegalStateException(ag.x.g("Fragment ", this, " is not attached to any Fragment or host"));
            }
            throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + u());
        }
        return fragment;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public final View i0() {
        View view = this.O;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public final void j0(int i10, int i11, int i12, int i13) {
        if (this.R == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        r().f3317b = i10;
        r().f3318c = i11;
        r().f3319d = i12;
        r().f3320e = i13;
    }

    public final void k0(Bundle bundle) {
        boolean M;
        h0 h0Var = this.A;
        if (h0Var != null) {
            if (h0Var == null) {
                M = false;
            } else {
                M = h0Var.M();
            }
            if (M) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f3302i = bundle;
    }

    @Deprecated
    public final void l0() {
        if (!this.K) {
            this.K = true;
            if (D() && !E()) {
                this.B.k();
            }
        }
    }

    public final void m0(boolean z10) {
        if (this.L != z10) {
            this.L = z10;
            if (this.K && D() && !E()) {
                this.B.k();
            }
        }
    }

    @Deprecated
    public final void n0(int i10, Fragment targetFragment) {
        h0 h0Var;
        if (targetFragment != null) {
            c.b bVar = s1.c.f30280a;
            Intrinsics.checkNotNullParameter(this, "violatingFragment");
            Intrinsics.checkNotNullParameter(targetFragment, "targetFragment");
            SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(this, targetFragment, i10);
            s1.c.c(setTargetFragmentUsageViolation);
            c.b a10 = s1.c.a(this);
            if (a10.f30282a.contains(c.a.DETECT_TARGET_FRAGMENT_USAGE) && s1.c.e(a10, getClass(), SetTargetFragmentUsageViolation.class)) {
                s1.c.b(a10, setTargetFragmentUsageViolation);
            }
        }
        h0 h0Var2 = this.A;
        if (targetFragment != null) {
            h0Var = targetFragment.A;
        } else {
            h0Var = null;
        }
        if (h0Var2 != null && h0Var != null && h0Var2 != h0Var) {
            throw new IllegalArgumentException(ag.x.g("Fragment ", targetFragment, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (Fragment fragment = targetFragment; fragment != null; fragment = fragment.z(false)) {
            if (fragment.equals(this)) {
                throw new IllegalArgumentException("Setting " + targetFragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (targetFragment == null) {
            this.f3304q = null;
            this.f3303p = null;
        } else if (this.A != null && targetFragment.A != null) {
            this.f3304q = targetFragment.f3301f;
            this.f3303p = null;
        } else {
            this.f3304q = null;
            this.f3303p = targetFragment;
        }
        this.f3305r = i10;
    }

    @Deprecated
    public final void o0(boolean z10) {
        c.b bVar = s1.c.f30280a;
        Intrinsics.checkNotNullParameter(this, "fragment");
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(this, z10);
        s1.c.c(setUserVisibleHintViolation);
        c.b a10 = s1.c.a(this);
        if (a10.f30282a.contains(c.a.DETECT_SET_USER_VISIBLE_HINT) && s1.c.e(a10, getClass(), SetUserVisibleHintViolation.class)) {
            s1.c.b(a10, setUserVisibleHintViolation);
        }
        boolean z11 = true;
        if (!this.Q && z10 && this.f3292a < 5 && this.A != null && D() && this.T) {
            h0 h0Var = this.A;
            p0 f10 = h0Var.f(this);
            Fragment fragment = f10.f3532c;
            if (fragment.P) {
                if (h0Var.f3419b) {
                    h0Var.I = true;
                } else {
                    fragment.P = false;
                    f10.k();
                }
            }
        }
        this.Q = z10;
        if (this.f3292a >= 5 || z10) {
            z11 = false;
        }
        this.P = z11;
        if (this.f3294b != null) {
            this.f3300e = Boolean.valueOf(z10);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        this.M = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(@NonNull ContextMenu contextMenu, @NonNull View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        f0().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.M = true;
    }

    @NonNull
    public x p() {
        return new b();
    }

    public final boolean p0(@NonNull String str) {
        a0<?> a0Var = this.B;
        if (a0Var != null) {
            return a0Var.j(str);
        }
        return false;
    }

    public void q(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.E));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.F));
        printWriter.print(" mTag=");
        printWriter.println(this.G);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f3292a);
        printWriter.print(" mWho=");
        printWriter.print(this.f3301f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f3312z);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f3307t);
        printWriter.print(" mRemoving=");
        printWriter.print(this.u);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f3308v);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f3309w);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.H);
        printWriter.print(" mDetached=");
        printWriter.print(this.I);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.L);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.K);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.J);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Q);
        if (this.A != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.A);
        }
        if (this.B != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.B);
        }
        if (this.D != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.D);
        }
        if (this.f3302i != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f3302i);
        }
        if (this.f3294b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f3294b);
        }
        if (this.f3296c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f3296c);
        }
        if (this.f3298d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f3298d);
        }
        int i17 = 0;
        Fragment z11 = z(false);
        if (z11 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(z11);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f3305r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        d dVar = this.R;
        if (dVar == null) {
            z10 = false;
        } else {
            z10 = dVar.f3316a;
        }
        printWriter.println(z10);
        d dVar2 = this.R;
        if (dVar2 == null) {
            i10 = 0;
        } else {
            i10 = dVar2.f3317b;
        }
        if (i10 != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            d dVar3 = this.R;
            if (dVar3 == null) {
                i16 = 0;
            } else {
                i16 = dVar3.f3317b;
            }
            printWriter.println(i16);
        }
        d dVar4 = this.R;
        if (dVar4 == null) {
            i11 = 0;
        } else {
            i11 = dVar4.f3318c;
        }
        if (i11 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            d dVar5 = this.R;
            if (dVar5 == null) {
                i15 = 0;
            } else {
                i15 = dVar5.f3318c;
            }
            printWriter.println(i15);
        }
        d dVar6 = this.R;
        if (dVar6 == null) {
            i12 = 0;
        } else {
            i12 = dVar6.f3319d;
        }
        if (i12 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            d dVar7 = this.R;
            if (dVar7 == null) {
                i14 = 0;
            } else {
                i14 = dVar7.f3319d;
            }
            printWriter.println(i14);
        }
        d dVar8 = this.R;
        if (dVar8 == null) {
            i13 = 0;
        } else {
            i13 = dVar8.f3320e;
        }
        if (i13 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            d dVar9 = this.R;
            if (dVar9 != null) {
                i17 = dVar9.f3320e;
            }
            printWriter.println(i17);
        }
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.N);
        }
        if (this.O != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.O);
        }
        if (u() != null) {
            x1.a.a(this).b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.C + ":");
        this.C.r(a0.f.h(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final void q0(Intent intent) {
        a0<?> a0Var = this.B;
        if (a0Var != null) {
            j0.a.startActivity(a0Var.f3339b, intent, null);
            return;
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " not attached to Activity"));
    }

    public final d r() {
        if (this.R == null) {
            this.R = new d();
        }
        return this.R;
    }

    @Deprecated
    public final void r0(Intent intent, int i10, Bundle bundle) {
        if (this.B != null) {
            h0 w10 = w();
            if (w10.A != null) {
                w10.D.addLast(new h0.n(this.f3301f, i10));
                if (intent != null && bundle != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
                }
                w10.A.a(intent);
                return;
            }
            a0<?> a0Var = w10.u;
            if (i10 == -1) {
                j0.a.startActivity(a0Var.f3339b, intent, bundle);
                return;
            } else {
                a0Var.getClass();
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " not attached to Activity"));
    }

    public final v s() {
        a0<?> a0Var = this.B;
        if (a0Var == null) {
            return null;
        }
        return (v) a0Var.f3338a;
    }

    @Deprecated
    public final void startActivityForResult(Intent intent, int i10) {
        r0(intent, i10, null);
    }

    @NonNull
    public final h0 t() {
        if (this.B != null) {
            return this.C;
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " has not been attached yet."));
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.f3301f);
        if (this.E != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.E));
        }
        if (this.G != null) {
            sb2.append(" tag=");
            sb2.append(this.G);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public final Context u() {
        a0<?> a0Var = this.B;
        if (a0Var == null) {
            return null;
        }
        return a0Var.f3339b;
    }

    public final int v() {
        k.b bVar = this.V;
        if (bVar != k.b.INITIALIZED && this.D != null) {
            return Math.min(bVar.ordinal(), this.D.v());
        }
        return bVar.ordinal();
    }

    @NonNull
    public final h0 w() {
        h0 h0Var = this.A;
        if (h0Var != null) {
            return h0Var;
        }
        throw new IllegalStateException(ag.x.g("Fragment ", this, " not associated with a fragment manager."));
    }

    @NonNull
    public final Resources x() {
        return g0().getResources();
    }

    @NonNull
    public final String y(int i10) {
        return x().getString(i10);
    }

    public final Fragment z(boolean z10) {
        String str;
        if (z10) {
            c.b bVar = s1.c.f30280a;
            Intrinsics.checkNotNullParameter(this, "fragment");
            GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(this);
            s1.c.c(getTargetFragmentUsageViolation);
            c.b a10 = s1.c.a(this);
            if (a10.f30282a.contains(c.a.DETECT_TARGET_FRAGMENT_USAGE) && s1.c.e(a10, getClass(), GetTargetFragmentUsageViolation.class)) {
                s1.c.b(a10, getTargetFragmentUsageViolation);
            }
        }
        Fragment fragment = this.f3303p;
        if (fragment != null) {
            return fragment;
        }
        h0 h0Var = this.A;
        if (h0Var != null && (str = this.f3304q) != null) {
            return h0Var.x(str);
        }
        return null;
    }

    /* loaded from: classes.dex */
    public static class f implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public final Bundle f3330a;

        /* loaded from: classes.dex */
        public class a implements Parcelable.ClassLoaderCreator<f> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new f[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }
        }

        public f(Bundle bundle) {
            this.f3330a = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeBundle(this.f3330a);
        }

        public f(@NonNull Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f3330a = readBundle;
            if (classLoader == null || readBundle == null) {
                return;
            }
            readBundle.setClassLoader(classLoader);
        }
    }

    public void R(boolean z10) {
    }

    public void W(@NonNull Bundle bundle) {
    }

    @Deprecated
    public void L(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
    }

    public void Z(@NonNull View view, Bundle bundle) {
    }

    @Deprecated
    public void U(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
    }
}
