package y4;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: Transition.java */
/* loaded from: classes.dex */
public abstract class w implements Cloneable {
    public static final int[] E = {2, 1, 3, 4};
    public static final a F = new a();
    public static final ThreadLocal<w.b<Animator, b>> G = new ThreadLocal<>();
    public c C;
    public ArrayList<c0> u;

    /* renamed from: v, reason: collision with root package name */
    public ArrayList<c0> f36640v;

    /* renamed from: a, reason: collision with root package name */
    public final String f36628a = getClass().getName();

    /* renamed from: b, reason: collision with root package name */
    public long f36629b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f36630c = -1;

    /* renamed from: d, reason: collision with root package name */
    public TimeInterpolator f36631d = null;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList<Integer> f36632e = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList<View> f36633f = new ArrayList<>();

    /* renamed from: i, reason: collision with root package name */
    public ArrayList<View> f36634i = null;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList<View> f36635p = null;

    /* renamed from: q, reason: collision with root package name */
    public d0 f36636q = new d0();

    /* renamed from: r, reason: collision with root package name */
    public d0 f36637r = new d0();

    /* renamed from: s, reason: collision with root package name */
    public b0 f36638s = null;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f36639t = E;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList<Animator> f36641w = new ArrayList<>();

    /* renamed from: x, reason: collision with root package name */
    public int f36642x = 0;

    /* renamed from: y, reason: collision with root package name */
    public boolean f36643y = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f36644z = false;
    public ArrayList<d> A = null;
    public ArrayList<Animator> B = new ArrayList<>();
    public t D = F;

    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public class a extends t {
        @Override // y4.t
        public final Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final View f36645a;

        /* renamed from: b, reason: collision with root package name */
        public final String f36646b;

        /* renamed from: c, reason: collision with root package name */
        public final c0 f36647c;

        /* renamed from: d, reason: collision with root package name */
        public final o0 f36648d;

        /* renamed from: e, reason: collision with root package name */
        public final w f36649e;

        public b(View view, String str, w wVar, n0 n0Var, c0 c0Var) {
            this.f36645a = view;
            this.f36646b = str;
            this.f36647c = c0Var;
            this.f36648d = n0Var;
            this.f36649e = wVar;
        }
    }

    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public static abstract class c {
    }

    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b();

        void c(@NonNull w wVar);

        void d(@NonNull w wVar);

        void e();
    }

    public static void d(d0 d0Var, View view, c0 c0Var) {
        d0Var.f36538a.put(view, c0Var);
        int id2 = view.getId();
        if (id2 >= 0) {
            SparseArray<View> sparseArray = d0Var.f36539b;
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        String k10 = e0.i.k(view);
        if (k10 != null) {
            w.b<String, View> bVar = d0Var.f36541d;
            if (bVar.containsKey(k10)) {
                bVar.put(k10, null);
            } else {
                bVar.put(k10, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                w.e<View> eVar = d0Var.f36540c;
                if (eVar.f33675a) {
                    eVar.d();
                }
                if (a7.g.C(eVar.f33676b, eVar.f33678d, itemIdAtPosition) >= 0) {
                    View view2 = (View) eVar.e(itemIdAtPosition, null);
                    if (view2 != null) {
                        e0.d.r(view2, false);
                        eVar.g(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                e0.d.r(view, true);
                eVar.g(itemIdAtPosition, view);
            }
        }
    }

    public static ArrayList p(ArrayList arrayList, View view) {
        if (view != null) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(view)) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    public static w.b<Animator, b> r() {
        ThreadLocal<w.b<Animator, b>> threadLocal = G;
        w.b<Animator, b> bVar = threadLocal.get();
        if (bVar == null) {
            w.b<Animator, b> bVar2 = new w.b<>();
            threadLocal.set(bVar2);
            return bVar2;
        }
        return bVar;
    }

    public static boolean w(c0 c0Var, c0 c0Var2, String str) {
        Object obj = c0Var.f36534a.get(str);
        Object obj2 = c0Var2.f36534a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(ViewGroup viewGroup) {
        if (this.f36643y) {
            if (!this.f36644z) {
                ArrayList<Animator> arrayList = this.f36641w;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        arrayList.get(size).resume();
                    }
                }
                ArrayList<d> arrayList2 = this.A;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.A.clone();
                    int size2 = arrayList3.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((d) arrayList3.get(i10)).e();
                    }
                }
            }
            this.f36643y = false;
        }
    }

    public void B() {
        J();
        w.b<Animator, b> r10 = r();
        Iterator<Animator> it = this.B.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (r10.containsKey(next)) {
                J();
                if (next != null) {
                    next.addListener(new x(this, r10));
                    long j10 = this.f36630c;
                    if (j10 >= 0) {
                        next.setDuration(j10);
                    }
                    long j11 = this.f36629b;
                    if (j11 >= 0) {
                        next.setStartDelay(next.getStartDelay() + j11);
                    }
                    TimeInterpolator timeInterpolator = this.f36631d;
                    if (timeInterpolator != null) {
                        next.setInterpolator(timeInterpolator);
                    }
                    next.addListener(new y(this));
                    next.start();
                }
            }
        }
        this.B.clear();
        o();
    }

    @NonNull
    public void D(long j10) {
        this.f36630c = j10;
    }

    public void E(c cVar) {
        this.C = cVar;
    }

    @NonNull
    public void F(TimeInterpolator timeInterpolator) {
        this.f36631d = timeInterpolator;
    }

    public void G(t tVar) {
        if (tVar == null) {
            this.D = F;
        } else {
            this.D = tVar;
        }
    }

    @NonNull
    public void I(long j10) {
        this.f36629b = j10;
    }

    public final void J() {
        if (this.f36642x == 0) {
            ArrayList<d> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((d) arrayList2.get(i10)).d(this);
                }
            }
            this.f36644z = false;
        }
        this.f36642x++;
    }

    public String K(String str) {
        StringBuilder o10 = a0.a.o(str);
        o10.append(getClass().getSimpleName());
        o10.append("@");
        o10.append(Integer.toHexString(hashCode()));
        o10.append(": ");
        String sb2 = o10.toString();
        if (this.f36630c != -1) {
            sb2 = a2.p.j(a2.p.m(sb2, "dur("), this.f36630c, ") ");
        }
        if (this.f36629b != -1) {
            sb2 = a2.p.j(a2.p.m(sb2, "dly("), this.f36629b, ") ");
        }
        if (this.f36631d != null) {
            StringBuilder m4 = a2.p.m(sb2, "interp(");
            m4.append(this.f36631d);
            m4.append(") ");
            sb2 = m4.toString();
        }
        ArrayList<Integer> arrayList = this.f36632e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f36633f;
        if (size > 0 || arrayList2.size() > 0) {
            String h = a0.f.h(sb2, "tgts(");
            if (arrayList.size() > 0) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (i10 > 0) {
                        h = a0.f.h(h, ", ");
                    }
                    StringBuilder o11 = a0.a.o(h);
                    o11.append(arrayList.get(i10));
                    h = o11.toString();
                }
            }
            if (arrayList2.size() > 0) {
                for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                    if (i11 > 0) {
                        h = a0.f.h(h, ", ");
                    }
                    StringBuilder o12 = a0.a.o(h);
                    o12.append(arrayList2.get(i11));
                    h = o12.toString();
                }
            }
            return a0.f.h(h, ")");
        }
        return sb2;
    }

    @NonNull
    public void b(@NonNull d dVar) {
        if (this.A == null) {
            this.A = new ArrayList<>();
        }
        this.A.add(dVar);
    }

    @NonNull
    public void c(@NonNull View view) {
        this.f36633f.add(view);
    }

    public void cancel() {
        ArrayList<Animator> arrayList = this.f36641w;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                arrayList.get(size).cancel();
            }
        }
        ArrayList<d> arrayList2 = this.A;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.A.clone();
            int size2 = arrayList3.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((d) arrayList3.get(i10)).b();
            }
        }
    }

    public abstract void e(@NonNull c0 c0Var);

    public final void f(View view, boolean z10) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList<View> arrayList = this.f36634i;
        if (arrayList != null && arrayList.contains(view)) {
            return;
        }
        if (view.getParent() instanceof ViewGroup) {
            c0 c0Var = new c0(view);
            if (z10) {
                i(c0Var);
            } else {
                e(c0Var);
            }
            c0Var.f36536c.add(this);
            g(c0Var);
            if (z10) {
                d(this.f36636q, view, c0Var);
            } else {
                d(this.f36637r, view, c0Var);
            }
        }
        if (view instanceof ViewGroup) {
            ArrayList<View> arrayList2 = this.f36635p;
            if (arrayList2 != null && arrayList2.contains(view)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                f(viewGroup.getChildAt(i10), z10);
            }
        }
    }

    public abstract void i(@NonNull c0 c0Var);

    public final void j(ViewGroup viewGroup, boolean z10) {
        k(z10);
        ArrayList<Integer> arrayList = this.f36632e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f36633f;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z10);
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View findViewById = viewGroup.findViewById(arrayList.get(i10).intValue());
            if (findViewById != null) {
                c0 c0Var = new c0(findViewById);
                if (z10) {
                    i(c0Var);
                } else {
                    e(c0Var);
                }
                c0Var.f36536c.add(this);
                g(c0Var);
                if (z10) {
                    d(this.f36636q, findViewById, c0Var);
                } else {
                    d(this.f36637r, findViewById, c0Var);
                }
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view = arrayList2.get(i11);
            c0 c0Var2 = new c0(view);
            if (z10) {
                i(c0Var2);
            } else {
                e(c0Var2);
            }
            c0Var2.f36536c.add(this);
            g(c0Var2);
            if (z10) {
                d(this.f36636q, view, c0Var2);
            } else {
                d(this.f36637r, view, c0Var2);
            }
        }
    }

    public final void k(boolean z10) {
        if (z10) {
            this.f36636q.f36538a.clear();
            this.f36636q.f36539b.clear();
            this.f36636q.f36540c.b();
        } else {
            this.f36637r.f36538a.clear();
            this.f36637r.f36539b.clear();
            this.f36637r.f36540c.b();
        }
    }

    @Override // 
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public w clone() {
        try {
            w wVar = (w) super.clone();
            wVar.B = new ArrayList<>();
            wVar.f36636q = new d0();
            wVar.f36637r = new d0();
            wVar.u = null;
            wVar.f36640v = null;
            return wVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator m(@NonNull ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        return null;
    }

    public void n(ViewGroup viewGroup, d0 d0Var, d0 d0Var2, ArrayList<c0> arrayList, ArrayList<c0> arrayList2) {
        boolean z10;
        Animator m4;
        View view;
        Animator animator;
        c0 c0Var;
        Animator animator2;
        c0 c0Var2;
        ViewGroup viewGroup2 = viewGroup;
        w.b<Animator, b> r10 = r();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            c0 c0Var3 = arrayList.get(i10);
            c0 c0Var4 = arrayList2.get(i10);
            if (c0Var3 != null && !c0Var3.f36536c.contains(this)) {
                c0Var3 = null;
            }
            if (c0Var4 != null && !c0Var4.f36536c.contains(this)) {
                c0Var4 = null;
            }
            if (c0Var3 != null || c0Var4 != null) {
                if (c0Var3 != null && c0Var4 != null && !u(c0Var3, c0Var4)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && (m4 = m(viewGroup2, c0Var3, c0Var4)) != null) {
                    if (c0Var4 != null) {
                        String[] s10 = s();
                        view = c0Var4.f36535b;
                        if (s10 != null && s10.length > 0) {
                            c0Var2 = new c0(view);
                            c0 orDefault = d0Var2.f36538a.getOrDefault(view, null);
                            if (orDefault != null) {
                                int i11 = 0;
                                while (i11 < s10.length) {
                                    HashMap hashMap = c0Var2.f36534a;
                                    Animator animator3 = m4;
                                    String str = s10[i11];
                                    hashMap.put(str, orDefault.f36534a.get(str));
                                    i11++;
                                    m4 = animator3;
                                    s10 = s10;
                                }
                            }
                            Animator animator4 = m4;
                            int i12 = r10.f33700c;
                            int i13 = 0;
                            while (true) {
                                if (i13 < i12) {
                                    b orDefault2 = r10.getOrDefault(r10.k(i13), null);
                                    if (orDefault2.f36647c != null && orDefault2.f36645a == view && orDefault2.f36646b.equals(this.f36628a) && orDefault2.f36647c.equals(c0Var2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i13++;
                                } else {
                                    animator2 = animator4;
                                    break;
                                }
                            }
                        } else {
                            animator2 = m4;
                            c0Var2 = null;
                        }
                        animator = animator2;
                        c0Var = c0Var2;
                    } else {
                        view = c0Var3.f36535b;
                        animator = m4;
                        c0Var = null;
                    }
                    if (animator != null) {
                        String str2 = this.f36628a;
                        j0 j0Var = f0.f36566a;
                        r10.put(animator, new b(view, str2, this, new n0(viewGroup2), c0Var));
                        this.B.add(animator);
                    }
                    i10++;
                    viewGroup2 = viewGroup;
                }
            }
            i10++;
            viewGroup2 = viewGroup;
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator5 = this.B.get(sparseIntArray.keyAt(i14));
                animator5.setStartDelay(animator5.getStartDelay() + (sparseIntArray.valueAt(i14) - Long.MAX_VALUE));
            }
        }
    }

    public final void o() {
        int i10 = this.f36642x - 1;
        this.f36642x = i10;
        if (i10 == 0) {
            ArrayList<d> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((d) arrayList2.get(i11)).c(this);
                }
            }
            for (int i12 = 0; i12 < this.f36636q.f36540c.j(); i12++) {
                View k10 = this.f36636q.f36540c.k(i12);
                if (k10 != null) {
                    WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                    e0.d.r(k10, false);
                }
            }
            for (int i13 = 0; i13 < this.f36637r.f36540c.j(); i13++) {
                View k11 = this.f36637r.f36540c.k(i13);
                if (k11 != null) {
                    WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
                    e0.d.r(k11, false);
                }
            }
            this.f36644z = true;
        }
    }

    public final c0 q(View view, boolean z10) {
        ArrayList<c0> arrayList;
        ArrayList<c0> arrayList2;
        b0 b0Var = this.f36638s;
        if (b0Var != null) {
            return b0Var.q(view, z10);
        }
        if (z10) {
            arrayList = this.u;
        } else {
            arrayList = this.f36640v;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                c0 c0Var = arrayList.get(i10);
                if (c0Var == null) {
                    return null;
                }
                if (c0Var.f36535b == view) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 < 0) {
            return null;
        }
        if (z10) {
            arrayList2 = this.f36640v;
        } else {
            arrayList2 = this.u;
        }
        return arrayList2.get(i10);
    }

    public String[] s() {
        return null;
    }

    public final c0 t(@NonNull View view, boolean z10) {
        d0 d0Var;
        b0 b0Var = this.f36638s;
        if (b0Var != null) {
            return b0Var.t(view, z10);
        }
        if (z10) {
            d0Var = this.f36636q;
        } else {
            d0Var = this.f36637r;
        }
        return d0Var.f36538a.getOrDefault(view, null);
    }

    public final String toString() {
        return K("");
    }

    public boolean u(c0 c0Var, c0 c0Var2) {
        if (c0Var == null || c0Var2 == null) {
            return false;
        }
        String[] s10 = s();
        if (s10 != null) {
            for (String str : s10) {
                if (!w(c0Var, c0Var2, str)) {
                }
            }
            return false;
        }
        Iterator it = c0Var.f36534a.keySet().iterator();
        while (it.hasNext()) {
            if (w(c0Var, c0Var2, (String) it.next())) {
            }
        }
        return false;
        return true;
    }

    public final boolean v(View view) {
        int id2 = view.getId();
        ArrayList<View> arrayList = this.f36634i;
        if (arrayList != null && arrayList.contains(view)) {
            return false;
        }
        ArrayList<Integer> arrayList2 = this.f36632e;
        int size = arrayList2.size();
        ArrayList<View> arrayList3 = this.f36633f;
        if ((size != 0 || arrayList3.size() != 0) && !arrayList2.contains(Integer.valueOf(id2)) && !arrayList3.contains(view)) {
            return false;
        }
        return true;
    }

    public void x(View view) {
        if (!this.f36644z) {
            ArrayList<Animator> arrayList = this.f36641w;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).pause();
            }
            ArrayList<d> arrayList2 = this.A;
            if (arrayList2 != null && arrayList2.size() > 0) {
                ArrayList arrayList3 = (ArrayList) this.A.clone();
                int size2 = arrayList3.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    ((d) arrayList3.get(i10)).a();
                }
            }
            this.f36643y = true;
        }
    }

    @NonNull
    public void y(@NonNull d dVar) {
        ArrayList<d> arrayList = this.A;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.A.size() == 0) {
            this.A = null;
        }
    }

    @NonNull
    public void z(@NonNull View view) {
        this.f36633f.remove(view);
    }

    public void H() {
    }

    public void g(c0 c0Var) {
    }
}
