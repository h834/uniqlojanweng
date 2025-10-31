package wi;

import a2.p;
import android.os.Bundle;
import android.view.View;
import androidx.datastore.preferences.protobuf.f;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.fragment.app.s0;
import androidx.fragment.app.t0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Stack;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.n;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import v0.e0;
import v0.p0;
import zr.q;
import zr.z;

/* compiled from: FragNavController.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final String f34264p = a.class.getName().concat(":EXTRA_TAG_COUNT");

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final String f34265q = a.class.getName().concat(":EXTRA_SELECTED_TAB_INDEX");

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String f34266r = a.class.getName().concat(":EXTRA_CURRENT_FRAGMENT");

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public static final String f34267s = a.class.getName().concat(":EXTRA_FRAGMENT_STACK");

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h0 f34268a;

    /* renamed from: b, reason: collision with root package name */
    public final int f34269b;

    /* renamed from: c, reason: collision with root package name */
    public List<? extends Fragment> f34270c;

    /* renamed from: d, reason: collision with root package name */
    public wi.d f34271d;

    /* renamed from: e, reason: collision with root package name */
    public b f34272e;

    /* renamed from: f, reason: collision with root package name */
    public List<String> f34273f;

    /* renamed from: g, reason: collision with root package name */
    public c f34274g;

    @NotNull
    public f h;

    /* renamed from: i, reason: collision with root package name */
    public int f34275i;

    /* renamed from: j, reason: collision with root package name */
    public int f34276j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final ArrayList f34277k;

    /* renamed from: l, reason: collision with root package name */
    public int f34278l;

    /* renamed from: m, reason: collision with root package name */
    public Fragment f34279m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public xi.a f34280n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f34281o;

    /* compiled from: FragNavController.kt */
    /* renamed from: wi.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class C0500a implements wi.b {
        public C0500a() {
        }

        @Override // wi.b
        public final int a(int i10, wi.d dVar) {
            a aVar = a.this;
            if ((aVar.h instanceof xi.d) && aVar.l()) {
                throw new UnsupportedOperationException("You can not popFragment the rootFragment. If you need to change this fragment, use replaceFragment(fragment)");
            }
            boolean z10 = true;
            if (i10 >= 1) {
                int i11 = aVar.f34276j;
                if (i11 != -1) {
                    Stack stack = (Stack) aVar.f34277k.get(i11);
                    int size = stack.size() - 1;
                    if (i10 >= size) {
                        aVar.b(dVar);
                        return size;
                    }
                    androidx.fragment.app.a d5 = aVar.d(dVar, true, true);
                    for (int i12 = 0; i12 < i10; i12++) {
                        Object pop = stack.pop();
                        Intrinsics.checkNotNullExpressionValue(pop, "pop(...)");
                        Fragment h = aVar.h((String) pop);
                        if (h != null) {
                            String str = h.G;
                            if (str != null) {
                                aVar.f34281o.remove(str);
                            }
                            d5.n(h);
                        }
                    }
                    if (aVar.f34275i == 1) {
                        z10 = false;
                    }
                    Fragment a10 = aVar.a(d5, z10);
                    a.c(d5, dVar);
                    aVar.f34279m = a10;
                    c cVar = aVar.f34274g;
                    if (cVar != null) {
                        aVar.f();
                        cVar.i(d.POP);
                        return i10;
                    }
                    return i10;
                }
                throw new UnsupportedOperationException("You can not pop fragments when no tab is selected");
            }
            throw new UnsupportedOperationException("popFragments parameter needs to be greater than 0");
        }
    }

    /* compiled from: FragNavController.kt */
    /* loaded from: classes2.dex */
    public interface b {
        int g();

        @NotNull
        wn.a h(int i10);
    }

    /* compiled from: FragNavController.kt */
    /* loaded from: classes2.dex */
    public interface c {
        void c();

        void i(@NotNull d dVar);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FragNavController.kt */
    /* loaded from: classes2.dex */
    public static final class d {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d PUSH = new d("PUSH", 0);
        public static final d POP = new d("POP", 1);
        public static final d REPLACE = new d("REPLACE", 2);

        private static final /* synthetic */ d[] $values() {
            return new d[]{PUSH, POP, REPLACE};
        }

        static {
            d[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private d(String str, int i10) {
        }

        @NotNull
        public static fs.a<d> getEntries() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    public a(@NotNull h0 fragmentManger, int i10) {
        Intrinsics.checkNotNullParameter(fragmentManger, "fragmentManger");
        this.f34268a = fragmentManger;
        this.f34269b = i10;
        this.h = new xi.d();
        this.f34277k = new ArrayList();
        this.f34280n = new xi.c(new C0500a());
        this.f34281o = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0005, code lost:
    
        if (r2.f34284b == true) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(androidx.fragment.app.a aVar, wi.d dVar) {
        boolean z10;
        if (dVar != null) {
            z10 = true;
        }
        z10 = false;
        if (z10) {
            aVar.h();
        } else {
            aVar.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void k(a aVar, Bundle bundle) {
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        b bVar = aVar.f34272e;
        if (bVar == null && aVar.f34270c == null) {
            throw new IndexOutOfBoundsException("Either a root fragment(s) needs to be set, or a fragment listener");
        }
        if (bVar != null && aVar.f34270c != null) {
            throw new IllegalStateException("Shouldn't have both a rootFragmentListener and rootFragments set, this is clearly a mistake");
        }
        if (bVar != null) {
            i10 = bVar.g();
        } else {
            List<? extends Fragment> list = aVar.f34270c;
            if (list != null) {
                i10 = list.size();
            } else {
                i10 = 0;
            }
        }
        ArrayList arrayList = aVar.f34277k;
        if (bundle != null) {
            aVar.f34278l = bundle.getInt(f34264p, 0);
            String string = bundle.getString(f34266r);
            if (string != null) {
                aVar.f34279m = aVar.h(string);
            }
            try {
                JSONArray jSONArray = new JSONArray(bundle.getString(f34267s));
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(i11);
                    Stack stack = new Stack();
                    IntRange c10 = kotlin.ranges.f.c(0, jSONArray2.length());
                    ArrayList arrayList2 = new ArrayList(q.i(c10));
                    ss.b it = c10.iterator();
                    while (it.f31349c) {
                        arrayList2.add(jSONArray2.getString(it.nextInt()));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        String str = (String) next;
                        if (str != null && str.length() != 0) {
                            z14 = false;
                            if (z14 && !n.j("null", str, true)) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                arrayList3.add(next);
                            }
                        }
                        z14 = true;
                        if (z14) {
                        }
                        z15 = false;
                        if (!z15) {
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        String str2 = (String) it3.next();
                        if (str2 != null) {
                            stack.add(str2);
                        }
                    }
                    arrayList.add(stack);
                }
                int i12 = bundle.getInt(f34265q);
                if (i12 >= 0 && i12 < 20) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    aVar.f34276j = i12;
                    aVar.f34280n.a(i12);
                    c cVar = aVar.f34274g;
                    if (cVar != null) {
                        cVar.c();
                    }
                }
                z10 = true;
            } catch (Throwable unused) {
                aVar.f34278l = 0;
                aVar.f34279m = null;
                arrayList.clear();
            }
            if (z10) {
                arrayList.clear();
                for (int i13 = 0; i13 < i10; i13++) {
                    arrayList.add(new Stack());
                }
                aVar.f34276j = 0;
                if (arrayList.size() >= 0) {
                    aVar.f34280n.a(0);
                    aVar.f34276j = 0;
                    List<Fragment> E = aVar.f34268a.E();
                    Intrinsics.checkNotNullExpressionValue(E, "getFragments(...)");
                    ArrayList r10 = z.r(E);
                    boolean z16 = !r10.isEmpty();
                    LinkedHashMap linkedHashMap = aVar.f34281o;
                    if (z16) {
                        androidx.fragment.app.a d5 = aVar.d(aVar.f34271d, false, true);
                        Iterator it4 = r10.iterator();
                        while (it4.hasNext()) {
                            Fragment fragment = (Fragment) it4.next();
                            String str3 = fragment.G;
                            if (str3 != null) {
                                linkedHashMap.remove(str3);
                            }
                            d5.n(fragment);
                        }
                        c(d5, aVar.f34271d);
                    }
                    List<Fragment> E2 = aVar.i().E();
                    Intrinsics.checkNotNullExpressionValue(E2, "getFragments(...)");
                    for (Fragment fragment2 : E2) {
                        if (fragment2 instanceof androidx.fragment.app.n) {
                            ((androidx.fragment.app.n) fragment2).s0();
                        }
                    }
                    androidx.fragment.app.a d10 = aVar.d(aVar.f34271d, false, false);
                    for (int i14 = 0; i14 < 1; i14++) {
                        aVar.f34276j = i14;
                        Fragment j10 = aVar.j(i14);
                        String e10 = aVar.e(j10);
                        ((Stack) arrayList.get(aVar.f34276j)).push(e10);
                        linkedHashMap.put(e10, new WeakReference(j10));
                        d10.d(aVar.f34269b, j10, e10, 1);
                        if (i14 != 0) {
                            int i15 = aVar.f34275i;
                            if (i15 == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                d10.k(j10);
                            } else {
                                if (i15 == 3) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z12) {
                                    d10.n(j10);
                                } else {
                                    d10.m(j10);
                                }
                            }
                        } else {
                            aVar.f34279m = j10;
                        }
                    }
                    aVar.f34276j = 0;
                    c(d10, aVar.f34271d);
                    c cVar2 = aVar.f34274g;
                    if (cVar2 != null) {
                        aVar.f();
                        cVar2.c();
                        return;
                    }
                    return;
                }
                throw new IndexOutOfBoundsException("Starting index cannot be larger than the number of stacks");
            }
            aVar.f34280n.b(bundle);
            return;
        }
        z10 = false;
        if (z10) {
        }
    }

    public static void r(a aVar, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Fragment a10;
        boolean z14;
        wi.d dVar = aVar.f34271d;
        ArrayList arrayList = aVar.f34277k;
        if (i10 < arrayList.size()) {
            int i11 = aVar.f34276j;
            if (i11 != i10) {
                boolean z15 = true;
                if (i10 < i11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.fragment.app.a d5 = aVar.d(dVar, z10, true);
                int i12 = aVar.f34275i;
                if (i12 == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i12 == 3) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                aVar.o(d5, z11, z12);
                aVar.f34276j = i10;
                aVar.f34280n.a(i10);
                if (i10 == -1) {
                    c(d5, dVar);
                    a10 = null;
                } else {
                    int i13 = aVar.f34275i;
                    if (i13 == 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z13) {
                        if (i13 == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (!z14) {
                            z15 = false;
                        }
                    }
                    a10 = aVar.a(d5, z15);
                    c(d5, dVar);
                }
                aVar.f34279m = a10;
                c cVar = aVar.f34274g;
                if (cVar != null) {
                    aVar.f();
                    cVar.c();
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder l10 = p.l("Can't switch to a tab that hasn't been initialized, Index : ", i10, ", current stack size : ");
        l10.append(arrayList.size());
        l10.append(". Make sure to create all of the tabs you need in the Constructor or provide a way for them to be created via RootFragmentListener.");
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public final Fragment a(androidx.fragment.app.a aVar, boolean z10) {
        Stack stack = (Stack) this.f34277k.get(this.f34276j);
        int size = stack.size();
        Fragment fragment = null;
        int i10 = 0;
        String str = null;
        while (fragment == null && (!stack.isEmpty())) {
            i10++;
            str = (String) stack.pop();
            fragment = h(str);
        }
        if (fragment != null) {
            if (i10 > 1) {
                new IllegalStateException("Could not restore top fragment on current stack");
            }
            stack.push(str);
            if (q(fragment)) {
                aVar.p(fragment);
                return fragment;
            }
            if (z10) {
                aVar.b(new s0.a(7, fragment));
                return fragment;
            }
            aVar.p(fragment);
            return fragment;
        }
        if (size > 0) {
            new IllegalStateException("Could not restore any fragment on current stack, adding new root fragment");
        }
        Fragment j10 = j(this.f34276j);
        String e10 = e(j10);
        stack.push(e10);
        this.f34281o.put(e10, new WeakReference(j10));
        aVar.d(this.f34269b, j10, e10, 1);
        return j10;
    }

    public final void b(wi.d dVar) {
        boolean z10;
        int i10 = this.f34276j;
        if (i10 != -1) {
            Stack stack = (Stack) this.f34277k.get(i10);
            boolean z11 = true;
            if (stack.size() > 1) {
                if (i10 == this.f34276j) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.fragment.app.a d5 = d(dVar, true, z10);
                while (stack.size() > 1) {
                    Object pop = stack.pop();
                    Intrinsics.checkNotNullExpressionValue(pop, "pop(...)");
                    Fragment h = h((String) pop);
                    if (h != null) {
                        String str = h.G;
                        if (str != null) {
                            this.f34281o.remove(str);
                        }
                        d5.n(h);
                    }
                }
                if (this.f34275i == 1) {
                    z11 = false;
                }
                Fragment a10 = a(d5, z11);
                c(d5, dVar);
                this.f34279m = a10;
                c cVar = this.f34274g;
                if (cVar != null) {
                    f();
                    cVar.i(d.POP);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.fragment.app.a d(wi.d dVar, boolean z10, boolean z11) {
        String str;
        boolean z12;
        h0 h0Var = this.f34268a;
        h0Var.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(h0Var);
        Intrinsics.checkNotNullExpressionValue(aVar, "beginTransaction(...)");
        if (dVar != null) {
            if (z11) {
                if (z10) {
                    aVar.f3556b = 0;
                    aVar.f3557c = 0;
                    aVar.f3558d = 0;
                    aVar.f3559e = 0;
                } else {
                    aVar.f3556b = 0;
                    aVar.f3557c = 0;
                    aVar.f3558d = 0;
                    aVar.f3559e = 0;
                }
            }
            aVar.f3560f = 0;
            Iterator it = dVar.f34283a.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                View view = (View) pair.f21784a;
                if (view != null && (str = (String) pair.f21785b) != null) {
                    if (t0.f3581a == null && t0.f3582b == null) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        String k10 = e0.i.k(view);
                        if (k10 != null) {
                            if (aVar.f3567n == null) {
                                aVar.f3567n = new ArrayList<>();
                                aVar.f3568o = new ArrayList<>();
                            } else if (!aVar.f3568o.contains(str)) {
                                if (aVar.f3567n.contains(k10)) {
                                    throw new IllegalArgumentException(a0.f.i("A shared element with the source name '", k10, "' has already been added to the transaction."));
                                }
                            } else {
                                throw new IllegalArgumentException(a0.f.i("A shared element with the target name '", str, "' has already been added to the transaction."));
                            }
                            aVar.f3567n.add(k10);
                            aVar.f3568o.add(str);
                        } else {
                            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
                        }
                    } else {
                        continue;
                    }
                }
            }
            aVar.f3569p = dVar.f34285c;
        }
        return aVar;
    }

    public final String e(Fragment fragment) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fragment.getClass().getName());
        int i10 = this.f34278l + 1;
        this.f34278l = i10;
        sb2.append(i10);
        return sb2.toString();
    }

    public final Fragment f() {
        boolean z10;
        Fragment fragment = this.f34279m;
        boolean z11 = false;
        if (fragment != null && fragment.D()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Fragment fragment2 = this.f34279m;
            if (fragment2 != null && (!fragment2.I)) {
                z11 = true;
            }
            if (z11) {
                return fragment2;
            }
        }
        if (this.f34276j == -1) {
            return null;
        }
        ArrayList arrayList = this.f34277k;
        if (arrayList.isEmpty()) {
            return null;
        }
        Stack stack = (Stack) arrayList.get(this.f34276j);
        if (!stack.isEmpty()) {
            Object peek = stack.peek();
            Intrinsics.checkNotNullExpressionValue(peek, "peek(...)");
            Fragment h = h((String) peek);
            if (h != null) {
                this.f34279m = h;
            }
        }
        return this.f34279m;
    }

    public final Stack<Fragment> g() {
        int i10 = this.f34276j;
        if (i10 == -1) {
            return null;
        }
        Iterable<String> iterable = (Iterable) this.f34277k.get(i10);
        Stack<Fragment> stack = new Stack<>();
        for (String str : iterable) {
            Intrinsics.c(str);
            Fragment h = h(str);
            if (h != null) {
                stack.add(h);
            }
        }
        return stack;
    }

    public final Fragment h(String str) {
        LinkedHashMap linkedHashMap = this.f34281o;
        WeakReference weakReference = (WeakReference) linkedHashMap.get(str);
        if (weakReference != null) {
            Fragment fragment = (Fragment) weakReference.get();
            if (fragment != null) {
                return fragment;
            }
            linkedHashMap.remove(str);
        }
        return this.f34268a.z(str);
    }

    @NotNull
    public final h0 i() {
        Fragment f10 = f();
        boolean z10 = false;
        if (f10 != null && f10.D()) {
            z10 = true;
        }
        if (z10) {
            h0 t7 = f10.t();
            Intrinsics.c(t7);
            return t7;
        }
        return this.f34268a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.fragment.app.Fragment] */
    public final Fragment j(int i10) {
        wn.a aVar;
        b bVar = this.f34272e;
        wn.a aVar2 = null;
        if (bVar != null) {
            aVar = bVar.h(i10);
        } else {
            aVar = null;
        }
        if (aVar == null) {
            List<? extends Fragment> list = this.f34270c;
            if (list != null) {
                aVar2 = (Fragment) z.w(i10, list);
            }
            aVar = aVar2;
        }
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Either you haven't past in a fragment at this index in your constructor, or you haven't provided a way to create it while via your RootFragmentListener.getRootFragment(index)");
    }

    public final boolean l() {
        Stack stack = (Stack) z.w(this.f34276j, this.f34277k);
        if (stack != null && stack.size() == 1) {
            return true;
        }
        return false;
    }

    public final void m(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putInt(f34264p, this.f34278l);
        bundle.putInt(f34265q, this.f34276j);
        Fragment f10 = f();
        if (f10 != null) {
            bundle.putString(f34266r, f10.G);
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f34277k.iterator();
            while (it.hasNext()) {
                Stack stack = (Stack) it.next();
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = stack.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((String) it2.next());
                }
                jSONArray.put(jSONArray2);
            }
            bundle.putString(f34267s, jSONArray.toString());
        } catch (Throwable unused) {
        }
        this.f34280n.c(bundle);
    }

    public final void n(Fragment fragment, wi.d dVar) {
        boolean z10;
        if (this.f34276j != -1) {
            boolean z11 = false;
            androidx.fragment.app.a d5 = d(dVar, false, true);
            int i10 = this.f34275i;
            if (i10 != 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i10 == 3) {
                z11 = true;
            }
            o(d5, z10, z11);
            String e10 = e(fragment);
            ((Stack) this.f34277k.get(this.f34276j)).push(e10);
            this.f34281o.put(e10, new WeakReference(fragment));
            d5.d(this.f34269b, fragment, e10, 1);
            c(d5, dVar);
            this.f34279m = fragment;
            c cVar = this.f34274g;
            if (cVar != null) {
                f();
                cVar.i(d.PUSH);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (q(r1) == true) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(androidx.fragment.app.a aVar, boolean z10, boolean z11) {
        boolean z12;
        Fragment f10 = f();
        if (f10 != null) {
            Fragment f11 = f();
            if (f11 != null) {
                z12 = true;
            }
            z12 = false;
            if (z12) {
                aVar.m(f10);
                return;
            }
            if (z10) {
                aVar.k(f10);
            } else if (z11) {
                aVar.n(f10);
            } else {
                aVar.m(f10);
            }
        }
    }

    public final void p(List<? extends Fragment> list) {
        if (list != null) {
            if (this.f34272e == null) {
                if (list.size() > 20) {
                    throw new IllegalArgumentException("Number of root fragments cannot be greater than 20");
                }
            } else {
                throw new IllegalStateException("Root fragments and root fragment listener can not be set the same time");
            }
        }
        this.f34270c = list;
    }

    public final boolean q(Fragment fragment) {
        boolean z10;
        List<String> list = this.f34273f;
        if (list == null) {
            return false;
        }
        if (list.contains(fragment.getClass().getSimpleName())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }
}
