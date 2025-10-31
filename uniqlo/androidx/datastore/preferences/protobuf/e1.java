package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.s;
import androidx.datastore.preferences.protobuf.y;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* compiled from: SchemaUtil.java */
/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class<?> f3098a;

    /* renamed from: b, reason: collision with root package name */
    public static final i1<?, ?> f3099b;

    /* renamed from: c, reason: collision with root package name */
    public static final i1<?, ?> f3100c;

    /* renamed from: d, reason: collision with root package name */
    public static final k1 f3101d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f3098a = cls;
        f3099b = A(false);
        f3100c = A(true);
        f3101d = new k1();
    }

    public static i1<?, ?> A(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (i1) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static <T, FT extends s.b<FT>> void B(p<FT> pVar, T t7, T t10) {
        g1<FT, Object> g1Var;
        s<FT> c10 = pVar.c(t10);
        if (!c10.h()) {
            s<FT> d5 = pVar.d(t7);
            d5.getClass();
            int i10 = 0;
            while (true) {
                g1Var = c10.f3219a;
                if (i10 >= g1Var.f()) {
                    break;
                }
                d5.l(g1Var.e(i10));
                i10++;
            }
            Iterator<Map.Entry<FT, Object>> it = g1Var.g().iterator();
            while (it.hasNext()) {
                d5.l(it.next());
            }
        }
    }

    public static boolean C(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static <UT, UB> UB D(int i10, int i11, UB ub2, i1<UT, UB> i1Var) {
        if (ub2 == null) {
            ub2 = (UB) i1Var.m();
        }
        i1Var.e(ub2, i10, i11);
        return ub2;
    }

    public static void E(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Boolean) list.get(i13)).booleanValue();
                    Logger logger = CodedOutputStream.f3067c;
                    i12++;
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.C0(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.D0(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
        }
    }

    public static void F(int i10, List list, k kVar) {
        if (list != null && !list.isEmpty()) {
            kVar.getClass();
            for (int i11 = 0; i11 < list.size(); i11++) {
                kVar.f3174a.F0(i10, (h) list.get(i11));
            }
        }
    }

    public static void G(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Double) list.get(i13)).doubleValue();
                    Logger logger = CodedOutputStream.f3067c;
                    i12 += 8;
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.K0(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                double doubleValue = ((Double) list.get(i11)).doubleValue();
                codedOutputStream.getClass();
                codedOutputStream.J0(i10, Double.doubleToRawLongBits(doubleValue));
                i11++;
            }
        }
    }

    public static void H(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += CodedOutputStream.n0(((Integer) list.get(i13)).intValue());
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.M0(((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.L0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
    }

    public static void I(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Integer) list.get(i13)).intValue();
                    Logger logger = CodedOutputStream.f3067c;
                    i12 += 4;
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.I0(((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.H0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
    }

    public static void J(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Long) list.get(i13)).longValue();
                    Logger logger = CodedOutputStream.f3067c;
                    i12 += 8;
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.K0(((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.J0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
        }
    }

    public static void K(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Float) list.get(i13)).floatValue();
                    Logger logger = CodedOutputStream.f3067c;
                    i12 += 4;
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.I0(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                float floatValue = ((Float) list.get(i11)).floatValue();
                codedOutputStream.getClass();
                codedOutputStream.H0(i10, Float.floatToRawIntBits(floatValue));
                i11++;
            }
        }
    }

    public static void L(int i10, List list, k kVar, d1 d1Var) {
        if (list != null && !list.isEmpty()) {
            kVar.getClass();
            for (int i11 = 0; i11 < list.size(); i11++) {
                kVar.h(i10, d1Var, list.get(i11));
            }
        }
    }

    public static void M(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += CodedOutputStream.n0(((Integer) list.get(i13)).intValue());
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.M0(((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.L0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
    }

    public static void N(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += CodedOutputStream.A0(((Long) list.get(i13)).longValue());
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.X0(((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.W0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
        }
    }

    public static void O(int i10, List list, k kVar, d1 d1Var) {
        if (list != null && !list.isEmpty()) {
            kVar.getClass();
            for (int i11 = 0; i11 < list.size(); i11++) {
                kVar.k(i10, d1Var, list.get(i11));
            }
        }
    }

    public static void P(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Integer) list.get(i13)).intValue();
                    Logger logger = CodedOutputStream.f3067c;
                    i12 += 4;
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.I0(((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.H0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
    }

    public static void Q(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Long) list.get(i13)).longValue();
                    Logger logger = CodedOutputStream.f3067c;
                    i12 += 8;
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.K0(((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.J0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
        }
    }

    public static void R(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    int intValue = ((Integer) list.get(i13)).intValue();
                    i12 += CodedOutputStream.y0((intValue >> 31) ^ (intValue << 1));
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    int intValue2 = ((Integer) list.get(i11)).intValue();
                    codedOutputStream.V0((intValue2 >> 31) ^ (intValue2 << 1));
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                int intValue3 = ((Integer) list.get(i11)).intValue();
                codedOutputStream.U0(i10, (intValue3 >> 31) ^ (intValue3 << 1));
                i11++;
            }
        }
    }

    public static void S(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    long longValue = ((Long) list.get(i13)).longValue();
                    i12 += CodedOutputStream.A0((longValue >> 63) ^ (longValue << 1));
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    long longValue2 = ((Long) list.get(i11)).longValue();
                    codedOutputStream.X0((longValue2 >> 63) ^ (longValue2 << 1));
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                long longValue3 = ((Long) list.get(i11)).longValue();
                codedOutputStream.W0(i10, (longValue3 >> 63) ^ (longValue3 << 1));
                i11++;
            }
        }
    }

    public static void T(int i10, List list, k kVar) {
        if (list != null && !list.isEmpty()) {
            kVar.getClass();
            boolean z10 = list instanceof d0;
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                d0 d0Var = (d0) list;
                while (i11 < list.size()) {
                    Object f10 = d0Var.f(i11);
                    if (f10 instanceof String) {
                        codedOutputStream.R0(i10, (String) f10);
                    } else {
                        codedOutputStream.F0(i10, (h) f10);
                    }
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.R0(i10, (String) list.get(i11));
                i11++;
            }
        }
    }

    public static void U(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += CodedOutputStream.y0(((Integer) list.get(i13)).intValue());
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.V0(((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.U0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
    }

    public static void V(int i10, List list, k kVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = kVar.f3174a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    i12 += CodedOutputStream.A0(((Long) list.get(i13)).longValue());
                }
                codedOutputStream.V0(i12);
                while (i11 < list.size()) {
                    codedOutputStream.X0(((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            while (i11 < list.size()) {
                codedOutputStream.W0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
        }
    }

    public static int a(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.e0(i10) * size;
    }

    public static int b(List<?> list) {
        return list.size();
    }

    public static int c(int i10, List<h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w02 = CodedOutputStream.w0(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int size2 = list.get(i11).size();
            w02 += CodedOutputStream.y0(size2) + size2;
        }
        return w02;
    }

    public static int d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.w0(i10) * size) + e(list);
    }

    public static int e(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x) {
            x xVar = (x) list;
            i10 = 0;
            while (i11 < size) {
                xVar.i(i11);
                i10 += CodedOutputStream.n0(xVar.f3239b[i11]);
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.n0(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.i0(i10) * size;
    }

    public static int g(List<?> list) {
        return list.size() * 4;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.j0(i10) * size;
    }

    public static int i(List<?> list) {
        return list.size() * 8;
    }

    public static int j(int i10, List<o0> list, d1 d1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += CodedOutputStream.l0(i10, list.get(i12), d1Var);
        }
        return i11;
    }

    public static int k(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.w0(i10) * size) + l(list);
    }

    public static int l(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x) {
            x xVar = (x) list;
            i10 = 0;
            while (i11 < size) {
                xVar.i(i11);
                i10 += CodedOutputStream.n0(xVar.f3239b[i11]);
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.n0(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int m(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (CodedOutputStream.w0(i10) * list.size()) + n(list);
    }

    public static int n(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f0) {
            f0 f0Var = (f0) list;
            i10 = 0;
            while (i11 < size) {
                f0Var.i(i11);
                i10 += CodedOutputStream.A0(f0Var.f3103b[i11]);
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.A0(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static int o(int i10, d1 d1Var, Object obj) {
        if (obj instanceof b0) {
            return CodedOutputStream.p0((b0) obj) + CodedOutputStream.w0(i10);
        }
        int w02 = CodedOutputStream.w0(i10);
        int h = ((a) ((o0) obj)).h(d1Var);
        return CodedOutputStream.y0(h) + h + w02;
    }

    public static int p(int i10, List<?> list, d1 d1Var) {
        int y02;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w02 = CodedOutputStream.w0(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof b0) {
                y02 = CodedOutputStream.p0((b0) obj);
            } else {
                int h = ((a) ((o0) obj)).h(d1Var);
                y02 = h + CodedOutputStream.y0(h);
            }
            w02 += y02;
        }
        return w02;
    }

    public static int q(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.w0(i10) * size) + r(list);
    }

    public static int r(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x) {
            x xVar = (x) list;
            i10 = 0;
            while (i11 < size) {
                xVar.i(i11);
                int i12 = xVar.f3239b[i11];
                i10 += CodedOutputStream.y0((i12 >> 31) ^ (i12 << 1));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                int intValue = list.get(i11).intValue();
                i10 += CodedOutputStream.y0((intValue >> 31) ^ (intValue << 1));
                i11++;
            }
        }
        return i10;
    }

    public static int s(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.w0(i10) * size) + t(list);
    }

    public static int t(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f0) {
            f0 f0Var = (f0) list;
            i10 = 0;
            while (i11 < size) {
                f0Var.i(i11);
                long j10 = f0Var.f3103b[i11];
                i10 += CodedOutputStream.A0((j10 >> 63) ^ (j10 << 1));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                long longValue = list.get(i11).longValue();
                i10 += CodedOutputStream.A0((longValue >> 63) ^ (longValue << 1));
                i11++;
            }
        }
        return i10;
    }

    public static int u(int i10, List<?> list) {
        int v02;
        int v03;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int w02 = CodedOutputStream.w0(i10) * size;
        if (list instanceof d0) {
            d0 d0Var = (d0) list;
            while (i11 < size) {
                Object f10 = d0Var.f(i11);
                if (f10 instanceof h) {
                    int size2 = ((h) f10).size();
                    v03 = CodedOutputStream.y0(size2) + size2;
                } else {
                    v03 = CodedOutputStream.v0((String) f10);
                }
                w02 += v03;
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof h) {
                    int size3 = ((h) obj).size();
                    v02 = CodedOutputStream.y0(size3) + size3;
                } else {
                    v02 = CodedOutputStream.v0((String) obj);
                }
                w02 += v02;
                i11++;
            }
        }
        return w02;
    }

    public static int v(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.w0(i10) * size) + w(list);
    }

    public static int w(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x) {
            x xVar = (x) list;
            i10 = 0;
            while (i11 < size) {
                xVar.i(i11);
                i10 += CodedOutputStream.y0(xVar.f3239b[i11]);
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.y0(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int x(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.w0(i10) * size) + y(list);
    }

    public static int y(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f0) {
            f0 f0Var = (f0) list;
            i10 = 0;
            while (i11 < size) {
                f0Var.i(i11);
                i10 += CodedOutputStream.A0(f0Var.f3103b[i11]);
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.A0(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static <UT, UB> UB z(int i10, List<Integer> list, y.b bVar, UB ub2, i1<UT, UB> i1Var) {
        if (bVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (bVar.a()) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = (UB) D(i10, intValue, ub2, i1Var);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!bVar.a()) {
                    ub2 = (UB) D(i10, intValue2, ub2, i1Var);
                    it.remove();
                }
            }
        }
        return ub2;
    }
}
