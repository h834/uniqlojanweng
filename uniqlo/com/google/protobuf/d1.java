package com.google.protobuf;

import com.google.protobuf.q;
import com.google.protobuf.w;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* compiled from: SchemaUtil.java */
/* loaded from: classes2.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class<?> f10343a;

    /* renamed from: b, reason: collision with root package name */
    public static final h1<?, ?> f10344b;

    /* renamed from: c, reason: collision with root package name */
    public static final j1 f10345c;

    static {
        Class<?> cls;
        Class<?> cls2;
        h1<?, ?> h1Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f10343a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                h1Var = (h1) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f10344b = h1Var;
        f10345c = new j1();
    }

    public static <T, FT extends q.b<FT>> void A(n<FT> nVar, T t7, T t10) {
        f1<FT, Object> f1Var;
        q<FT> c10 = nVar.c(t10);
        if (!c10.h()) {
            q<FT> d5 = nVar.d(t7);
            d5.getClass();
            int i10 = 0;
            while (true) {
                f1Var = c10.f10450a;
                if (i10 >= f1Var.f()) {
                    break;
                }
                d5.m(f1Var.e(i10));
                i10++;
            }
            Iterator<Map.Entry<FT, Object>> it = f1Var.g().iterator();
            while (it.hasNext()) {
                d5.m(it.next());
            }
        }
    }

    public static boolean B(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static <UT, UB> UB C(Object obj, int i10, int i11, UB ub2, h1<UT, UB> h1Var) {
        if (ub2 == null) {
            ub2 = (UB) h1Var.f(obj);
        }
        h1Var.e(ub2, i10, i11);
        return ub2;
    }

    public static void D(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Boolean) list.get(i13)).booleanValue();
                    Logger logger = CodedOutputStream.f10316c;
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

    public static void E(int i10, List list, j jVar) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            for (int i11 = 0; i11 < list.size(); i11++) {
                jVar.f10422a.F0(i10, (g) list.get(i11));
            }
        }
    }

    public static void F(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Double) list.get(i13)).doubleValue();
                    Logger logger = CodedOutputStream.f10316c;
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

    public static void G(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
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

    public static void H(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Integer) list.get(i13)).intValue();
                    Logger logger = CodedOutputStream.f10316c;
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

    public static void I(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Long) list.get(i13)).longValue();
                    Logger logger = CodedOutputStream.f10316c;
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

    public static void J(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Float) list.get(i13)).floatValue();
                    Logger logger = CodedOutputStream.f10316c;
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

    public static void K(int i10, List list, j jVar, c1 c1Var) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            for (int i11 = 0; i11 < list.size(); i11++) {
                jVar.h(i10, c1Var, list.get(i11));
            }
        }
    }

    public static void L(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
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

    public static void M(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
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

    public static void N(int i10, List list, j jVar, c1 c1Var) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            for (int i11 = 0; i11 < list.size(); i11++) {
                jVar.k(i10, c1Var, list.get(i11));
            }
        }
    }

    public static void O(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Integer) list.get(i13)).intValue();
                    Logger logger = CodedOutputStream.f10316c;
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

    public static void P(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                codedOutputStream.T0(i10, 2);
                int i12 = 0;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ((Long) list.get(i13)).longValue();
                    Logger logger = CodedOutputStream.f10316c;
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

    public static void Q(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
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

    public static void R(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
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

    public static void S(int i10, List list, j jVar) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            boolean z10 = list instanceof c0;
            CodedOutputStream codedOutputStream = jVar.f10422a;
            int i11 = 0;
            if (z10) {
                c0 c0Var = (c0) list;
                while (i11 < list.size()) {
                    Object f10 = c0Var.f(i11);
                    if (f10 instanceof String) {
                        codedOutputStream.R0(i10, (String) f10);
                    } else {
                        codedOutputStream.F0(i10, (g) f10);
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

    public static void T(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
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

    public static void U(int i10, List list, j jVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            CodedOutputStream codedOutputStream = jVar.f10422a;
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

    public static int c(int i10, List<g> list) {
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
        if (list instanceof v) {
            v vVar = (v) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.n0(vVar.j(i11));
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

    public static int j(int i10, List<n0> list, c1 c1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += CodedOutputStream.l0(i10, list.get(i12), c1Var);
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
        if (list instanceof v) {
            v vVar = (v) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.n0(vVar.j(i11));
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
        if (list instanceof e0) {
            e0 e0Var = (e0) list;
            i10 = 0;
            while (i11 < size) {
                e0Var.i(i11);
                i10 += CodedOutputStream.A0(e0Var.f10348b[i11]);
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

    public static int o(int i10, c1 c1Var, Object obj) {
        if (obj instanceof a0) {
            return CodedOutputStream.p0((a0) obj) + CodedOutputStream.w0(i10);
        }
        int w02 = CodedOutputStream.w0(i10);
        int q10 = ((a) ((n0) obj)).q(c1Var);
        return CodedOutputStream.y0(q10) + q10 + w02;
    }

    public static int p(int i10, List<?> list, c1 c1Var) {
        int y02;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w02 = CodedOutputStream.w0(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof a0) {
                y02 = CodedOutputStream.p0((a0) obj);
            } else {
                int q10 = ((a) ((n0) obj)).q(c1Var);
                y02 = q10 + CodedOutputStream.y0(q10);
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
        if (list instanceof v) {
            v vVar = (v) list;
            i10 = 0;
            while (i11 < size) {
                int j10 = vVar.j(i11);
                i10 += CodedOutputStream.y0((j10 >> 31) ^ (j10 << 1));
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
        if (list instanceof e0) {
            e0 e0Var = (e0) list;
            i10 = 0;
            while (i11 < size) {
                e0Var.i(i11);
                long j10 = e0Var.f10348b[i11];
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
        if (list instanceof c0) {
            c0 c0Var = (c0) list;
            while (i11 < size) {
                Object f10 = c0Var.f(i11);
                if (f10 instanceof g) {
                    int size2 = ((g) f10).size();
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
                if (obj instanceof g) {
                    int size3 = ((g) obj).size();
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
        if (list instanceof v) {
            v vVar = (v) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.y0(vVar.j(i11));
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
        if (list instanceof e0) {
            e0 e0Var = (e0) list;
            i10 = 0;
            while (i11 < size) {
                e0Var.i(i11);
                i10 += CodedOutputStream.A0(e0Var.f10348b[i11]);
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

    public static <UT, UB> UB z(Object obj, int i10, List<Integer> list, w.c cVar, UB ub2, h1<UT, UB> h1Var) {
        if (cVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (cVar.a(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = (UB) C(obj, i10, intValue, ub2, h1Var);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!cVar.a(intValue2)) {
                    ub2 = (UB) C(obj, i10, intValue2, ub2, h1Var);
                    it.remove();
                }
            }
        }
        return ub2;
    }
}
