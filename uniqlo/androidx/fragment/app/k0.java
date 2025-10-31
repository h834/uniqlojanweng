package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.r0;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: FragmentManagerViewModel.java */
/* loaded from: classes.dex */
public final class k0 extends androidx.lifecycle.p0 {

    /* renamed from: r, reason: collision with root package name */
    public static final a f3480r = new a();

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3484i;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap<String, Fragment> f3481d = new HashMap<>();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap<String, k0> f3482e = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap<String, androidx.lifecycle.t0> f3483f = new HashMap<>();

    /* renamed from: p, reason: collision with root package name */
    public boolean f3485p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3486q = false;

    /* compiled from: FragmentManagerViewModel.java */
    /* loaded from: classes.dex */
    public class a implements r0.b {
        @Override // androidx.lifecycle.r0.b
        @NonNull
        public final <T extends androidx.lifecycle.p0> T a(@NonNull Class<T> cls) {
            return new k0(true);
        }
    }

    public k0(boolean z10) {
        this.f3484i = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        if (this.f3481d.equals(k0Var.f3481d) && this.f3482e.equals(k0Var.f3482e) && this.f3483f.equals(k0Var.f3483f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3483f.hashCode() + ((this.f3482e.hashCode() + (this.f3481d.hashCode() * 31)) * 31);
    }

    @Override // androidx.lifecycle.p0
    public final void r() {
        if (h0.H(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f3485p = true;
    }

    public final void s(@NonNull Fragment fragment) {
        if (h0.H(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        t(fragment.f3301f);
    }

    public final void t(@NonNull String str) {
        HashMap<String, k0> hashMap = this.f3482e;
        k0 k0Var = hashMap.get(str);
        if (k0Var != null) {
            k0Var.r();
            hashMap.remove(str);
        }
        HashMap<String, androidx.lifecycle.t0> hashMap2 = this.f3483f;
        androidx.lifecycle.t0 t0Var = hashMap2.get(str);
        if (t0Var != null) {
            t0Var.a();
            hashMap2.remove(str);
        }
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.f3481d.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f3482e.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f3483f.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public final void u(@NonNull Fragment fragment) {
        boolean z10;
        if (this.f3486q) {
            if (h0.H(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if (this.f3481d.remove(fragment.f3301f) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && h0.H(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }
}
