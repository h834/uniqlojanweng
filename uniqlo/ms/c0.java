package ms;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TypeIntrinsics.java */
/* loaded from: classes2.dex */
public final class c0 {
    public static List a(Object obj) {
        if ((obj instanceof ns.a) && !(obj instanceof ns.c)) {
            c(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            Intrinsics.h(c0.class.getName(), e10);
            throw e10;
        }
    }

    public static void b(int i10, Object obj) {
        int i11;
        if (obj != null) {
            boolean z10 = false;
            if (obj instanceof yr.b) {
                if (obj instanceof g) {
                    i11 = ((g) obj).getArity();
                } else if (obj instanceof Function0) {
                    i11 = 0;
                } else if (obj instanceof Function1) {
                    i11 = 1;
                } else if (obj instanceof Function2) {
                    i11 = 2;
                } else if (obj instanceof ls.n) {
                    i11 = 3;
                } else if (obj instanceof ls.o) {
                    i11 = 4;
                } else if (obj instanceof ls.p) {
                    i11 = 5;
                } else if (obj instanceof ls.q) {
                    i11 = 6;
                } else if (obj instanceof ls.r) {
                    i11 = 7;
                } else if (obj instanceof ls.s) {
                    i11 = 8;
                } else if (obj instanceof ls.t) {
                    i11 = 9;
                } else if (obj instanceof ls.a) {
                    i11 = 10;
                } else if (obj instanceof ls.b) {
                    i11 = 11;
                } else if (obj instanceof ls.c) {
                    i11 = 12;
                } else if (obj instanceof ls.d) {
                    i11 = 13;
                } else if (obj instanceof ls.e) {
                    i11 = 14;
                } else if (obj instanceof ls.f) {
                    i11 = 15;
                } else if (obj instanceof ls.g) {
                    i11 = 16;
                } else if (obj instanceof ls.h) {
                    i11 = 17;
                } else if (obj instanceof ls.i) {
                    i11 = 18;
                } else if (obj instanceof ls.j) {
                    i11 = 19;
                } else if (obj instanceof ls.k) {
                    i11 = 20;
                } else if (obj instanceof ls.l) {
                    i11 = 21;
                } else if (obj instanceof ls.m) {
                    i11 = 22;
                } else {
                    i11 = -1;
                }
                if (i11 == i10) {
                    z10 = true;
                }
            }
            if (!z10) {
                c(obj, "kotlin.jvm.functions.Function" + i10);
                throw null;
            }
        }
    }

    public static void c(Object obj, String str) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(ag.x.h(name, " cannot be cast to ", str));
        Intrinsics.h(c0.class.getName(), classCastException);
        throw classCastException;
    }
}
