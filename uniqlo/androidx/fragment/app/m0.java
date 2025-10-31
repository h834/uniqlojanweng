package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.s0;
import androidx.lifecycle.k;

/* compiled from: FragmentPagerAdapter.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class m0 extends c5.a {

    /* renamed from: c, reason: collision with root package name */
    public final h0 f3490c;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3494g;

    /* renamed from: e, reason: collision with root package name */
    public a f3492e = null;

    /* renamed from: f, reason: collision with root package name */
    public Fragment f3493f = null;

    /* renamed from: d, reason: collision with root package name */
    public final int f3491d = 1;

    public m0(@NonNull h0 h0Var) {
        this.f3490c = h0Var;
    }

    @Override // c5.a
    public final void a(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f3492e == null) {
            h0 h0Var = this.f3490c;
            this.f3492e = a0.a.e(h0Var, h0Var);
        }
        this.f3492e.k(fragment);
        if (fragment.equals(this.f3493f)) {
            this.f3493f = null;
        }
    }

    @Override // c5.a
    public final void b() {
        a aVar = this.f3492e;
        if (aVar != null) {
            if (!this.f3494g) {
                try {
                    this.f3494g = true;
                    if (!aVar.f3561g) {
                        aVar.h = false;
                        aVar.f3335q.v(aVar, true);
                    } else {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                } finally {
                    this.f3494g = false;
                }
            }
            this.f3492e = null;
        }
    }

    @Override // c5.a
    @NonNull
    public final Object f(@NonNull ViewGroup viewGroup, int i10) {
        Fragment nVar;
        a aVar = this.f3492e;
        h0 h0Var = this.f3490c;
        if (aVar == null) {
            this.f3492e = a0.a.e(h0Var, h0Var);
        }
        long j10 = i10;
        Fragment z10 = h0Var.z("android:switcher:" + viewGroup.getId() + ":" + j10);
        if (z10 != null) {
            a aVar2 = this.f3492e;
            aVar2.getClass();
            aVar2.b(new s0.a(7, z10));
        } else {
            if (i10 != 0) {
                if (i10 != 1) {
                    nVar = new p9.q0();
                } else {
                    nVar = new p9.q0();
                }
            } else {
                nVar = new p9.n();
            }
            z10 = nVar;
            this.f3492e.d(viewGroup.getId(), z10, "android:switcher:" + viewGroup.getId() + ":" + j10, 1);
        }
        if (z10 != this.f3493f) {
            z10.m0(false);
            if (this.f3491d == 1) {
                this.f3492e.o(z10, k.b.STARTED);
            } else {
                z10.o0(false);
            }
        }
        return z10;
    }

    @Override // c5.a
    public final boolean g(@NonNull View view, @NonNull Object obj) {
        if (((Fragment) obj).O == view) {
            return true;
        }
        return false;
    }

    @Override // c5.a
    public final Parcelable j() {
        return null;
    }

    @Override // c5.a
    public final void k(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f3493f;
        if (fragment != fragment2) {
            h0 h0Var = this.f3490c;
            int i11 = this.f3491d;
            if (fragment2 != null) {
                fragment2.m0(false);
                if (i11 == 1) {
                    if (this.f3492e == null) {
                        this.f3492e = a0.a.e(h0Var, h0Var);
                    }
                    this.f3492e.o(this.f3493f, k.b.STARTED);
                } else {
                    this.f3493f.o0(false);
                }
            }
            fragment.m0(true);
            if (i11 == 1) {
                if (this.f3492e == null) {
                    this.f3492e = a0.a.e(h0Var, h0Var);
                }
                this.f3492e.o(fragment, k.b.RESUMED);
            } else {
                fragment.o0(true);
            }
            this.f3493f = fragment;
        }
    }

    @Override // c5.a
    public final void l(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override // c5.a
    public final void i(Parcelable parcelable, ClassLoader classLoader) {
    }
}
