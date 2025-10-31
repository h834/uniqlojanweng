package androidx.lifecycle;

import android.os.Looper;
import androidx.lifecycle.k;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p.b;

/* compiled from: LifecycleRegistry.kt */
/* loaded from: classes.dex */
public final class t extends k {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3762b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public p.a<q, a> f3763c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public k.b f3764d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final WeakReference<r> f3765e;

    /* renamed from: f, reason: collision with root package name */
    public int f3766f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3767g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final ArrayList<k.b> f3768i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final zs.s f3769j;

    /* compiled from: LifecycleRegistry.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public k.b f3770a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final p f3771b;

        public a(q object, @NotNull k.b initialState) {
            p c0Var;
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.c(object);
            HashMap hashMap = v.f3773a;
            Intrinsics.checkNotNullParameter(object, "object");
            boolean z10 = object instanceof p;
            boolean z11 = object instanceof d;
            if (z10 && z11) {
                c0Var = new e((d) object, (p) object);
            } else if (z11) {
                c0Var = new e((d) object, null);
            } else if (z10) {
                c0Var = (p) object;
            } else {
                Class<?> cls = object.getClass();
                if (v.c(cls) == 2) {
                    Object obj = v.f3774b.get(cls);
                    Intrinsics.c(obj);
                    List list = (List) obj;
                    if (list.size() == 1) {
                        c0Var = new o0(v.a((Constructor) list.get(0), object));
                    } else {
                        int size = list.size();
                        g[] gVarArr = new g[size];
                        for (int i10 = 0; i10 < size; i10++) {
                            gVarArr[i10] = v.a((Constructor) list.get(i10), object);
                        }
                        c0Var = new c(gVarArr);
                    }
                } else {
                    c0Var = new c0(object);
                }
            }
            this.f3771b = c0Var;
            this.f3770a = initialState;
        }

        public final void a(r rVar, @NotNull k.a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            k.b targetState = event.getTargetState();
            k.b state1 = this.f3770a;
            Intrinsics.checkNotNullParameter(state1, "state1");
            if (targetState != null && targetState.compareTo(state1) < 0) {
                state1 = targetState;
            }
            this.f3770a = state1;
            this.f3771b.f(rVar, event);
            this.f3770a = targetState;
        }
    }

    public t(@NotNull r provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f3762b = true;
        this.f3763c = new p.a<>();
        k.b bVar = k.b.INITIALIZED;
        this.f3764d = bVar;
        this.f3768i = new ArrayList<>();
        this.f3765e = new WeakReference<>(provider);
        this.f3769j = new zs.s(bVar == null ? at.j.f6314a : bVar);
    }

    @Override // androidx.lifecycle.k
    public final void a(@NotNull q observer) {
        r rVar;
        boolean z10;
        Intrinsics.checkNotNullParameter(observer, "observer");
        e("addObserver");
        k.b bVar = this.f3764d;
        k.b bVar2 = k.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = k.b.INITIALIZED;
        }
        a aVar = new a(observer, bVar2);
        if (this.f3763c.h(observer, aVar) != null || (rVar = this.f3765e.get()) == null) {
            return;
        }
        if (this.f3766f == 0 && !this.f3767g) {
            z10 = false;
        } else {
            z10 = true;
        }
        k.b d5 = d(observer);
        this.f3766f++;
        while (aVar.f3770a.compareTo(d5) < 0 && this.f3763c.f26937e.containsKey(observer)) {
            k.b bVar3 = aVar.f3770a;
            ArrayList<k.b> arrayList = this.f3768i;
            arrayList.add(bVar3);
            k.a.C0034a c0034a = k.a.Companion;
            k.b bVar4 = aVar.f3770a;
            c0034a.getClass();
            k.a b9 = k.a.C0034a.b(bVar4);
            if (b9 != null) {
                aVar.a(rVar, b9);
                arrayList.remove(arrayList.size() - 1);
                d5 = d(observer);
            } else {
                throw new IllegalStateException("no event up from " + aVar.f3770a);
            }
        }
        if (!z10) {
            i();
        }
        this.f3766f--;
    }

    @Override // androidx.lifecycle.k
    @NotNull
    public final k.b b() {
        return this.f3764d;
    }

    @Override // androidx.lifecycle.k
    public final void c(@NotNull q observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        e("removeObserver");
        this.f3763c.i(observer);
    }

    public final k.b d(q qVar) {
        b.c<q, a> cVar;
        k.b state1;
        a aVar;
        p.a<q, a> aVar2 = this.f3763c;
        k.b bVar = null;
        if (aVar2.f26937e.containsKey(qVar)) {
            cVar = aVar2.f26937e.get(qVar).f26945d;
        } else {
            cVar = null;
        }
        if (cVar != null && (aVar = cVar.f26943b) != null) {
            state1 = aVar.f3770a;
        } else {
            state1 = null;
        }
        ArrayList<k.b> arrayList = this.f3768i;
        if (!arrayList.isEmpty()) {
            bVar = arrayList.get(arrayList.size() - 1);
        }
        k.b state12 = this.f3764d;
        Intrinsics.checkNotNullParameter(state12, "state1");
        if (state1 == null || state1.compareTo(state12) >= 0) {
            state1 = state12;
        }
        Intrinsics.checkNotNullParameter(state1, "state1");
        if (bVar == null || bVar.compareTo(state1) >= 0) {
            return state1;
        }
        return bVar;
    }

    public final void e(String str) {
        boolean z10;
        if (this.f3762b) {
            o.c.a().f25525a.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalStateException(a0.f.i("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void f(@NotNull k.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        e("handleLifecycleEvent");
        g(event.getTargetState());
    }

    public final void g(k.b bVar) {
        boolean z10;
        k.b bVar2 = this.f3764d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == k.b.INITIALIZED && bVar == k.b.DESTROYED) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.f3764d = bVar;
            if (!this.f3767g && this.f3766f == 0) {
                this.f3767g = true;
                i();
                this.f3767g = false;
                if (this.f3764d == k.b.DESTROYED) {
                    this.f3763c = new p.a<>();
                    return;
                }
                return;
            }
            this.h = true;
            return;
        }
        throw new IllegalStateException(("no event down from " + this.f3764d + " in component " + this.f3765e.get()).toString());
    }

    public final void h(@NotNull k.b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        e("setCurrentState");
        g(state);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        boolean z10;
        r rVar = this.f3765e.get();
        if (rVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p.a<q, a> aVar = this.f3763c;
            if (aVar.f26941d != 0) {
                b.c<q, a> cVar = aVar.f26938a;
                Intrinsics.c(cVar);
                k.b bVar = cVar.f26943b.f3770a;
                b.c<q, a> cVar2 = this.f3763c.f26939b;
                Intrinsics.c(cVar2);
                k.b bVar2 = cVar2.f26943b.f3770a;
                if (bVar != bVar2 || this.f3764d != bVar2) {
                    z10 = false;
                    if (z10) {
                        this.h = false;
                        k.b bVar3 = this.f3764d;
                        b.c<q, a> cVar3 = this.f3763c.f26938a;
                        Intrinsics.c(cVar3);
                        int compareTo = bVar3.compareTo(cVar3.f26943b.f3770a);
                        ArrayList<k.b> arrayList = this.f3768i;
                        if (compareTo < 0) {
                            p.a<q, a> aVar2 = this.f3763c;
                            b.C0355b c0355b = new b.C0355b(aVar2.f26939b, aVar2.f26938a);
                            aVar2.f26940c.put(c0355b, Boolean.FALSE);
                            Intrinsics.checkNotNullExpressionValue(c0355b, "observerMap.descendingIterator()");
                            while (c0355b.hasNext() && !this.h) {
                                Map.Entry entry = (Map.Entry) c0355b.next();
                                Intrinsics.checkNotNullExpressionValue(entry, "next()");
                                q qVar = (q) entry.getKey();
                                a aVar3 = (a) entry.getValue();
                                while (aVar3.f3770a.compareTo(this.f3764d) > 0 && !this.h && this.f3763c.f26937e.containsKey(qVar)) {
                                    k.a.C0034a c0034a = k.a.Companion;
                                    k.b bVar4 = aVar3.f3770a;
                                    c0034a.getClass();
                                    k.a a10 = k.a.C0034a.a(bVar4);
                                    if (a10 != null) {
                                        arrayList.add(a10.getTargetState());
                                        aVar3.a(rVar, a10);
                                        arrayList.remove(arrayList.size() - 1);
                                    } else {
                                        throw new IllegalStateException("no event down from " + aVar3.f3770a);
                                    }
                                }
                            }
                        }
                        b.c<q, a> cVar4 = this.f3763c.f26939b;
                        if (!this.h && cVar4 != null && this.f3764d.compareTo(cVar4.f26943b.f3770a) > 0) {
                            p.a<q, a> aVar4 = this.f3763c;
                            aVar4.getClass();
                            b.d dVar = new b.d();
                            aVar4.f26940c.put(dVar, Boolean.FALSE);
                            Intrinsics.checkNotNullExpressionValue(dVar, "observerMap.iteratorWithAdditions()");
                            while (dVar.hasNext() && !this.h) {
                                Map.Entry entry2 = (Map.Entry) dVar.next();
                                q qVar2 = (q) entry2.getKey();
                                a aVar5 = (a) entry2.getValue();
                                while (aVar5.f3770a.compareTo(this.f3764d) < 0 && !this.h && this.f3763c.f26937e.containsKey(qVar2)) {
                                    arrayList.add(aVar5.f3770a);
                                    k.a.C0034a c0034a2 = k.a.Companion;
                                    k.b bVar5 = aVar5.f3770a;
                                    c0034a2.getClass();
                                    k.a b9 = k.a.C0034a.b(bVar5);
                                    if (b9 != null) {
                                        aVar5.a(rVar, b9);
                                        arrayList.remove(arrayList.size() - 1);
                                    } else {
                                        throw new IllegalStateException("no event up from " + aVar5.f3770a);
                                    }
                                }
                            }
                        }
                    } else {
                        this.h = false;
                        this.f3769j.setValue(this.f3764d);
                        return;
                    }
                }
            }
            z10 = true;
            if (z10) {
            }
        }
    }
}
