package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import r0.e;
import v0.e0;

/* compiled from: SpecialEffectsController.java */
/* loaded from: classes.dex */
public abstract class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f3367a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<e> f3368b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<e> f3369c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public boolean f3370d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3371e = false;

    /* compiled from: SpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f3372a;

        public a(d dVar) {
            this.f3372a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList<e> arrayList = c1.this.f3368b;
            d dVar = this.f3372a;
            if (arrayList.contains(dVar)) {
                dVar.f3378a.applyState(dVar.f3380c.O);
            }
        }
    }

    /* compiled from: SpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f3374a;

        public b(d dVar) {
            this.f3374a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c1 c1Var = c1.this;
            ArrayList<e> arrayList = c1Var.f3368b;
            d dVar = this.f3374a;
            arrayList.remove(dVar);
            c1Var.f3369c.remove(dVar);
        }
    }

    /* compiled from: SpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3376a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3377b;

        static {
            int[] iArr = new int[e.b.values().length];
            f3377b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3377b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3377b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f3376a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3376a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3376a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3376a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: SpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static class d extends e {

        @NonNull
        public final p0 h;

        public d(@NonNull e.c cVar, @NonNull e.b bVar, @NonNull p0 p0Var, @NonNull r0.e eVar) {
            super(cVar, bVar, p0Var.f3532c, eVar);
            this.h = p0Var;
        }

        @Override // androidx.fragment.app.c1.e
        public final void b() {
            super.b();
            this.h.k();
        }

        @Override // androidx.fragment.app.c1.e
        public final void d() {
            float f10;
            e.b bVar = this.f3379b;
            e.b bVar2 = e.b.ADDING;
            p0 p0Var = this.h;
            if (bVar == bVar2) {
                Fragment fragment = p0Var.f3532c;
                View findFocus = fragment.O.findFocus();
                if (findFocus != null) {
                    fragment.r().f3329o = findFocus;
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + fragment);
                    }
                }
                View i02 = this.f3380c.i0();
                if (i02.getParent() == null) {
                    p0Var.b();
                    i02.setAlpha(0.0f);
                }
                if (i02.getAlpha() == 0.0f && i02.getVisibility() == 0) {
                    i02.setVisibility(4);
                }
                Fragment.d dVar = fragment.R;
                if (dVar == null) {
                    f10 = 1.0f;
                } else {
                    f10 = dVar.f3328n;
                }
                i02.setAlpha(f10);
                return;
            }
            if (bVar == e.b.REMOVING) {
                Fragment fragment2 = p0Var.f3532c;
                View i03 = fragment2.i0();
                if (h0.H(2)) {
                    Log.v("FragmentManager", "Clearing focus " + i03.findFocus() + " on view " + i03 + " for Fragment " + fragment2);
                }
                i03.clearFocus();
            }
        }
    }

    public c1(@NonNull ViewGroup viewGroup) {
        this.f3367a = viewGroup;
    }

    @NonNull
    public static c1 f(@NonNull ViewGroup viewGroup, @NonNull d1 d1Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof c1) {
            return (c1) tag;
        }
        ((h0.e) d1Var).getClass();
        androidx.fragment.app.d dVar = new androidx.fragment.app.d(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, dVar);
        return dVar;
    }

    public final void a(@NonNull e.c cVar, @NonNull e.b bVar, @NonNull p0 p0Var) {
        synchronized (this.f3368b) {
            r0.e eVar = new r0.e();
            e d5 = d(p0Var.f3532c);
            if (d5 != null) {
                d5.c(cVar, bVar);
                return;
            }
            d dVar = new d(cVar, bVar, p0Var, eVar);
            this.f3368b.add(dVar);
            dVar.f3381d.add(new a(dVar));
            dVar.f3381d.add(new b(dVar));
        }
    }

    public abstract void b(@NonNull ArrayList arrayList, boolean z10);

    public final void c() {
        if (this.f3371e) {
            return;
        }
        ViewGroup viewGroup = this.f3367a;
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        if (!e0.g.b(viewGroup)) {
            e();
            this.f3370d = false;
            return;
        }
        synchronized (this.f3368b) {
            if (!this.f3368b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f3369c);
                this.f3369c.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                    }
                    eVar.a();
                    if (!eVar.f3384g) {
                        this.f3369c.add(eVar);
                    }
                }
                h();
                ArrayList arrayList2 = new ArrayList(this.f3368b);
                this.f3368b.clear();
                this.f3369c.addAll(arrayList2);
                if (h0.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).d();
                }
                b(arrayList2, this.f3370d);
                this.f3370d = false;
                if (h0.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                }
            }
        }
    }

    public final e d(@NonNull Fragment fragment) {
        Iterator<e> it = this.f3368b.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f3380c.equals(fragment) && !next.f3383f) {
                return next;
            }
        }
        return null;
    }

    public final void e() {
        String str;
        String str2;
        if (h0.H(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f3367a;
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        boolean b9 = e0.g.b(viewGroup);
        synchronized (this.f3368b) {
            h();
            Iterator<e> it = this.f3368b.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            Iterator it2 = new ArrayList(this.f3369c).iterator();
            while (it2.hasNext()) {
                e eVar = (e) it2.next();
                if (h0.H(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (b9) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f3367a + " is not attached to window. ";
                    }
                    sb2.append(str2);
                    sb2.append("Cancelling running operation ");
                    sb2.append(eVar);
                    Log.v("FragmentManager", sb2.toString());
                }
                eVar.a();
            }
            Iterator it3 = new ArrayList(this.f3368b).iterator();
            while (it3.hasNext()) {
                e eVar2 = (e) it3.next();
                if (h0.H(2)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("SpecialEffectsController: ");
                    if (b9) {
                        str = "";
                    } else {
                        str = "Container " + this.f3367a + " is not attached to window. ";
                    }
                    sb3.append(str);
                    sb3.append("Cancelling pending operation ");
                    sb3.append(eVar2);
                    Log.v("FragmentManager", sb3.toString());
                }
                eVar2.a();
            }
        }
    }

    public final void g() {
        synchronized (this.f3368b) {
            h();
            this.f3371e = false;
            int size = this.f3368b.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                e eVar = this.f3368b.get(size);
                e.c from = e.c.from(eVar.f3380c.O);
                e.c cVar = eVar.f3378a;
                e.c cVar2 = e.c.VISIBLE;
                if (cVar == cVar2 && from != cVar2) {
                    Fragment.d dVar = eVar.f3380c.R;
                    this.f3371e = false;
                    break;
                }
            }
        }
    }

    public final void h() {
        Iterator<e> it = this.f3368b.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f3379b == e.b.ADDING) {
                next.c(e.c.from(next.f3380c.i0().getVisibility()), e.b.NONE);
            }
        }
    }

    /* compiled from: SpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public c f3378a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public b f3379b;

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public final Fragment f3380c;

        /* renamed from: d, reason: collision with root package name */
        @NonNull
        public final ArrayList f3381d = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        @NonNull
        public final HashSet<r0.e> f3382e = new HashSet<>();

        /* renamed from: f, reason: collision with root package name */
        public boolean f3383f = false;

        /* renamed from: g, reason: collision with root package name */
        public boolean f3384g = false;

        /* compiled from: SpecialEffectsController.java */
        /* loaded from: classes.dex */
        public class a implements e.b {
            public a() {
            }

            @Override // r0.e.b
            public final void onCancel() {
                e.this.a();
            }
        }

        /* compiled from: SpecialEffectsController.java */
        /* loaded from: classes.dex */
        public enum b {
            NONE,
            ADDING,
            REMOVING
        }

        public e(@NonNull c cVar, @NonNull b bVar, @NonNull Fragment fragment, @NonNull r0.e eVar) {
            this.f3378a = cVar;
            this.f3379b = bVar;
            this.f3380c = fragment;
            eVar.b(new a());
        }

        public final void a() {
            if (this.f3383f) {
                return;
            }
            this.f3383f = true;
            HashSet<r0.e> hashSet = this.f3382e;
            if (hashSet.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(hashSet).iterator();
            while (it.hasNext()) {
                ((r0.e) it.next()).a();
            }
        }

        public void b() {
            if (this.f3384g) {
                return;
            }
            if (h0.H(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f3384g = true;
            Iterator it = this.f3381d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void c(@NonNull c cVar, @NonNull b bVar) {
            int i10 = c.f3377b[bVar.ordinal()];
            Fragment fragment = this.f3380c;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3 && this.f3378a != c.REMOVED) {
                        if (h0.H(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f3378a + " -> " + cVar + ". ");
                        }
                        this.f3378a = cVar;
                        return;
                    }
                    return;
                }
                if (h0.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f3378a + " -> REMOVED. mLifecycleImpact  = " + this.f3379b + " to REMOVING.");
                }
                this.f3378a = c.REMOVED;
                this.f3379b = b.REMOVING;
                return;
            }
            if (this.f3378a == c.REMOVED) {
                if (h0.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f3379b + " to ADDING.");
                }
                this.f3378a = c.VISIBLE;
                this.f3379b = b.ADDING;
            }
        }

        @NonNull
        public final String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f3378a + "} {mLifecycleImpact = " + this.f3379b + "} {mFragment = " + this.f3380c + "}";
        }

        /* compiled from: SpecialEffectsController.java */
        /* loaded from: classes.dex */
        public enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            @NonNull
            public static c from(@NonNull View view) {
                if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                    return INVISIBLE;
                }
                return from(view.getVisibility());
            }

            public void applyState(@NonNull View view) {
                int i10 = c.f3376a[ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                if (h0.H(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                                }
                                view.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        if (h0.H(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                        }
                        view.setVisibility(8);
                        return;
                    }
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                    }
                    viewGroup.removeView(view);
                }
            }

            @NonNull
            public static c from(int i10) {
                if (i10 == 0) {
                    return VISIBLE;
                }
                if (i10 == 4) {
                    return INVISIBLE;
                }
                if (i10 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException(ag.x.f("Unknown visibility ", i10));
            }
        }

        public void d() {
        }
    }
}
