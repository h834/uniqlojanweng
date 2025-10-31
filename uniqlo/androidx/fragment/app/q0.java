package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k;
import java.util.ArrayList;

/* compiled from: FragmentStatePagerAdapter.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class q0 extends c5.a {

    /* renamed from: c, reason: collision with root package name */
    public final h0 f3542c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3543d;

    /* renamed from: e, reason: collision with root package name */
    public a f3544e = null;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList<Fragment.f> f3545f = new ArrayList<>();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList<Fragment> f3546g = new ArrayList<>();
    public Fragment h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f3547i;

    public q0(@NonNull h0 h0Var, int i10) {
        this.f3542c = h0Var;
        this.f3543d = i10;
    }

    @Override // c5.a
    public final void a(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        ArrayList<Fragment.f> arrayList;
        Fragment.f fVar;
        Fragment fragment = (Fragment) obj;
        a aVar = this.f3544e;
        h0 h0Var = this.f3542c;
        if (aVar == null) {
            this.f3544e = a0.a.e(h0Var, h0Var);
        }
        while (true) {
            arrayList = this.f3545f;
            if (arrayList.size() > i10) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        if (fragment.D()) {
            fVar = h0Var.Z(fragment);
        } else {
            fVar = null;
        }
        arrayList.set(i10, fVar);
        this.f3546g.set(i10, null);
        this.f3544e.n(fragment);
        if (fragment.equals(this.h)) {
            this.h = null;
        }
    }

    @Override // c5.a
    public final void b() {
        a aVar = this.f3544e;
        if (aVar != null) {
            if (!this.f3547i) {
                try {
                    this.f3547i = true;
                    if (!aVar.f3561g) {
                        aVar.h = false;
                        aVar.f3335q.v(aVar, true);
                    } else {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                } finally {
                    this.f3547i = false;
                }
            }
            this.f3544e = null;
        }
    }

    @Override // c5.a
    @NonNull
    public final Object f(@NonNull ViewGroup viewGroup, int i10) {
        Fragment.f fVar;
        Fragment fragment;
        ArrayList<Fragment> arrayList = this.f3546g;
        if (arrayList.size() > i10 && (fragment = arrayList.get(i10)) != null) {
            return fragment;
        }
        if (this.f3544e == null) {
            h0 h0Var = this.f3542c;
            this.f3544e = a0.a.e(h0Var, h0Var);
        }
        Fragment m4 = m(i10);
        ArrayList<Fragment.f> arrayList2 = this.f3545f;
        if (arrayList2.size() > i10 && (fVar = arrayList2.get(i10)) != null) {
            if (m4.A == null) {
                Bundle bundle = fVar.f3330a;
                if (bundle == null) {
                    bundle = null;
                }
                m4.f3294b = bundle;
            } else {
                throw new IllegalStateException("Fragment already added");
            }
        }
        while (arrayList.size() <= i10) {
            arrayList.add(null);
        }
        m4.m0(false);
        int i11 = this.f3543d;
        if (i11 == 0) {
            m4.o0(false);
        }
        arrayList.set(i10, m4);
        this.f3544e.d(viewGroup.getId(), m4, null, 1);
        if (i11 == 1) {
            this.f3544e.o(m4, k.b.STARTED);
        }
        return m4;
    }

    @Override // c5.a
    public final boolean g(@NonNull View view, @NonNull Object obj) {
        if (((Fragment) obj).O == view) {
            return true;
        }
        return false;
    }

    @Override // c5.a
    public final void i(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList<Fragment.f> arrayList = this.f3545f;
            arrayList.clear();
            ArrayList<Fragment> arrayList2 = this.f3546g;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add((Fragment.f) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment B = this.f3542c.B(bundle, str);
                    if (B != null) {
                        while (arrayList2.size() <= parseInt) {
                            arrayList2.add(null);
                        }
                        B.m0(false);
                        arrayList2.set(parseInt, B);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key ".concat(str));
                    }
                }
            }
        }
    }

    @Override // c5.a
    public final Parcelable j() {
        Bundle bundle;
        ArrayList<Fragment.f> arrayList = this.f3545f;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            Fragment.f[] fVarArr = new Fragment.f[arrayList.size()];
            arrayList.toArray(fVarArr);
            bundle.putParcelableArray("states", fVarArr);
        } else {
            bundle = null;
        }
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList2 = this.f3546g;
            if (i10 < arrayList2.size()) {
                Fragment fragment = arrayList2.get(i10);
                if (fragment != null && fragment.D()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    this.f3542c.T(bundle, fragment, ag.x.f("f", i10));
                }
                i10++;
            } else {
                return bundle;
            }
        }
    }

    @Override // c5.a
    public void k(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.h;
        if (fragment != fragment2) {
            h0 h0Var = this.f3542c;
            int i11 = this.f3543d;
            if (fragment2 != null) {
                fragment2.m0(false);
                if (i11 == 1) {
                    if (this.f3544e == null) {
                        this.f3544e = a0.a.e(h0Var, h0Var);
                    }
                    this.f3544e.o(this.h, k.b.STARTED);
                } else {
                    this.h.o0(false);
                }
            }
            fragment.m0(true);
            if (i11 == 1) {
                if (this.f3544e == null) {
                    this.f3544e = a0.a.e(h0Var, h0Var);
                }
                this.f3544e.o(fragment, k.b.RESUMED);
            } else {
                fragment.o0(true);
            }
            this.h = fragment;
        }
    }

    @Override // c5.a
    public final void l(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @NonNull
    public abstract Fragment m(int i10);
}
