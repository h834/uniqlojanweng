package io.grpc;

import aj.t;
import io.grpc.a;
import io.grpc.c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import mp.l0;
import mp.o0;
import tp.i;
import wd.h;

/* compiled from: LoadBalancer.java */
/* loaded from: classes2.dex */
public abstract class h {

    /* renamed from: b, reason: collision with root package name */
    public static final a.b<Map<String, ?>> f17214b = new a.b<>("internal:health-checking-config");

    /* renamed from: c, reason: collision with root package name */
    public static final b.C0243b<k> f17215c = new b.C0243b<>();

    /* renamed from: d, reason: collision with root package name */
    public static final a.b<Boolean> f17216d = new a.b<>("internal:has-health-check-producer-listener");

    /* renamed from: e, reason: collision with root package name */
    public static final a.b<Boolean> f17217e = new a.b<>("io.grpc.IS_PETIOLE_POLICY");

    /* renamed from: a, reason: collision with root package name */
    public int f17218a;

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public class a extends j {
        @Override // io.grpc.h.j
        public final f a(g gVar) {
            return f.f17227e;
        }

        public final String toString() {
            return "EMPTY_PICKER";
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final List<io.grpc.d> f17219a;

        /* renamed from: b, reason: collision with root package name */
        public final io.grpc.a f17220b;

        /* renamed from: c, reason: collision with root package name */
        public final Object[][] f17221c;

        /* compiled from: LoadBalancer.java */
        /* loaded from: classes2.dex */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            public List<io.grpc.d> f17222a;

            /* renamed from: b, reason: collision with root package name */
            public io.grpc.a f17223b = io.grpc.a.f17174b;

            /* renamed from: c, reason: collision with root package name */
            public Object[][] f17224c = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

            public final void a(k kVar) {
                C0243b<k> c0243b = h.f17215c;
                int i10 = 0;
                while (true) {
                    Object[][] objArr = this.f17224c;
                    if (i10 < objArr.length) {
                        if (c0243b.equals(objArr[i10][0])) {
                            break;
                        } else {
                            i10++;
                        }
                    } else {
                        i10 = -1;
                        break;
                    }
                }
                if (i10 == -1) {
                    Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.f17224c.length + 1, 2);
                    Object[][] objArr3 = this.f17224c;
                    System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
                    this.f17224c = objArr2;
                    i10 = objArr2.length - 1;
                }
                Object[][] objArr4 = this.f17224c;
                Object[] objArr5 = new Object[2];
                objArr5[0] = c0243b;
                objArr5[1] = kVar;
                objArr4[i10] = objArr5;
            }

            public final void b(List list) {
                t.n("addrs is empty", !list.isEmpty());
                this.f17222a = Collections.unmodifiableList(new ArrayList(list));
            }
        }

        /* compiled from: LoadBalancer.java */
        /* renamed from: io.grpc.h$b$b, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0243b<T> {

            /* renamed from: a, reason: collision with root package name */
            public final String f17225a = "internal:health-check-consumer-listener";

            public final String toString() {
                return this.f17225a;
            }
        }

        public b(List list, io.grpc.a aVar, Object[][] objArr) {
            t.t(list, "addresses are not set");
            this.f17219a = list;
            t.t(aVar, "attrs");
            this.f17220b = aVar;
            t.t(objArr, "customOptions");
            this.f17221c = objArr;
        }

        public final Object a() {
            C0243b<k> c0243b = h.f17215c;
            int i10 = 0;
            while (true) {
                Object[][] objArr = this.f17221c;
                if (i10 < objArr.length) {
                    if (c0243b.equals(objArr[i10][0])) {
                        return objArr[i10][1];
                    }
                    i10++;
                } else {
                    return null;
                }
            }
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f17219a, "addrs");
            c10.b(this.f17220b, "attrs");
            c10.b(Arrays.deepToString(this.f17221c), "customOptions");
            return c10.toString();
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static abstract class c {
        public abstract h a(e eVar);
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class d extends j {

        /* renamed from: a, reason: collision with root package name */
        public final f f17226a;

        public d(f fVar) {
            t.t(fVar, "result");
            this.f17226a = fVar;
        }

        @Override // io.grpc.h.j
        public final f a(g gVar) {
            return this.f17226a;
        }

        public final String toString() {
            return "FixedResultPicker(" + this.f17226a + ")";
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static abstract class e {
        public abstract i a(b bVar);

        public abstract mp.c b();

        public abstract ScheduledExecutorService c();

        public abstract o0 d();

        public abstract void e();

        public abstract void f(mp.l lVar, j jVar);
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class f {

        /* renamed from: e, reason: collision with root package name */
        public static final f f17227e = new f(null, null, l0.f23500e, false);

        /* renamed from: a, reason: collision with root package name */
        public final i f17228a;

        /* renamed from: b, reason: collision with root package name */
        public final c.a f17229b;

        /* renamed from: c, reason: collision with root package name */
        public final l0 f17230c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f17231d;

        public f(i iVar, i.g.a aVar, l0 l0Var, boolean z10) {
            this.f17228a = iVar;
            this.f17229b = aVar;
            t.t(l0Var, "status");
            this.f17230c = l0Var;
            this.f17231d = z10;
        }

        public static f a(l0 l0Var) {
            t.n("error status shouldn't be OK", !l0Var.f());
            return new f(null, null, l0Var, false);
        }

        public static f b(i iVar, i.g.a aVar) {
            t.t(iVar, "subchannel");
            return new f(iVar, aVar, l0.f23500e, false);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (!a7.g.I(this.f17228a, fVar.f17228a) || !a7.g.I(this.f17230c, fVar.f17230c) || !a7.g.I(this.f17229b, fVar.f17229b) || this.f17231d != fVar.f17231d) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f17228a, this.f17230c, this.f17229b, Boolean.valueOf(this.f17231d)});
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f17228a, "subchannel");
            c10.b(this.f17229b, "streamTracerFactory");
            c10.b(this.f17230c, "status");
            c10.c("drop", this.f17231d);
            return c10.toString();
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static abstract class g {
    }

    /* compiled from: LoadBalancer.java */
    /* renamed from: io.grpc.h$h, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0244h {

        /* renamed from: a, reason: collision with root package name */
        public final List<io.grpc.d> f17232a;

        /* renamed from: b, reason: collision with root package name */
        public final io.grpc.a f17233b;

        /* renamed from: c, reason: collision with root package name */
        public final Object f17234c;

        public C0244h() {
            throw null;
        }

        public C0244h(List list, io.grpc.a aVar, Object obj) {
            t.t(list, "addresses");
            this.f17232a = Collections.unmodifiableList(new ArrayList(list));
            t.t(aVar, "attributes");
            this.f17233b = aVar;
            this.f17234c = obj;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof C0244h)) {
                return false;
            }
            C0244h c0244h = (C0244h) obj;
            if (!a7.g.I(this.f17232a, c0244h.f17232a) || !a7.g.I(this.f17233b, c0244h.f17233b) || !a7.g.I(this.f17234c, c0244h.f17234c)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f17232a, this.f17233b, this.f17234c});
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f17232a, "addresses");
            c10.b(this.f17233b, "attributes");
            c10.b(this.f17234c, "loadBalancingPolicyConfig");
            return c10.toString();
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static abstract class i {
        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            if (r0.size() == 1) goto L8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final io.grpc.d a() {
            boolean z10;
            List<io.grpc.d> b9 = b();
            if (b9 != null) {
                z10 = true;
            }
            z10 = false;
            t.B(b9, "%s does not have exactly one group", z10);
            return b9.get(0);
        }

        public abstract List<io.grpc.d> b();

        public abstract io.grpc.a c();

        public abstract mp.c d();

        public abstract Object e();

        public abstract void f();

        public abstract void g();

        public abstract void h(k kVar);

        public abstract void i(List<io.grpc.d> list);
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public static abstract class j {
        public abstract f a(g gVar);
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes2.dex */
    public interface k {
        void a(mp.m mVar);
    }

    static {
        new a();
    }

    public l0 a(C0244h c0244h) {
        List<io.grpc.d> list = c0244h.f17232a;
        if (list.isEmpty() && !b()) {
            l0 h = l0.f23508n.h("NameResolver returned no usable address. addrs=" + list + ", attrs=" + c0244h.f17233b);
            c(h);
            return h;
        }
        int i10 = this.f17218a;
        this.f17218a = i10 + 1;
        if (i10 == 0) {
            d(c0244h);
        }
        this.f17218a = 0;
        return l0.f23500e;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(l0 l0Var);

    public void d(C0244h c0244h) {
        int i10 = this.f17218a;
        this.f17218a = i10 + 1;
        if (i10 == 0) {
            a(c0244h);
        }
        this.f17218a = 0;
    }

    public abstract void f();

    public void e() {
    }
}
