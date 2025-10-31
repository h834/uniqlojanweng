package f;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.k;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: ActivityResultRegistry.java */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13437a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f13438b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f13439c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<String> f13440d = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    public final transient HashMap f13441e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f13442f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f13443g = new Bundle();

    /* compiled from: ActivityResultRegistry.java */
    /* loaded from: classes.dex */
    public static class a<O> {

        /* renamed from: a, reason: collision with root package name */
        public final f.b<O> f13444a;

        /* renamed from: b, reason: collision with root package name */
        public final g.a<?, O> f13445b;

        public a(g.a aVar, f.b bVar) {
            this.f13444a = bVar;
            this.f13445b = aVar;
        }
    }

    /* compiled from: ActivityResultRegistry.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final k f13446a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<p> f13447b = new ArrayList<>();

        public b(@NonNull k kVar) {
            this.f13446a = kVar;
        }
    }

    public final boolean a(int i10, int i11, Intent intent) {
        f.b<O> bVar;
        String str = (String) this.f13437a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f13441e.get(str);
        if (aVar != null && (bVar = aVar.f13444a) != 0 && this.f13440d.contains(str)) {
            bVar.b(aVar.f13445b.c(intent, i11));
            this.f13440d.remove(str);
            return true;
        }
        this.f13442f.remove(str);
        this.f13443g.putParcelable(str, new f.a(intent, i11));
        return true;
    }

    public abstract void b(int i10, @NonNull g.a aVar, Object obj);

    @NonNull
    public final e c(@NonNull String str, @NonNull r rVar, @NonNull g.a aVar, @NonNull f.b bVar) {
        k lifecycle = rVar.getLifecycle();
        if (!lifecycle.b().isAtLeast(k.b.STARTED)) {
            e(str);
            HashMap hashMap = this.f13439c;
            b bVar2 = (b) hashMap.get(str);
            if (bVar2 == null) {
                bVar2 = new b(lifecycle);
            }
            d dVar = new d(this, str, bVar, aVar);
            bVar2.f13446a.a(dVar);
            bVar2.f13447b.add(dVar);
            hashMap.put(str, bVar2);
            return new e(this, str, aVar);
        }
        throw new IllegalStateException("LifecycleOwner " + rVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    @NonNull
    public final f d(@NonNull String str, @NonNull g.a aVar, @NonNull f.b bVar) {
        e(str);
        this.f13441e.put(str, new a(aVar, bVar));
        HashMap hashMap = this.f13442f;
        if (hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            hashMap.remove(str);
            bVar.b(obj);
        }
        Bundle bundle = this.f13443g;
        f.a aVar2 = (f.a) bundle.getParcelable(str);
        if (aVar2 != null) {
            bundle.remove(str);
            bVar.b(aVar.c(aVar2.f13426b, aVar2.f13425a));
        }
        return new f(this, str, aVar);
    }

    public final void e(String str) {
        HashMap hashMap = this.f13438b;
        if (((Integer) hashMap.get(str)) != null) {
            return;
        }
        int d5 = qs.c.f28882a.d();
        while (true) {
            int i10 = d5 + 65536;
            HashMap hashMap2 = this.f13437a;
            if (hashMap2.containsKey(Integer.valueOf(i10))) {
                d5 = qs.c.f28882a.d();
            } else {
                hashMap2.put(Integer.valueOf(i10), str);
                hashMap.put(str, Integer.valueOf(i10));
                return;
            }
        }
    }

    public final void f(@NonNull String str) {
        Integer num;
        if (!this.f13440d.contains(str) && (num = (Integer) this.f13438b.remove(str)) != null) {
            this.f13437a.remove(num);
        }
        this.f13441e.remove(str);
        HashMap hashMap = this.f13442f;
        if (hashMap.containsKey(str)) {
            StringBuilder o10 = a0.f.o("Dropping pending result for request ", str, ": ");
            o10.append(hashMap.get(str));
            Log.w("ActivityResultRegistry", o10.toString());
            hashMap.remove(str);
        }
        Bundle bundle = this.f13443g;
        if (bundle.containsKey(str)) {
            StringBuilder o11 = a0.f.o("Dropping pending result for request ", str, ": ");
            o11.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", o11.toString());
            bundle.remove(str);
        }
        HashMap hashMap2 = this.f13439c;
        b bVar = (b) hashMap2.get(str);
        if (bVar != null) {
            ArrayList<p> arrayList = bVar.f13447b;
            Iterator<p> it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.f13446a.c(it.next());
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }
}
