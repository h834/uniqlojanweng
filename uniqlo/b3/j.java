package b3;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import xd.n0;
import xd.t;

/* compiled from: DefaultExtractorsFactory.java */
/* loaded from: classes.dex */
public final class j implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f6513b = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};

    /* renamed from: c, reason: collision with root package name */
    public static final a f6514c = new a(new a2.j(9));

    /* renamed from: d, reason: collision with root package name */
    public static final a f6515d = new a(new a2.k(8));

    /* renamed from: a, reason: collision with root package name */
    public final n0 f6516a;

    /* compiled from: DefaultExtractorsFactory.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final InterfaceC0072a f6517a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f6518b = new AtomicBoolean(false);

        /* compiled from: DefaultExtractorsFactory.java */
        /* renamed from: b3.j$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public interface InterfaceC0072a {
            Constructor<? extends n> b();
        }

        public a(InterfaceC0072a interfaceC0072a) {
            this.f6517a = interfaceC0072a;
        }

        public final n a(Object... objArr) {
            Constructor<? extends n> b9;
            synchronized (this.f6518b) {
                if (!this.f6518b.get()) {
                    try {
                        b9 = this.f6517a.b();
                    } catch (ClassNotFoundException unused) {
                        this.f6518b.set(true);
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating extension", e10);
                    }
                }
                b9 = null;
            }
            if (b9 == null) {
                return null;
            }
            try {
                return b9.newInstance(objArr);
            } catch (Exception e11) {
                throw new IllegalStateException("Unexpected error creating extractor", e11);
            }
        }
    }

    public j() {
        t.b bVar = xd.t.f35504b;
        this.f6516a = n0.f35468e;
    }

    @Override // b3.q
    public final synchronized n[] a() {
        return b(Uri.EMPTY, new HashMap());
    }

    @Override // b3.q
    public final synchronized n[] b(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr = f6513b;
        arrayList = new ArrayList(16);
        int Q = aj.t.Q(map);
        if (Q != -1) {
            c(Q, arrayList);
        }
        int R = aj.t.R(uri);
        if (R != -1 && R != Q) {
            c(R, arrayList);
        }
        for (int i10 = 0; i10 < 16; i10++) {
            int i11 = iArr[i10];
            if (i11 != Q && i11 != R) {
                c(i11, arrayList);
            }
        }
        return (n[]) arrayList.toArray(new n[arrayList.size()]);
    }

    public final void c(int i10, ArrayList arrayList) {
        switch (i10) {
            case 0:
                arrayList.add(new d4.a());
                return;
            case 1:
                arrayList.add(new d4.c());
                return;
            case 2:
                arrayList.add(new d4.e(0));
                return;
            case 3:
                arrayList.add(new c3.a());
                return;
            case 4:
                n a10 = f6514c.a(0);
                if (a10 != null) {
                    arrayList.add(a10);
                    return;
                } else {
                    arrayList.add(new e3.c());
                    return;
                }
            case 5:
                arrayList.add(new f3.b());
                return;
            case 6:
                arrayList.add(new q3.d(0));
                return;
            case 7:
                arrayList.add(new r3.d(0));
                return;
            case 8:
                arrayList.add(new s3.e());
                arrayList.add(new s3.g(0));
                return;
            case 9:
                arrayList.add(new t3.c());
                return;
            case 10:
                arrayList.add(new d4.w());
                return;
            case 11:
                arrayList.add(new d4.c0(1, new d2.v(0L), new d4.g(0, this.f6516a)));
                return;
            case 12:
                arrayList.add(new e4.a());
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new g3.a());
                return;
            case 15:
                n a11 = f6515d.a(new Object[0]);
                if (a11 != null) {
                    arrayList.add(a11);
                    return;
                }
                return;
            case 16:
                arrayList.add(new d3.b());
                return;
        }
    }
}
