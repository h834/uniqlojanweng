package a7;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: ActivityFragmentLifecycle.java */
/* loaded from: classes.dex */
public final class a implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Set<i> f334a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public boolean f335b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f336c;

    @Override // a7.h
    public final void a(@NonNull i iVar) {
        this.f334a.add(iVar);
        if (this.f336c) {
            iVar.c();
        } else if (this.f335b) {
            iVar.a();
        } else {
            iVar.g();
        }
    }

    @Override // a7.h
    public final void b(@NonNull i iVar) {
        this.f334a.remove(iVar);
    }

    public final void c() {
        this.f336c = true;
        Iterator it = h7.k.d(this.f334a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).c();
        }
    }

    public final void d() {
        this.f335b = true;
        Iterator it = h7.k.d(this.f334a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).a();
        }
    }

    public final void e() {
        this.f335b = false;
        Iterator it = h7.k.d(this.f334a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).g();
        }
    }
}
