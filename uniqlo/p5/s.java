package p5;

import androidx.work.OverwritingInputMerger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkSpec.kt */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f27069a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public g5.s f27070b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f27071c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f27072d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public androidx.work.c f27073e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.work.c f27074f;

    /* renamed from: g, reason: collision with root package name */
    public final long f27075g;
    public final long h;

    /* renamed from: i, reason: collision with root package name */
    public final long f27076i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final g5.d f27077j;

    /* renamed from: k, reason: collision with root package name */
    public final int f27078k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final g5.a f27079l;

    /* renamed from: m, reason: collision with root package name */
    public final long f27080m;

    /* renamed from: n, reason: collision with root package name */
    public long f27081n;

    /* renamed from: o, reason: collision with root package name */
    public final long f27082o;

    /* renamed from: p, reason: collision with root package name */
    public final long f27083p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f27084q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final g5.q f27085r;

    /* renamed from: s, reason: collision with root package name */
    public final int f27086s;

    /* renamed from: t, reason: collision with root package name */
    public final int f27087t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final int f27088v;

    /* renamed from: w, reason: collision with root package name */
    public final int f27089w;

    /* compiled from: WorkSpec.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f27090a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final g5.s f27091b;

        public a(@NotNull g5.s state, @NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            this.f27090a = id2;
            this.f27091b = state;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f27090a, aVar.f27090a) && this.f27091b == aVar.f27091b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f27091b.hashCode() + (this.f27090a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "IdAndState(id=" + this.f27090a + ", state=" + this.f27091b + ')';
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue(g5.l.f("WorkSpec"), "tagWithPrefix(\"WorkSpec\")");
    }

    public s(@NotNull String id2, @NotNull g5.s state, @NotNull String workerClassName, @NotNull String inputMergerClassName, @NotNull androidx.work.c input, @NotNull androidx.work.c output, long j10, long j11, long j12, @NotNull g5.d constraints, int i10, @NotNull g5.a backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, @NotNull g5.q outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f27069a = id2;
        this.f27070b = state;
        this.f27071c = workerClassName;
        this.f27072d = inputMergerClassName;
        this.f27073e = input;
        this.f27074f = output;
        this.f27075g = j10;
        this.h = j11;
        this.f27076i = j12;
        this.f27077j = constraints;
        this.f27078k = i10;
        this.f27079l = backoffPolicy;
        this.f27080m = j13;
        this.f27081n = j14;
        this.f27082o = j15;
        this.f27083p = j16;
        this.f27084q = z10;
        this.f27085r = outOfQuotaPolicy;
        this.f27086s = i11;
        this.f27087t = i12;
        this.u = j17;
        this.f27088v = i13;
        this.f27089w = i14;
    }

    public final long a() {
        boolean z10;
        long j10;
        long scalb;
        g5.s sVar = this.f27070b;
        g5.s sVar2 = g5.s.ENQUEUED;
        boolean z11 = true;
        int i10 = this.f27078k;
        boolean z12 = false;
        if (sVar == sVar2 && i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j11 = this.f27081n;
        boolean c10 = c();
        g5.a backoffPolicy = this.f27079l;
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        long j12 = this.u;
        long j13 = Long.MAX_VALUE;
        int i11 = this.f27086s;
        if (j12 != Long.MAX_VALUE && c10) {
            if (i11 != 0) {
                long j14 = j11 + 900000;
                if (j12 < j14) {
                    return j14;
                }
                return j12;
            }
            return j12;
        }
        if (z10) {
            if (backoffPolicy == g5.a.LINEAR) {
                z12 = true;
            }
            long j15 = this.f27080m;
            if (z12) {
                scalb = i10 * j15;
            } else {
                scalb = Math.scalb((float) j15, i10 - 1);
            }
            if (scalb > 18000000) {
                scalb = 18000000;
            }
            j13 = j11 + scalb;
        } else {
            long j16 = this.f27075g;
            if (c10) {
                long j17 = this.h;
                if (i11 == 0) {
                    j10 = j11 + j16;
                } else {
                    j10 = j11 + j17;
                }
                j13 = j10;
                long j18 = this.f27076i;
                if (j18 == j17) {
                    z11 = false;
                }
                if (z11 && i11 == 0) {
                    j13 += j17 - j18;
                }
            } else if (j11 != -1) {
                j13 = j11 + j16;
            }
        }
        return j13;
    }

    public final boolean b() {
        return !Intrinsics.a(g5.d.f14596i, this.f27077j);
    }

    public final boolean c() {
        if (this.h != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (Intrinsics.a(this.f27069a, sVar.f27069a) && this.f27070b == sVar.f27070b && Intrinsics.a(this.f27071c, sVar.f27071c) && Intrinsics.a(this.f27072d, sVar.f27072d) && Intrinsics.a(this.f27073e, sVar.f27073e) && Intrinsics.a(this.f27074f, sVar.f27074f) && this.f27075g == sVar.f27075g && this.h == sVar.h && this.f27076i == sVar.f27076i && Intrinsics.a(this.f27077j, sVar.f27077j) && this.f27078k == sVar.f27078k && this.f27079l == sVar.f27079l && this.f27080m == sVar.f27080m && this.f27081n == sVar.f27081n && this.f27082o == sVar.f27082o && this.f27083p == sVar.f27083p && this.f27084q == sVar.f27084q && this.f27085r == sVar.f27085r && this.f27086s == sVar.f27086s && this.f27087t == sVar.f27087t && this.u == sVar.u && this.f27088v == sVar.f27088v && this.f27089w == sVar.f27089w) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int b9 = a2.p.b(this.f27083p, a2.p.b(this.f27082o, a2.p.b(this.f27081n, a2.p.b(this.f27080m, (this.f27079l.hashCode() + ag.x.c(this.f27078k, (this.f27077j.hashCode() + a2.p.b(this.f27076i, a2.p.b(this.h, a2.p.b(this.f27075g, (this.f27074f.hashCode() + ((this.f27073e.hashCode() + a0.a.d(this.f27072d, a0.a.d(this.f27071c, (this.f27070b.hashCode() + (this.f27069a.hashCode() * 31)) * 31, 31), 31)) * 31)) * 31, 31), 31), 31)) * 31, 31)) * 31, 31), 31), 31), 31);
        boolean z10 = this.f27084q;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return Integer.hashCode(this.f27089w) + ag.x.c(this.f27088v, a2.p.b(this.u, ag.x.c(this.f27087t, ag.x.c(this.f27086s, (this.f27085r.hashCode() + ((b9 + i10) * 31)) * 31, 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.h(new StringBuilder("{WorkSpec: "), this.f27069a, '}');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ s(String str, g5.s sVar, String str2, String str3, androidx.work.c cVar, androidx.work.c cVar2, long j10, long j11, long j12, g5.d dVar, int i10, g5.a aVar, long j13, long j14, long j15, long j16, boolean z10, g5.q qVar, int i11, long j17, int i12, int i13, int i14) {
        this(str, r4, str2, r6, r7, r8, (i14 & 64) != 0 ? 0L : j10, (i14 & 128) != 0 ? 0L : j11, (i14 & 256) != 0 ? 0L : j12, (i14 & 512) != 0 ? g5.d.f14596i : dVar, (i14 & 1024) != 0 ? 0 : i10, (i14 & 2048) != 0 ? g5.a.EXPONENTIAL : aVar, (i14 & 4096) != 0 ? 30000L : j13, (i14 & 8192) != 0 ? -1L : j14, (i14 & 16384) != 0 ? 0L : j15, (32768 & i14) != 0 ? -1L : j16, (65536 & i14) != 0 ? false : z10, (131072 & i14) != 0 ? g5.q.RUN_AS_NON_EXPEDITED_WORK_REQUEST : qVar, (262144 & i14) != 0 ? 0 : i11, 0, (1048576 & i14) != 0 ? Long.MAX_VALUE : j17, (2097152 & i14) != 0 ? 0 : i12, (i14 & 4194304) != 0 ? -256 : i13);
        String str4;
        androidx.work.c cVar3;
        androidx.work.c cVar4;
        g5.s sVar2 = (i14 & 2) != 0 ? g5.s.ENQUEUED : sVar;
        if ((i14 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "OverwritingInputMerger::class.java.name");
            str4 = name;
        } else {
            str4 = str3;
        }
        if ((i14 & 16) != 0) {
            androidx.work.c EMPTY = androidx.work.c.f5990c;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            cVar3 = EMPTY;
        } else {
            cVar3 = cVar;
        }
        if ((i14 & 32) != 0) {
            androidx.work.c EMPTY2 = androidx.work.c.f5990c;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            cVar4 = EMPTY2;
        } else {
            cVar4 = cVar2;
        }
    }
}
