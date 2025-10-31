package n9;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import k9.k;
import k9.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import v9.a;
import vt.a;
import zr.b0;
import zr.q;
import zr.t;
import zr.z;

/* compiled from: AccountData.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f24307a;

    /* compiled from: Comparisons.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t7, T t10) {
            return bs.a.a(Boolean.valueOf(((n9.a) t10).f24301c), Boolean.valueOf(((n9.a) t7).f24301c));
        }
    }

    /* compiled from: Comparisons.kt */
    /* renamed from: n9.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0325b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t7, T t10) {
            return bs.a.a(((f) t10).f24300b, ((f) t7).f24300b);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x00dd. Please report as an issue. */
    public b(@NotNull k9.c accounts, @NotNull String defaultCardId) {
        m mVar;
        boolean z10;
        boolean z11;
        String c10;
        String str;
        String str2;
        Integer num;
        Integer num2;
        v9.a aVar;
        v9.a aVar2;
        v9.a aVar3;
        String N;
        String N2;
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(defaultCardId, "defaultCardId");
        List<k> b9 = accounts.b();
        b9 = b9 == null ? b0.f39229a : b9;
        List<k9.f> a10 = accounts.a();
        a10 = a10 == null ? b0.f39229a : a10;
        List<m> c11 = accounts.c();
        if (c11 != null) {
            mVar = (m) z.v(c11);
        } else {
            mVar = null;
        }
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.a("credit card count = " + b9.size(), new Object[0]);
        c0488a.a("bank count = " + a10.size(), new Object[0]);
        c0488a.a("default card id = ".concat(defaultCardId), new Object[0]);
        ArrayList arrayList = new ArrayList();
        List<k> list = b9;
        ArrayList arrayList2 = new ArrayList(q.i(list));
        for (k kVar : list) {
            String g4 = kVar.g();
            String d5 = kVar.d();
            String b10 = kVar.b();
            if (b10 != null && (N2 = r.N(b10, new IntRange(0, 1))) != null) {
                num = Integer.valueOf(Integer.parseInt(N2));
            } else {
                num = null;
            }
            String b11 = kVar.b();
            if (b11 != null && (N = r.N(b11, new IntRange(2, 3))) != null) {
                num2 = Integer.valueOf(Integer.parseInt(N));
            } else {
                num2 = null;
            }
            a.C0477a c0477a = v9.a.Companion;
            String a11 = kVar.a();
            c0477a.getClass();
            if (a11 != null) {
                switch (a11.hashCode()) {
                    case 2454:
                        if (a11.equals("MC")) {
                            aVar3 = v9.a.MC;
                            aVar2 = aVar3;
                            break;
                        }
                        break;
                    case 73257:
                        if (a11.equals("JCB")) {
                            aVar3 = v9.a.JCB;
                            aVar2 = aVar3;
                            break;
                        }
                        break;
                    case 2012639:
                        if (a11.equals("AMEX")) {
                            aVar3 = v9.a.AMEX;
                            aVar2 = aVar3;
                            break;
                        }
                        break;
                    case 2634817:
                        if (a11.equals("VISA")) {
                            aVar3 = v9.a.VISA;
                            aVar2 = aVar3;
                            break;
                        }
                        break;
                    case 2016591933:
                        if (a11.equals("DINERS")) {
                            aVar3 = v9.a.DINERS;
                            aVar2 = aVar3;
                            break;
                        }
                        break;
                }
                arrayList2.add(new f(num2, num, kVar.c(), g4, kVar.f(), kVar.e(), aVar2, d5, kVar.h(), 160));
            }
            v9.a[] values = v9.a.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    aVar = values[i10];
                    if (!Intrinsics.a(aVar.getDisplayName(), a11)) {
                        i10++;
                    }
                } else {
                    aVar = null;
                }
            }
            if (aVar == null) {
                aVar3 = v9.a.UNKNOWN;
                aVar2 = aVar3;
                arrayList2.add(new f(num2, num, kVar.c(), g4, kVar.f(), kVar.e(), aVar2, d5, kVar.h(), 160));
            } else {
                aVar2 = aVar;
                arrayList2.add(new f(num2, num, kVar.c(), g4, kVar.f(), kVar.e(), aVar2, d5, kVar.h(), 160));
            }
        }
        arrayList.addAll(z.G(new C0325b(), arrayList2));
        List<k9.f> list2 = a10;
        ArrayList arrayList3 = new ArrayList(q.i(list2));
        for (k9.f fVar : list2) {
            String c12 = fVar.c();
            if (c12 != null && c12.length() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11 && Intrinsics.a(fVar.b(), "9999")) {
                c10 = "テスト銀行";
            } else {
                c10 = fVar.c();
            }
            String str3 = c10;
            String e10 = fVar.e();
            String a12 = fVar.a();
            String f10 = fVar.f();
            if (f10 == null) {
                str = "";
            } else {
                str = f10;
            }
            String d10 = fVar.d();
            if (d10 == null) {
                str2 = "";
            } else {
                str2 = d10;
            }
            arrayList3.add(new e(a12, str3, e10, str, str2, v9.a.BANK));
        }
        arrayList.addAll(arrayList3);
        if (mVar != null) {
            arrayList.add(new g(mVar.b(), mVar.a(), mVar.c(), 1));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n9.a aVar4 = (n9.a) it.next();
            aVar4.f24301c = Intrinsics.a(aVar4.f24303e, defaultCardId);
        }
        if (arrayList.size() > 1) {
            t.k(arrayList, new a());
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((n9.a) it2.next()).f24301c) {
                    z10 = true;
                    if (!z10 && (!arrayList.isEmpty())) {
                        ((n9.a) arrayList.get(0)).f24301c = true;
                    }
                    this.f24307a = arrayList;
                }
            }
        }
        z10 = false;
        if (!z10) {
            ((n9.a) arrayList.get(0)).f24301c = true;
        }
        this.f24307a = arrayList;
    }

    public final ArrayList a() {
        ArrayList arrayList = this.f24307a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof e) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final ArrayList b() {
        ArrayList arrayList = this.f24307a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof f) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final n9.a c() {
        Object obj;
        Iterator it = this.f24307a.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((n9.a) obj).f24301c) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (n9.a) obj;
    }
}
