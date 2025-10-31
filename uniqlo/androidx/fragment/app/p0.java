package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.c1;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.lifecycle.k;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import s1.c;
import v0.e0;
import x1.b;

/* compiled from: FragmentStateManager.java */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f3530a;

    /* renamed from: b, reason: collision with root package name */
    public final r0 f3531b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Fragment f3532c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3533d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f3534e = -1;

    /* compiled from: FragmentStateManager.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3536a;

        static {
            int[] iArr = new int[k.b.values().length];
            f3536a = iArr;
            try {
                iArr[k.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3536a[k.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3536a[k.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3536a[k.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public p0(@NonNull d0 d0Var, @NonNull r0 r0Var, @NonNull Fragment fragment) {
        this.f3530a = d0Var;
        this.f3531b = r0Var;
        this.f3532c = fragment;
    }

    public final void a() {
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        Bundle bundle = fragment.f3294b;
        fragment.C.O();
        fragment.f3292a = 3;
        fragment.M = false;
        fragment.H();
        if (fragment.M) {
            if (h0.H(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + fragment);
            }
            View view = fragment.O;
            if (view != null) {
                Bundle bundle2 = fragment.f3294b;
                SparseArray<Parcelable> sparseArray = fragment.f3296c;
                if (sparseArray != null) {
                    view.restoreHierarchyState(sparseArray);
                    fragment.f3296c = null;
                }
                if (fragment.O != null) {
                    fragment.X.f3346e.b(fragment.f3298d);
                    fragment.f3298d = null;
                }
                fragment.M = false;
                fragment.a0(bundle2);
                if (fragment.M) {
                    if (fragment.O != null) {
                        fragment.X.a(k.a.ON_CREATE);
                    }
                } else {
                    throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onViewStateRestored()"));
                }
            }
            fragment.f3294b = null;
            i0 i0Var = fragment.C;
            i0Var.F = false;
            i0Var.G = false;
            i0Var.M.f3486q = false;
            i0Var.p(4);
            this.f3530a.a(fragment, fragment.f3294b, false);
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onActivityCreated()"));
    }

    public final void b() {
        View view;
        View view2;
        r0 r0Var = this.f3531b;
        r0Var.getClass();
        Fragment fragment = this.f3532c;
        ViewGroup viewGroup = fragment.N;
        int i10 = -1;
        if (viewGroup != null) {
            ArrayList<Fragment> arrayList = r0Var.f3549a;
            int indexOf = arrayList.indexOf(fragment);
            int i11 = indexOf - 1;
            while (true) {
                if (i11 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment2 = arrayList.get(indexOf);
                        if (fragment2.N == viewGroup && (view = fragment2.O) != null) {
                            i10 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment3 = arrayList.get(i11);
                    if (fragment3.N == viewGroup && (view2 = fragment3.O) != null) {
                        i10 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i11--;
                }
            }
        }
        fragment.N.addView(fragment.O, i10);
    }

    public final void c() {
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.f3303p;
        p0 p0Var = null;
        r0 r0Var = this.f3531b;
        if (fragment2 != null) {
            p0 p0Var2 = r0Var.f3550b.get(fragment2.f3301f);
            if (p0Var2 != null) {
                fragment.f3304q = fragment.f3303p.f3301f;
                fragment.f3303p = null;
                p0Var = p0Var2;
            } else {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.f3303p + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.f3304q;
            if (str != null && (p0Var = r0Var.f3550b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(a0.a.n(sb2, fragment.f3304q, " that does not belong to this FragmentManager!"));
            }
        }
        if (p0Var != null) {
            p0Var.k();
        }
        h0 h0Var = fragment.A;
        fragment.B = h0Var.u;
        fragment.D = h0Var.f3438w;
        d0 d0Var = this.f3530a;
        d0Var.g(fragment, false);
        ArrayList<Fragment.e> arrayList = fragment.f3297c0;
        Iterator<Fragment.e> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        arrayList.clear();
        fragment.C.b(fragment.B, fragment.p(), fragment);
        fragment.f3292a = 0;
        fragment.M = false;
        fragment.J(fragment.B.f3339b);
        if (fragment.M) {
            Iterator<l0> it2 = fragment.A.f3430n.iterator();
            while (it2.hasNext()) {
                it2.next().b(fragment);
            }
            i0 i0Var = fragment.C;
            i0Var.F = false;
            i0Var.G = false;
            i0Var.M.f3486q = false;
            i0Var.p(0);
            d0Var.b(fragment, false);
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onAttach()"));
    }

    public final int d() {
        c1.e.b bVar;
        Fragment fragment = this.f3532c;
        if (fragment.A == null) {
            return fragment.f3292a;
        }
        int i10 = this.f3534e;
        int i11 = b.f3536a[fragment.V.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        i10 = Math.min(i10, -1);
                    } else {
                        i10 = Math.min(i10, 0);
                    }
                } else {
                    i10 = Math.min(i10, 1);
                }
            } else {
                i10 = Math.min(i10, 5);
            }
        }
        if (fragment.f3308v) {
            if (fragment.f3309w) {
                i10 = Math.max(this.f3534e, 2);
                View view = fragment.O;
                if (view != null && view.getParent() == null) {
                    i10 = Math.min(i10, 2);
                }
            } else {
                i10 = this.f3534e < 4 ? Math.min(i10, fragment.f3292a) : Math.min(i10, 1);
            }
        }
        if (!fragment.f3307t) {
            i10 = Math.min(i10, 1);
        }
        ViewGroup viewGroup = fragment.N;
        c1.e.b bVar2 = null;
        c1.e eVar = null;
        if (viewGroup != null) {
            c1 f10 = c1.f(viewGroup, fragment.w().F());
            f10.getClass();
            c1.e d5 = f10.d(fragment);
            if (d5 != null) {
                bVar = d5.f3379b;
            } else {
                bVar = null;
            }
            Iterator<c1.e> it = f10.f3369c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c1.e next = it.next();
                if (next.f3380c.equals(fragment) && !next.f3383f) {
                    eVar = next;
                    break;
                }
            }
            if (eVar != null && (bVar == null || bVar == c1.e.b.NONE)) {
                bVar2 = eVar.f3379b;
            } else {
                bVar2 = bVar;
            }
        }
        if (bVar2 == c1.e.b.ADDING) {
            i10 = Math.min(i10, 6);
        } else if (bVar2 == c1.e.b.REMOVING) {
            i10 = Math.max(i10, 3);
        } else if (fragment.u) {
            if (fragment.F()) {
                i10 = Math.min(i10, 1);
            } else {
                i10 = Math.min(i10, -1);
            }
        }
        if (fragment.P && fragment.f3292a < 5) {
            i10 = Math.min(i10, 4);
        }
        if (h0.H(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i10 + " for " + fragment);
        }
        return i10;
    }

    public final void e() {
        Parcelable parcelable;
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        if (!fragment.T) {
            Bundle bundle = fragment.f3294b;
            d0 d0Var = this.f3530a;
            d0Var.h(fragment, bundle, false);
            Bundle bundle2 = fragment.f3294b;
            fragment.C.O();
            fragment.f3292a = 1;
            fragment.M = false;
            fragment.W.a(new p(fragment));
            fragment.f3293a0.b(bundle2);
            fragment.K(bundle2);
            fragment.T = true;
            if (fragment.M) {
                fragment.W.f(k.a.ON_CREATE);
                d0Var.c(fragment, fragment.f3294b, false);
                return;
            }
            throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onCreate()"));
        }
        Bundle bundle3 = fragment.f3294b;
        if (bundle3 != null && (parcelable = bundle3.getParcelable("android:support:fragments")) != null) {
            fragment.C.X(parcelable);
            i0 i0Var = fragment.C;
            i0Var.F = false;
            i0Var.G = false;
            i0Var.M.f3486q = false;
            i0Var.p(1);
        }
        fragment.f3292a = 1;
    }

    public final void f() {
        String str;
        Fragment fragment = this.f3532c;
        if (fragment.f3308v) {
            return;
        }
        if (h0.H(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        LayoutInflater Q = fragment.Q(fragment.f3294b);
        ViewGroup container = fragment.N;
        if (container == null) {
            int i10 = fragment.F;
            if (i10 != 0) {
                if (i10 != -1) {
                    container = (ViewGroup) fragment.A.f3437v.e(i10);
                    if (container == null) {
                        if (!fragment.f3310x) {
                            try {
                                str = fragment.x().getResourceName(fragment.F);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.F) + " (" + str + ") for fragment " + fragment);
                        }
                    } else if (!(container instanceof FragmentContainerView)) {
                        c.b bVar = s1.c.f30280a;
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        Intrinsics.checkNotNullParameter(container, "container");
                        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, container);
                        s1.c.c(wrongFragmentContainerViolation);
                        c.b a10 = s1.c.a(fragment);
                        if (a10.f30282a.contains(c.a.DETECT_WRONG_FRAGMENT_CONTAINER) && s1.c.e(a10, fragment.getClass(), WrongFragmentContainerViolation.class)) {
                            s1.c.b(a10, wrongFragmentContainerViolation);
                        }
                    }
                } else {
                    throw new IllegalArgumentException(ag.x.g("Cannot create fragment ", fragment, " for a container view with no id"));
                }
            } else {
                container = null;
            }
        }
        fragment.N = container;
        fragment.c0(Q, container, fragment.f3294b);
        View view = fragment.O;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            fragment.O.setTag(R.id.fragment_container_view_tag, fragment);
            if (container != null) {
                b();
            }
            if (fragment.H) {
                fragment.O.setVisibility(8);
            }
            View view2 = fragment.O;
            WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
            if (e0.g.b(view2)) {
                e0.h.c(fragment.O);
            } else {
                View view3 = fragment.O;
                view3.addOnAttachStateChangeListener(new a(view3));
            }
            fragment.Z(fragment.O, fragment.f3294b);
            fragment.C.p(2);
            this.f3530a.m(fragment, fragment.O, fragment.f3294b, false);
            int visibility = fragment.O.getVisibility();
            fragment.r().f3328n = fragment.O.getAlpha();
            if (fragment.N != null && visibility == 0) {
                View findFocus = fragment.O.findFocus();
                if (findFocus != null) {
                    fragment.r().f3329o = findFocus;
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + fragment);
                    }
                }
                fragment.O.setAlpha(0.0f);
            }
        }
        fragment.f3292a = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        boolean z10;
        boolean z11;
        Fragment b9;
        boolean z12;
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean z13 = true;
        if (fragment.u && !fragment.F()) {
            z10 = true;
        } else {
            z10 = false;
        }
        r0 r0Var = this.f3531b;
        if (z10) {
            r0Var.i(fragment.f3301f, null);
        }
        if (!z10) {
            k0 k0Var = r0Var.f3552d;
            if (k0Var.f3481d.containsKey(fragment.f3301f) && k0Var.f3484i) {
                z12 = k0Var.f3485p;
            } else {
                z12 = true;
            }
            if (!z12) {
                z11 = false;
                if (!z11) {
                    a0<?> a0Var = fragment.B;
                    if (a0Var instanceof androidx.lifecycle.u0) {
                        z13 = r0Var.f3552d.f3485p;
                    } else {
                        Context context = a0Var.f3339b;
                        if (context instanceof Activity) {
                            z13 = true ^ ((Activity) context).isChangingConfigurations();
                        }
                    }
                    if (z10 || z13) {
                        r0Var.f3552d.s(fragment);
                    }
                    fragment.C.j();
                    fragment.W.f(k.a.ON_DESTROY);
                    fragment.f3292a = 0;
                    fragment.M = false;
                    fragment.T = false;
                    fragment.N();
                    if (fragment.M) {
                        this.f3530a.d(fragment, false);
                        Iterator it = r0Var.d().iterator();
                        while (it.hasNext()) {
                            p0 p0Var = (p0) it.next();
                            if (p0Var != null) {
                                String str = fragment.f3301f;
                                Fragment fragment2 = p0Var.f3532c;
                                if (str.equals(fragment2.f3304q)) {
                                    fragment2.f3303p = fragment;
                                    fragment2.f3304q = null;
                                }
                            }
                        }
                        String str2 = fragment.f3304q;
                        if (str2 != null) {
                            fragment.f3303p = r0Var.b(str2);
                        }
                        r0Var.h(this);
                        return;
                    }
                    throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onDestroy()"));
                }
                String str3 = fragment.f3304q;
                if (str3 != null && (b9 = r0Var.b(str3)) != null && b9.J) {
                    fragment.f3303p = b9;
                }
                fragment.f3292a = 0;
                return;
            }
        }
        z11 = true;
        if (!z11) {
        }
    }

    public final void h() {
        View view;
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.N;
        if (viewGroup != null && (view = fragment.O) != null) {
            viewGroup.removeView(view);
        }
        fragment.C.p(1);
        if (fragment.O != null) {
            a1 a1Var = fragment.X;
            a1Var.b();
            if (a1Var.f3345d.f3764d.isAtLeast(k.b.CREATED)) {
                fragment.X.a(k.a.ON_DESTROY);
            }
        }
        fragment.f3292a = 1;
        fragment.M = false;
        fragment.O();
        if (fragment.M) {
            w.i<b.a> iVar = x1.a.a(fragment).f35053b.f35063d;
            int i10 = iVar.f33704c;
            for (int i11 = 0; i11 < i10; i11++) {
                ((b.a) iVar.f33703b[i11]).j();
            }
            fragment.f3311y = false;
            this.f3530a.n(fragment, false);
            fragment.N = null;
            fragment.O = null;
            fragment.X = null;
            fragment.Y.h(null);
            fragment.f3309w = false;
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onDestroyView()"));
    }

    public final void i() {
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.f3292a = -1;
        boolean z10 = false;
        fragment.M = false;
        fragment.P();
        if (fragment.M) {
            i0 i0Var = fragment.C;
            if (!i0Var.H) {
                i0Var.j();
                fragment.C = new i0();
            }
            this.f3530a.e(fragment, false);
            fragment.f3292a = -1;
            fragment.B = null;
            fragment.D = null;
            fragment.A = null;
            boolean z11 = true;
            if (fragment.u && !fragment.F()) {
                z10 = true;
            }
            if (!z10) {
                k0 k0Var = this.f3531b.f3552d;
                if (k0Var.f3481d.containsKey(fragment.f3301f) && k0Var.f3484i) {
                    z11 = k0Var.f3485p;
                }
                if (!z11) {
                    return;
                }
            }
            if (h0.H(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + fragment);
            }
            fragment.C();
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onDetach()"));
    }

    public final void j() {
        Fragment fragment = this.f3532c;
        if (fragment.f3308v && fragment.f3309w && !fragment.f3311y) {
            if (h0.H(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            fragment.c0(fragment.Q(fragment.f3294b), null, fragment.f3294b);
            View view = fragment.O;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.O.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.H) {
                    fragment.O.setVisibility(8);
                }
                fragment.Z(fragment.O, fragment.f3294b);
                fragment.C.p(2);
                this.f3530a.m(fragment, fragment.O, fragment.f3294b, false);
                fragment.f3292a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        r0 r0Var = this.f3531b;
        boolean z10 = this.f3533d;
        Fragment fragment = this.f3532c;
        if (z10) {
            if (h0.H(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.f3533d = true;
            boolean z11 = false;
            while (true) {
                int d5 = d();
                int i10 = fragment.f3292a;
                if (d5 != i10) {
                    if (d5 > i10) {
                        switch (i10 + 1) {
                            case 0:
                                c();
                                break;
                            case 1:
                                e();
                                break;
                            case 2:
                                j();
                                f();
                                break;
                            case 3:
                                a();
                                break;
                            case 4:
                                if (fragment.O != null && (viewGroup3 = fragment.N) != null) {
                                    c1 f10 = c1.f(viewGroup3, fragment.w().F());
                                    c1.e.c from = c1.e.c.from(fragment.O.getVisibility());
                                    f10.getClass();
                                    if (h0.H(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                    }
                                    f10.a(from, c1.e.b.ADDING, this);
                                }
                                fragment.f3292a = 4;
                                break;
                            case 5:
                                r();
                                break;
                            case 6:
                                fragment.f3292a = 6;
                                break;
                            case 7:
                                n();
                                break;
                        }
                    } else {
                        switch (i10 - 1) {
                            case -1:
                                i();
                                break;
                            case 0:
                                g();
                                break;
                            case 1:
                                h();
                                fragment.f3292a = 1;
                                break;
                            case 2:
                                fragment.f3309w = false;
                                fragment.f3292a = 2;
                                break;
                            case 3:
                                if (h0.H(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                                }
                                if (fragment.O != null && fragment.f3296c == null) {
                                    q();
                                }
                                if (fragment.O != null && (viewGroup2 = fragment.N) != null) {
                                    c1 f11 = c1.f(viewGroup2, fragment.w().F());
                                    f11.getClass();
                                    if (h0.H(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                    }
                                    f11.a(c1.e.c.REMOVED, c1.e.b.REMOVING, this);
                                }
                                fragment.f3292a = 3;
                                break;
                            case 4:
                                s();
                                break;
                            case 5:
                                fragment.f3292a = 5;
                                break;
                            case 6:
                                l();
                                break;
                        }
                    }
                    z11 = true;
                } else {
                    if (!z11 && i10 == -1 && fragment.u && !fragment.F()) {
                        if (h0.H(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        r0Var.f3552d.s(fragment);
                        r0Var.h(this);
                        if (h0.H(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.C();
                    }
                    if (fragment.S) {
                        if (fragment.O != null && (viewGroup = fragment.N) != null) {
                            c1 f12 = c1.f(viewGroup, fragment.w().F());
                            if (fragment.H) {
                                f12.getClass();
                                if (h0.H(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                f12.a(c1.e.c.GONE, c1.e.b.NONE, this);
                            } else {
                                f12.getClass();
                                if (h0.H(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                f12.a(c1.e.c.VISIBLE, c1.e.b.NONE, this);
                            }
                        }
                        h0 h0Var = fragment.A;
                        if (h0Var != null && fragment.f3307t && h0.I(fragment)) {
                            h0Var.E = true;
                        }
                        fragment.S = false;
                        fragment.R(fragment.H);
                        fragment.C.k();
                    }
                    return;
                }
            }
        } finally {
            this.f3533d = false;
        }
    }

    public final void l() {
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
        }
        fragment.C.p(5);
        if (fragment.O != null) {
            fragment.X.a(k.a.ON_PAUSE);
        }
        fragment.W.f(k.a.ON_PAUSE);
        fragment.f3292a = 6;
        fragment.M = false;
        fragment.T();
        if (fragment.M) {
            this.f3530a.f(fragment, false);
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onPause()"));
    }

    public final void m(@NonNull ClassLoader classLoader) {
        Fragment fragment = this.f3532c;
        Bundle bundle = fragment.f3294b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        fragment.f3296c = fragment.f3294b.getSparseParcelableArray("android:view_state");
        fragment.f3298d = fragment.f3294b.getBundle("android:view_registry_state");
        fragment.f3304q = fragment.f3294b.getString("android:target_state");
        if (fragment.f3304q != null) {
            fragment.f3305r = fragment.f3294b.getInt("android:target_req_state", 0);
        }
        Boolean bool = fragment.f3300e;
        if (bool != null) {
            fragment.Q = bool.booleanValue();
            fragment.f3300e = null;
        } else {
            fragment.Q = fragment.f3294b.getBoolean("android:user_visible_hint", true);
        }
        if (!fragment.Q) {
            fragment.P = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n() {
        View view;
        boolean z10;
        String str;
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        Fragment.d dVar = fragment.R;
        if (dVar == null) {
            view = null;
        } else {
            view = dVar.f3329o;
        }
        if (view != null) {
            if (view != fragment.O) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != fragment.O) {
                    }
                }
                z10 = false;
                if (z10) {
                    boolean requestFocus = view.requestFocus();
                    if (h0.H(2)) {
                        StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                        sb2.append(view);
                        sb2.append(" ");
                        if (requestFocus) {
                            str = "succeeded";
                        } else {
                            str = "failed";
                        }
                        sb2.append(str);
                        sb2.append(" on Fragment ");
                        sb2.append(fragment);
                        sb2.append(" resulting in focused view ");
                        sb2.append(fragment.O.findFocus());
                        Log.v("FragmentManager", sb2.toString());
                    }
                }
            }
            z10 = true;
            if (z10) {
            }
        }
        fragment.r().f3329o = null;
        fragment.C.O();
        fragment.C.u(true);
        fragment.f3292a = 7;
        fragment.M = false;
        fragment.V();
        if (fragment.M) {
            androidx.lifecycle.t tVar = fragment.W;
            k.a aVar = k.a.ON_RESUME;
            tVar.f(aVar);
            if (fragment.O != null) {
                fragment.X.f3345d.f(aVar);
            }
            i0 i0Var = fragment.C;
            i0Var.F = false;
            i0Var.G = false;
            i0Var.M.f3486q = false;
            i0Var.p(7);
            this.f3530a.i(fragment, false);
            fragment.f3294b = null;
            fragment.f3296c = null;
            fragment.f3298d = null;
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onResume()"));
    }

    public final Bundle o() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.f3532c;
        fragment.W(bundle);
        fragment.f3293a0.c(bundle);
        bundle.putParcelable("android:support:fragments", fragment.C.Y());
        this.f3530a.j(fragment, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (fragment.O != null) {
            q();
        }
        if (fragment.f3296c != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fragment.f3296c);
        }
        if (fragment.f3298d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", fragment.f3298d);
        }
        if (!fragment.Q) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fragment.Q);
        }
        return bundle;
    }

    public final void p() {
        Fragment fragment = this.f3532c;
        o0 o0Var = new o0(fragment);
        if (fragment.f3292a > -1 && o0Var.u == null) {
            Bundle o10 = o();
            o0Var.u = o10;
            if (fragment.f3304q != null) {
                if (o10 == null) {
                    o0Var.u = new Bundle();
                }
                o0Var.u.putString("android:target_state", fragment.f3304q);
                int i10 = fragment.f3305r;
                if (i10 != 0) {
                    o0Var.u.putInt("android:target_req_state", i10);
                }
            }
        } else {
            o0Var.u = fragment.f3294b;
        }
        this.f3531b.i(fragment.f3301f, o0Var);
    }

    public final void q() {
        Fragment fragment = this.f3532c;
        if (fragment.O == null) {
            return;
        }
        if (h0.H(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.O);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.O.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.f3296c = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.X.f3346e.c(bundle);
        if (!bundle.isEmpty()) {
            fragment.f3298d = bundle;
        }
    }

    public final void r() {
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "moveto STARTED: " + fragment);
        }
        fragment.C.O();
        fragment.C.u(true);
        fragment.f3292a = 5;
        fragment.M = false;
        fragment.X();
        if (fragment.M) {
            androidx.lifecycle.t tVar = fragment.W;
            k.a aVar = k.a.ON_START;
            tVar.f(aVar);
            if (fragment.O != null) {
                fragment.X.f3345d.f(aVar);
            }
            i0 i0Var = fragment.C;
            i0Var.F = false;
            i0Var.G = false;
            i0Var.M.f3486q = false;
            i0Var.p(5);
            this.f3530a.k(fragment, false);
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onStart()"));
    }

    public final void s() {
        boolean H = h0.H(3);
        Fragment fragment = this.f3532c;
        if (H) {
            Log.d("FragmentManager", "movefrom STARTED: " + fragment);
        }
        i0 i0Var = fragment.C;
        i0Var.G = true;
        i0Var.M.f3486q = true;
        i0Var.p(4);
        if (fragment.O != null) {
            fragment.X.a(k.a.ON_STOP);
        }
        fragment.W.f(k.a.ON_STOP);
        fragment.f3292a = 4;
        fragment.M = false;
        fragment.Y();
        if (fragment.M) {
            this.f3530a.l(fragment, false);
            return;
        }
        throw new e1(ag.x.g("Fragment ", fragment, " did not call through to super.onStop()"));
    }

    public p0(@NonNull d0 d0Var, @NonNull r0 r0Var, @NonNull ClassLoader classLoader, @NonNull z zVar, @NonNull o0 o0Var) {
        this.f3530a = d0Var;
        this.f3531b = r0Var;
        Fragment a10 = zVar.a(o0Var.f3517a);
        Bundle bundle = o0Var.f3526r;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a10.k0(bundle);
        a10.f3301f = o0Var.f3518b;
        a10.f3308v = o0Var.f3519c;
        a10.f3310x = true;
        a10.E = o0Var.f3520d;
        a10.F = o0Var.f3521e;
        a10.G = o0Var.f3522f;
        a10.J = o0Var.f3523i;
        a10.u = o0Var.f3524p;
        a10.I = o0Var.f3525q;
        a10.H = o0Var.f3527s;
        a10.V = k.b.values()[o0Var.f3528t];
        Bundle bundle2 = o0Var.u;
        if (bundle2 != null) {
            a10.f3294b = bundle2;
        } else {
            a10.f3294b = new Bundle();
        }
        this.f3532c = a10;
        if (h0.H(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a10);
        }
    }

    /* compiled from: FragmentStateManager.java */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f3535a;

        public a(View view) {
            this.f3535a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.f3535a;
            view2.removeOnAttachStateChangeListener(this);
            WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
            e0.h.c(view2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public p0(@NonNull d0 d0Var, @NonNull r0 r0Var, @NonNull Fragment fragment, @NonNull o0 o0Var) {
        this.f3530a = d0Var;
        this.f3531b = r0Var;
        this.f3532c = fragment;
        fragment.f3296c = null;
        fragment.f3298d = null;
        fragment.f3312z = 0;
        fragment.f3309w = false;
        fragment.f3307t = false;
        Fragment fragment2 = fragment.f3303p;
        fragment.f3304q = fragment2 != null ? fragment2.f3301f : null;
        fragment.f3303p = null;
        Bundle bundle = o0Var.u;
        if (bundle != null) {
            fragment.f3294b = bundle;
        } else {
            fragment.f3294b = new Bundle();
        }
    }
}
