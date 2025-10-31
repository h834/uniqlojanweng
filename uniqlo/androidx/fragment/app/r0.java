package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: FragmentStore.java */
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<Fragment> f3549a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap<String, p0> f3550b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<String, o0> f3551c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public k0 f3552d;

    public final void a(@NonNull Fragment fragment) {
        if (!this.f3549a.contains(fragment)) {
            synchronized (this.f3549a) {
                this.f3549a.add(fragment);
            }
            fragment.f3307t = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    public final Fragment b(@NonNull String str) {
        p0 p0Var = this.f3550b.get(str);
        if (p0Var != null) {
            return p0Var.f3532c;
        }
        return null;
    }

    public final Fragment c(@NonNull String str) {
        for (p0 p0Var : this.f3550b.values()) {
            if (p0Var != null) {
                Fragment fragment = p0Var.f3532c;
                if (!str.equals(fragment.f3301f)) {
                    fragment = fragment.C.f3420c.c(str);
                }
                if (fragment != null) {
                    return fragment;
                }
            }
        }
        return null;
    }

    @NonNull
    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (p0 p0Var : this.f3550b.values()) {
            if (p0Var != null) {
                arrayList.add(p0Var);
            }
        }
        return arrayList;
    }

    @NonNull
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (p0 p0Var : this.f3550b.values()) {
            if (p0Var != null) {
                arrayList.add(p0Var.f3532c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<Fragment> f() {
        ArrayList arrayList;
        if (this.f3549a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f3549a) {
            arrayList = new ArrayList(this.f3549a);
        }
        return arrayList;
    }

    public final void g(@NonNull p0 p0Var) {
        boolean z10;
        Fragment fragment = p0Var.f3532c;
        String str = fragment.f3301f;
        HashMap<String, p0> hashMap = this.f3550b;
        if (hashMap.get(str) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        hashMap.put(fragment.f3301f, p0Var);
        if (h0.H(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public final void h(@NonNull p0 p0Var) {
        Fragment fragment = p0Var.f3532c;
        if (fragment.J) {
            this.f3552d.u(fragment);
        }
        if (this.f3550b.put(fragment.f3301f, null) != null && h0.H(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    public final o0 i(@NonNull String str, o0 o0Var) {
        HashMap<String, o0> hashMap = this.f3551c;
        if (o0Var != null) {
            return hashMap.put(str, o0Var);
        }
        return hashMap.remove(str);
    }
}
