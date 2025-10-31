package p5;

import android.database.Cursor;
import android.os.Build;
import com.facebook.stetho.server.http.HttpStatus;
import g5.d;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p5.s;
import p5.z;

/* compiled from: WorkSpecDao_Impl.java */
/* loaded from: classes.dex */
public final class u implements t {

    /* renamed from: a, reason: collision with root package name */
    public final n4.o f27092a;

    /* renamed from: b, reason: collision with root package name */
    public final i f27093b;

    /* renamed from: c, reason: collision with root package name */
    public final k f27094c;

    /* renamed from: d, reason: collision with root package name */
    public final l f27095d;

    /* renamed from: e, reason: collision with root package name */
    public final m f27096e;

    /* renamed from: f, reason: collision with root package name */
    public final n f27097f;

    /* renamed from: g, reason: collision with root package name */
    public final o f27098g;
    public final p h;

    /* renamed from: i, reason: collision with root package name */
    public final q f27099i;

    /* renamed from: j, reason: collision with root package name */
    public final a f27100j;

    /* renamed from: k, reason: collision with root package name */
    public final c f27101k;

    /* renamed from: l, reason: collision with root package name */
    public final d f27102l;

    /* renamed from: m, reason: collision with root package name */
    public final e f27103m;

    /* renamed from: n, reason: collision with root package name */
    public final h f27104n;

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends n4.s {
        public a(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class b extends n4.s {
        public b(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class c extends n4.s {
        public c(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class d extends n4.s {
        public d(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class e extends n4.s {
        public e(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class f extends n4.s {
        public f(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class g extends n4.s {
        public g(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class h extends n4.s {
        public h(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class i extends n4.e<s> {
        public i(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // n4.e
        public final void e(r4.f fVar, s sVar) {
            int i10;
            int i11;
            byte[] byteArray;
            s sVar2 = sVar;
            String str = sVar2.f27069a;
            int i12 = 1;
            if (str == null) {
                fVar.f0(1);
            } else {
                fVar.o(1, str);
            }
            fVar.J(2, z.f(sVar2.f27070b));
            String str2 = sVar2.f27071c;
            if (str2 == null) {
                fVar.f0(3);
            } else {
                fVar.o(3, str2);
            }
            String str3 = sVar2.f27072d;
            if (str3 == null) {
                fVar.f0(4);
            } else {
                fVar.o(4, str3);
            }
            byte[] b9 = androidx.work.c.b(sVar2.f27073e);
            if (b9 == null) {
                fVar.f0(5);
            } else {
                fVar.V(b9, 5);
            }
            byte[] b10 = androidx.work.c.b(sVar2.f27074f);
            if (b10 == null) {
                fVar.f0(6);
            } else {
                fVar.V(b10, 6);
            }
            fVar.J(7, sVar2.f27075g);
            fVar.J(8, sVar2.h);
            fVar.J(9, sVar2.f27076i);
            fVar.J(10, sVar2.f27078k);
            g5.a backoffPolicy = sVar2.f27079l;
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            int i13 = z.a.f27110b[backoffPolicy.ordinal()];
            if (i13 != 1) {
                if (i13 == 2) {
                    i10 = 1;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i10 = 0;
            }
            fVar.J(11, i10);
            fVar.J(12, sVar2.f27080m);
            fVar.J(13, sVar2.f27081n);
            fVar.J(14, sVar2.f27082o);
            fVar.J(15, sVar2.f27083p);
            fVar.J(16, sVar2.f27084q ? 1L : 0L);
            g5.q policy = sVar2.f27085r;
            Intrinsics.checkNotNullParameter(policy, "policy");
            int i14 = z.a.f27112d[policy.ordinal()];
            if (i14 != 1) {
                if (i14 == 2) {
                    i11 = 1;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i11 = 0;
            }
            fVar.J(17, i11);
            fVar.J(18, sVar2.f27086s);
            fVar.J(19, sVar2.f27087t);
            fVar.J(20, sVar2.u);
            fVar.J(21, sVar2.f27088v);
            fVar.J(22, sVar2.f27089w);
            g5.d dVar = sVar2.f27077j;
            if (dVar != null) {
                g5.m networkType = dVar.f14597a;
                Intrinsics.checkNotNullParameter(networkType, "networkType");
                int i15 = z.a.f27111c[networkType.ordinal()];
                if (i15 != 1) {
                    if (i15 != 2) {
                        if (i15 != 3) {
                            if (i15 != 4) {
                                if (i15 != 5) {
                                    if (Build.VERSION.SDK_INT >= 30 && networkType == g5.m.TEMPORARILY_UNMETERED) {
                                        i12 = 5;
                                    } else {
                                        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
                                    }
                                } else {
                                    i12 = 4;
                                }
                            } else {
                                i12 = 3;
                            }
                        } else {
                            i12 = 2;
                        }
                    }
                } else {
                    i12 = 0;
                }
                fVar.J(23, i12);
                fVar.J(24, dVar.f14598b ? 1L : 0L);
                fVar.J(25, dVar.f14599c ? 1L : 0L);
                fVar.J(26, dVar.f14600d ? 1L : 0L);
                fVar.J(27, dVar.f14601e ? 1L : 0L);
                fVar.J(28, dVar.f14602f);
                fVar.J(29, dVar.f14603g);
                Set<d.a> triggers = dVar.h;
                Intrinsics.checkNotNullParameter(triggers, "triggers");
                if (triggers.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(triggers.size());
                            for (d.a aVar : triggers) {
                                objectOutputStream.writeUTF(aVar.f14604a.toString());
                                objectOutputStream.writeBoolean(aVar.f14605b);
                            }
                            Unit unit = Unit.f21786a;
                            aj.t.F(objectOutputStream, null);
                            aj.t.F(byteArrayOutputStream, null);
                            byteArray = byteArrayOutputStream.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                        } finally {
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            aj.t.F(byteArrayOutputStream, th2);
                            throw th3;
                        }
                    }
                }
                if (byteArray == null) {
                    fVar.f0(30);
                    return;
                } else {
                    fVar.V(byteArray, 30);
                    return;
                }
            }
            fVar.f0(23);
            fVar.f0(24);
            fVar.f0(25);
            fVar.f0(26);
            fVar.f0(27);
            fVar.f0(28);
            fVar.f0(29);
            fVar.f0(30);
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class j extends n4.d<s> {
        public j(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class k extends n4.s {
        public k(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class l extends n4.s {
        public l(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class m extends n4.s {
        public m(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class n extends n4.s {
        public n(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class o extends n4.s {
        public o(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class p extends n4.s {
        public p(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class q extends n4.s {
        public q(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public u(n4.o oVar) {
        this.f27092a = oVar;
        this.f27093b = new i(oVar);
        new j(oVar);
        this.f27094c = new k(oVar);
        this.f27095d = new l(oVar);
        this.f27096e = new m(oVar);
        this.f27097f = new n(oVar);
        this.f27098g = new o(oVar);
        this.h = new p(oVar);
        this.f27099i = new q(oVar);
        this.f27100j = new a(oVar);
        new b(oVar);
        this.f27101k = new c(oVar);
        this.f27102l = new d(oVar);
        this.f27103m = new e(oVar);
        new f(oVar);
        new g(oVar);
        this.f27104n = new h(oVar);
    }

    @Override // p5.t
    public final void a(String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        k kVar = this.f27094c;
        r4.f a10 = kVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            kVar.d(a10);
        }
    }

    @Override // p5.t
    public final void b(s sVar) {
        n4.o oVar = this.f27092a;
        oVar.b();
        oVar.c();
        try {
            this.f27093b.f(sVar);
            oVar.n();
        } finally {
            oVar.j();
        }
    }

    @Override // p5.t
    public final ArrayList c() {
        n4.q qVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        n4.q C = n4.q.C(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        C.J(1, HttpStatus.HTTP_OK);
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "id");
            int a12 = p4.a.a(a10, "state");
            int a13 = p4.a.a(a10, "worker_class_name");
            int a14 = p4.a.a(a10, "input_merger_class_name");
            int a15 = p4.a.a(a10, "input");
            int a16 = p4.a.a(a10, "output");
            int a17 = p4.a.a(a10, "initial_delay");
            int a18 = p4.a.a(a10, "interval_duration");
            int a19 = p4.a.a(a10, "flex_duration");
            int a20 = p4.a.a(a10, "run_attempt_count");
            int a21 = p4.a.a(a10, "backoff_policy");
            int a22 = p4.a.a(a10, "backoff_delay_duration");
            int a23 = p4.a.a(a10, "last_enqueue_time");
            int a24 = p4.a.a(a10, "minimum_retention_duration");
            qVar = C;
            try {
                int a25 = p4.a.a(a10, "schedule_requested_at");
                int a26 = p4.a.a(a10, "run_in_foreground");
                int a27 = p4.a.a(a10, "out_of_quota_policy");
                int a28 = p4.a.a(a10, "period_count");
                int a29 = p4.a.a(a10, "generation");
                int a30 = p4.a.a(a10, "next_schedule_time_override");
                int a31 = p4.a.a(a10, "next_schedule_time_override_generation");
                int a32 = p4.a.a(a10, "stop_reason");
                int a33 = p4.a.a(a10, "required_network_type");
                int a34 = p4.a.a(a10, "requires_charging");
                int a35 = p4.a.a(a10, "requires_device_idle");
                int a36 = p4.a.a(a10, "requires_battery_not_low");
                int a37 = p4.a.a(a10, "requires_storage_not_low");
                int a38 = p4.a.a(a10, "trigger_content_update_delay");
                int a39 = p4.a.a(a10, "trigger_max_content_delay");
                int a40 = p4.a.a(a10, "content_uri_triggers");
                int i15 = a24;
                ArrayList arrayList = new ArrayList(a10.getCount());
                while (a10.moveToNext()) {
                    byte[] bArr = null;
                    if (a10.isNull(a11)) {
                        string = null;
                    } else {
                        string = a10.getString(a11);
                    }
                    g5.s e10 = z.e(a10.getInt(a12));
                    if (a10.isNull(a13)) {
                        string2 = null;
                    } else {
                        string2 = a10.getString(a13);
                    }
                    if (a10.isNull(a14)) {
                        string3 = null;
                    } else {
                        string3 = a10.getString(a14);
                    }
                    if (a10.isNull(a15)) {
                        blob = null;
                    } else {
                        blob = a10.getBlob(a15);
                    }
                    androidx.work.c a41 = androidx.work.c.a(blob);
                    if (a10.isNull(a16)) {
                        blob2 = null;
                    } else {
                        blob2 = a10.getBlob(a16);
                    }
                    androidx.work.c a42 = androidx.work.c.a(blob2);
                    long j10 = a10.getLong(a17);
                    long j11 = a10.getLong(a18);
                    long j12 = a10.getLong(a19);
                    int i16 = a10.getInt(a20);
                    g5.a b9 = z.b(a10.getInt(a21));
                    long j13 = a10.getLong(a22);
                    long j14 = a10.getLong(a23);
                    int i17 = i15;
                    long j15 = a10.getLong(i17);
                    int i18 = a11;
                    int i19 = a25;
                    long j16 = a10.getLong(i19);
                    a25 = i19;
                    int i20 = a26;
                    if (a10.getInt(i20) != 0) {
                        a26 = i20;
                        i10 = a27;
                        z10 = true;
                    } else {
                        a26 = i20;
                        i10 = a27;
                        z10 = false;
                    }
                    g5.q d5 = z.d(a10.getInt(i10));
                    a27 = i10;
                    int i21 = a28;
                    int i22 = a10.getInt(i21);
                    a28 = i21;
                    int i23 = a29;
                    int i24 = a10.getInt(i23);
                    a29 = i23;
                    int i25 = a30;
                    long j17 = a10.getLong(i25);
                    a30 = i25;
                    int i26 = a31;
                    int i27 = a10.getInt(i26);
                    a31 = i26;
                    int i28 = a32;
                    int i29 = a10.getInt(i28);
                    a32 = i28;
                    int i30 = a33;
                    g5.m c10 = z.c(a10.getInt(i30));
                    a33 = i30;
                    int i31 = a34;
                    if (a10.getInt(i31) != 0) {
                        a34 = i31;
                        i11 = a35;
                        z11 = true;
                    } else {
                        a34 = i31;
                        i11 = a35;
                        z11 = false;
                    }
                    if (a10.getInt(i11) != 0) {
                        a35 = i11;
                        i12 = a36;
                        z12 = true;
                    } else {
                        a35 = i11;
                        i12 = a36;
                        z12 = false;
                    }
                    if (a10.getInt(i12) != 0) {
                        a36 = i12;
                        i13 = a37;
                        z13 = true;
                    } else {
                        a36 = i12;
                        i13 = a37;
                        z13 = false;
                    }
                    if (a10.getInt(i13) != 0) {
                        a37 = i13;
                        i14 = a38;
                        z14 = true;
                    } else {
                        a37 = i13;
                        i14 = a38;
                        z14 = false;
                    }
                    long j18 = a10.getLong(i14);
                    a38 = i14;
                    int i32 = a39;
                    long j19 = a10.getLong(i32);
                    a39 = i32;
                    int i33 = a40;
                    if (!a10.isNull(i33)) {
                        bArr = a10.getBlob(i33);
                    }
                    a40 = i33;
                    arrayList.add(new s(string, e10, string2, string3, a41, a42, j10, j11, j12, new g5.d(c10, z11, z12, z13, z14, j18, j19, z.a(bArr)), i16, b9, j13, j14, j15, j16, z10, d5, i22, i24, j17, i27, i29));
                    a11 = i18;
                    i15 = i17;
                }
                a10.close();
                qVar.M();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a10.close();
                qVar.M();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qVar = C;
        }
    }

    @Override // p5.t
    public final void d(String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        n nVar = this.f27097f;
        r4.f a10 = nVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            nVar.d(a10);
        }
    }

    @Override // p5.t
    public final int e(long j10, String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        d dVar = this.f27102l;
        r4.f a10 = dVar.a();
        a10.J(1, j10);
        if (str == null) {
            a10.f0(2);
        } else {
            a10.o(2, str);
        }
        oVar.c();
        try {
            int r10 = a10.r();
            oVar.n();
            return r10;
        } finally {
            oVar.j();
            dVar.d(a10);
        }
    }

    @Override // p5.t
    public final ArrayList f(String str) {
        String string;
        n4.q C = n4.q.C(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            ArrayList arrayList = new ArrayList(a10.getCount());
            while (a10.moveToNext()) {
                if (a10.isNull(0)) {
                    string = null;
                } else {
                    string = a10.getString(0);
                }
                arrayList.add(new s.a(z.e(a10.getInt(1)), string));
            }
            return arrayList;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.t
    public final ArrayList g(long j10) {
        n4.q qVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        n4.q C = n4.q.C(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        C.J(1, j10);
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "id");
            int a12 = p4.a.a(a10, "state");
            int a13 = p4.a.a(a10, "worker_class_name");
            int a14 = p4.a.a(a10, "input_merger_class_name");
            int a15 = p4.a.a(a10, "input");
            int a16 = p4.a.a(a10, "output");
            int a17 = p4.a.a(a10, "initial_delay");
            int a18 = p4.a.a(a10, "interval_duration");
            int a19 = p4.a.a(a10, "flex_duration");
            int a20 = p4.a.a(a10, "run_attempt_count");
            int a21 = p4.a.a(a10, "backoff_policy");
            int a22 = p4.a.a(a10, "backoff_delay_duration");
            int a23 = p4.a.a(a10, "last_enqueue_time");
            int a24 = p4.a.a(a10, "minimum_retention_duration");
            qVar = C;
            try {
                int a25 = p4.a.a(a10, "schedule_requested_at");
                int a26 = p4.a.a(a10, "run_in_foreground");
                int a27 = p4.a.a(a10, "out_of_quota_policy");
                int a28 = p4.a.a(a10, "period_count");
                int a29 = p4.a.a(a10, "generation");
                int a30 = p4.a.a(a10, "next_schedule_time_override");
                int a31 = p4.a.a(a10, "next_schedule_time_override_generation");
                int a32 = p4.a.a(a10, "stop_reason");
                int a33 = p4.a.a(a10, "required_network_type");
                int a34 = p4.a.a(a10, "requires_charging");
                int a35 = p4.a.a(a10, "requires_device_idle");
                int a36 = p4.a.a(a10, "requires_battery_not_low");
                int a37 = p4.a.a(a10, "requires_storage_not_low");
                int a38 = p4.a.a(a10, "trigger_content_update_delay");
                int a39 = p4.a.a(a10, "trigger_max_content_delay");
                int a40 = p4.a.a(a10, "content_uri_triggers");
                int i14 = a24;
                ArrayList arrayList = new ArrayList(a10.getCount());
                while (a10.moveToNext()) {
                    byte[] bArr = null;
                    if (a10.isNull(a11)) {
                        string = null;
                    } else {
                        string = a10.getString(a11);
                    }
                    g5.s e10 = z.e(a10.getInt(a12));
                    if (a10.isNull(a13)) {
                        string2 = null;
                    } else {
                        string2 = a10.getString(a13);
                    }
                    if (a10.isNull(a14)) {
                        string3 = null;
                    } else {
                        string3 = a10.getString(a14);
                    }
                    if (a10.isNull(a15)) {
                        blob = null;
                    } else {
                        blob = a10.getBlob(a15);
                    }
                    androidx.work.c a41 = androidx.work.c.a(blob);
                    if (a10.isNull(a16)) {
                        blob2 = null;
                    } else {
                        blob2 = a10.getBlob(a16);
                    }
                    androidx.work.c a42 = androidx.work.c.a(blob2);
                    long j11 = a10.getLong(a17);
                    long j12 = a10.getLong(a18);
                    long j13 = a10.getLong(a19);
                    int i15 = a10.getInt(a20);
                    g5.a b9 = z.b(a10.getInt(a21));
                    long j14 = a10.getLong(a22);
                    long j15 = a10.getLong(a23);
                    int i16 = i14;
                    long j16 = a10.getLong(i16);
                    int i17 = a11;
                    int i18 = a25;
                    long j17 = a10.getLong(i18);
                    a25 = i18;
                    int i19 = a26;
                    int i20 = a10.getInt(i19);
                    a26 = i19;
                    int i21 = a27;
                    if (i20 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    g5.q d5 = z.d(a10.getInt(i21));
                    a27 = i21;
                    int i22 = a28;
                    int i23 = a10.getInt(i22);
                    a28 = i22;
                    int i24 = a29;
                    int i25 = a10.getInt(i24);
                    a29 = i24;
                    int i26 = a30;
                    long j18 = a10.getLong(i26);
                    a30 = i26;
                    int i27 = a31;
                    int i28 = a10.getInt(i27);
                    a31 = i27;
                    int i29 = a32;
                    int i30 = a10.getInt(i29);
                    a32 = i29;
                    int i31 = a33;
                    g5.m c10 = z.c(a10.getInt(i31));
                    a33 = i31;
                    int i32 = a34;
                    if (a10.getInt(i32) != 0) {
                        a34 = i32;
                        i10 = a35;
                        z11 = true;
                    } else {
                        a34 = i32;
                        i10 = a35;
                        z11 = false;
                    }
                    if (a10.getInt(i10) != 0) {
                        a35 = i10;
                        i11 = a36;
                        z12 = true;
                    } else {
                        a35 = i10;
                        i11 = a36;
                        z12 = false;
                    }
                    if (a10.getInt(i11) != 0) {
                        a36 = i11;
                        i12 = a37;
                        z13 = true;
                    } else {
                        a36 = i11;
                        i12 = a37;
                        z13 = false;
                    }
                    if (a10.getInt(i12) != 0) {
                        a37 = i12;
                        i13 = a38;
                        z14 = true;
                    } else {
                        a37 = i12;
                        i13 = a38;
                        z14 = false;
                    }
                    long j19 = a10.getLong(i13);
                    a38 = i13;
                    int i33 = a39;
                    long j20 = a10.getLong(i33);
                    a39 = i33;
                    int i34 = a40;
                    if (!a10.isNull(i34)) {
                        bArr = a10.getBlob(i34);
                    }
                    a40 = i34;
                    arrayList.add(new s(string, e10, string2, string3, a41, a42, j11, j12, j13, new g5.d(c10, z11, z12, z13, z14, j19, j20, z.a(bArr)), i15, b9, j14, j15, j16, j17, z10, d5, i23, i25, j18, i28, i30));
                    a11 = i17;
                    i14 = i16;
                }
                a10.close();
                qVar.M();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a10.close();
                qVar.M();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qVar = C;
        }
    }

    @Override // p5.t
    public final int h(g5.s sVar, String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        l lVar = this.f27095d;
        r4.f a10 = lVar.a();
        a10.J(1, z.f(sVar));
        if (str == null) {
            a10.f0(2);
        } else {
            a10.o(2, str);
        }
        oVar.c();
        try {
            int r10 = a10.r();
            oVar.n();
            return r10;
        } finally {
            oVar.j();
            lVar.d(a10);
        }
    }

    @Override // p5.t
    public final ArrayList i(int i10) {
        n4.q qVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        n4.q C = n4.q.C(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        C.J(1, i10);
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "id");
            int a12 = p4.a.a(a10, "state");
            int a13 = p4.a.a(a10, "worker_class_name");
            int a14 = p4.a.a(a10, "input_merger_class_name");
            int a15 = p4.a.a(a10, "input");
            int a16 = p4.a.a(a10, "output");
            int a17 = p4.a.a(a10, "initial_delay");
            int a18 = p4.a.a(a10, "interval_duration");
            int a19 = p4.a.a(a10, "flex_duration");
            int a20 = p4.a.a(a10, "run_attempt_count");
            int a21 = p4.a.a(a10, "backoff_policy");
            int a22 = p4.a.a(a10, "backoff_delay_duration");
            int a23 = p4.a.a(a10, "last_enqueue_time");
            int a24 = p4.a.a(a10, "minimum_retention_duration");
            qVar = C;
            try {
                int a25 = p4.a.a(a10, "schedule_requested_at");
                int a26 = p4.a.a(a10, "run_in_foreground");
                int a27 = p4.a.a(a10, "out_of_quota_policy");
                int a28 = p4.a.a(a10, "period_count");
                int a29 = p4.a.a(a10, "generation");
                int a30 = p4.a.a(a10, "next_schedule_time_override");
                int a31 = p4.a.a(a10, "next_schedule_time_override_generation");
                int a32 = p4.a.a(a10, "stop_reason");
                int a33 = p4.a.a(a10, "required_network_type");
                int a34 = p4.a.a(a10, "requires_charging");
                int a35 = p4.a.a(a10, "requires_device_idle");
                int a36 = p4.a.a(a10, "requires_battery_not_low");
                int a37 = p4.a.a(a10, "requires_storage_not_low");
                int a38 = p4.a.a(a10, "trigger_content_update_delay");
                int a39 = p4.a.a(a10, "trigger_max_content_delay");
                int a40 = p4.a.a(a10, "content_uri_triggers");
                int i16 = a24;
                ArrayList arrayList = new ArrayList(a10.getCount());
                while (a10.moveToNext()) {
                    byte[] bArr = null;
                    if (a10.isNull(a11)) {
                        string = null;
                    } else {
                        string = a10.getString(a11);
                    }
                    g5.s e10 = z.e(a10.getInt(a12));
                    if (a10.isNull(a13)) {
                        string2 = null;
                    } else {
                        string2 = a10.getString(a13);
                    }
                    if (a10.isNull(a14)) {
                        string3 = null;
                    } else {
                        string3 = a10.getString(a14);
                    }
                    if (a10.isNull(a15)) {
                        blob = null;
                    } else {
                        blob = a10.getBlob(a15);
                    }
                    androidx.work.c a41 = androidx.work.c.a(blob);
                    if (a10.isNull(a16)) {
                        blob2 = null;
                    } else {
                        blob2 = a10.getBlob(a16);
                    }
                    androidx.work.c a42 = androidx.work.c.a(blob2);
                    long j10 = a10.getLong(a17);
                    long j11 = a10.getLong(a18);
                    long j12 = a10.getLong(a19);
                    int i17 = a10.getInt(a20);
                    g5.a b9 = z.b(a10.getInt(a21));
                    long j13 = a10.getLong(a22);
                    long j14 = a10.getLong(a23);
                    int i18 = i16;
                    long j15 = a10.getLong(i18);
                    int i19 = a11;
                    int i20 = a25;
                    long j16 = a10.getLong(i20);
                    a25 = i20;
                    int i21 = a26;
                    if (a10.getInt(i21) != 0) {
                        a26 = i21;
                        i11 = a27;
                        z10 = true;
                    } else {
                        a26 = i21;
                        i11 = a27;
                        z10 = false;
                    }
                    g5.q d5 = z.d(a10.getInt(i11));
                    a27 = i11;
                    int i22 = a28;
                    int i23 = a10.getInt(i22);
                    a28 = i22;
                    int i24 = a29;
                    int i25 = a10.getInt(i24);
                    a29 = i24;
                    int i26 = a30;
                    long j17 = a10.getLong(i26);
                    a30 = i26;
                    int i27 = a31;
                    int i28 = a10.getInt(i27);
                    a31 = i27;
                    int i29 = a32;
                    int i30 = a10.getInt(i29);
                    a32 = i29;
                    int i31 = a33;
                    g5.m c10 = z.c(a10.getInt(i31));
                    a33 = i31;
                    int i32 = a34;
                    if (a10.getInt(i32) != 0) {
                        a34 = i32;
                        i12 = a35;
                        z11 = true;
                    } else {
                        a34 = i32;
                        i12 = a35;
                        z11 = false;
                    }
                    if (a10.getInt(i12) != 0) {
                        a35 = i12;
                        i13 = a36;
                        z12 = true;
                    } else {
                        a35 = i12;
                        i13 = a36;
                        z12 = false;
                    }
                    if (a10.getInt(i13) != 0) {
                        a36 = i13;
                        i14 = a37;
                        z13 = true;
                    } else {
                        a36 = i13;
                        i14 = a37;
                        z13 = false;
                    }
                    if (a10.getInt(i14) != 0) {
                        a37 = i14;
                        i15 = a38;
                        z14 = true;
                    } else {
                        a37 = i14;
                        i15 = a38;
                        z14 = false;
                    }
                    long j18 = a10.getLong(i15);
                    a38 = i15;
                    int i33 = a39;
                    long j19 = a10.getLong(i33);
                    a39 = i33;
                    int i34 = a40;
                    if (!a10.isNull(i34)) {
                        bArr = a10.getBlob(i34);
                    }
                    a40 = i34;
                    arrayList.add(new s(string, e10, string2, string3, a41, a42, j10, j11, j12, new g5.d(c10, z11, z12, z13, z14, j18, j19, z.a(bArr)), i17, b9, j13, j14, j15, j16, z10, d5, i23, i25, j17, i28, i30));
                    a11 = i19;
                    i16 = i18;
                }
                a10.close();
                qVar.M();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a10.close();
                qVar.M();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qVar = C;
        }
    }

    @Override // p5.t
    public final void j(long j10, String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        p pVar = this.h;
        r4.f a10 = pVar.a();
        a10.J(1, j10);
        if (str == null) {
            a10.f0(2);
        } else {
            a10.o(2, str);
        }
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            pVar.d(a10);
        }
    }

    @Override // p5.t
    public final void k(int i10, String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        c cVar = this.f27101k;
        r4.f a10 = cVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        a10.J(2, i10);
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            cVar.d(a10);
        }
    }

    @Override // p5.t
    public final ArrayList l() {
        n4.q qVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        n4.q C = n4.q.C(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "id");
            int a12 = p4.a.a(a10, "state");
            int a13 = p4.a.a(a10, "worker_class_name");
            int a14 = p4.a.a(a10, "input_merger_class_name");
            int a15 = p4.a.a(a10, "input");
            int a16 = p4.a.a(a10, "output");
            int a17 = p4.a.a(a10, "initial_delay");
            int a18 = p4.a.a(a10, "interval_duration");
            int a19 = p4.a.a(a10, "flex_duration");
            int a20 = p4.a.a(a10, "run_attempt_count");
            int a21 = p4.a.a(a10, "backoff_policy");
            int a22 = p4.a.a(a10, "backoff_delay_duration");
            int a23 = p4.a.a(a10, "last_enqueue_time");
            int a24 = p4.a.a(a10, "minimum_retention_duration");
            qVar = C;
            try {
                int a25 = p4.a.a(a10, "schedule_requested_at");
                int a26 = p4.a.a(a10, "run_in_foreground");
                int a27 = p4.a.a(a10, "out_of_quota_policy");
                int a28 = p4.a.a(a10, "period_count");
                int a29 = p4.a.a(a10, "generation");
                int a30 = p4.a.a(a10, "next_schedule_time_override");
                int a31 = p4.a.a(a10, "next_schedule_time_override_generation");
                int a32 = p4.a.a(a10, "stop_reason");
                int a33 = p4.a.a(a10, "required_network_type");
                int a34 = p4.a.a(a10, "requires_charging");
                int a35 = p4.a.a(a10, "requires_device_idle");
                int a36 = p4.a.a(a10, "requires_battery_not_low");
                int a37 = p4.a.a(a10, "requires_storage_not_low");
                int a38 = p4.a.a(a10, "trigger_content_update_delay");
                int a39 = p4.a.a(a10, "trigger_max_content_delay");
                int a40 = p4.a.a(a10, "content_uri_triggers");
                int i15 = a24;
                ArrayList arrayList = new ArrayList(a10.getCount());
                while (a10.moveToNext()) {
                    byte[] bArr = null;
                    if (a10.isNull(a11)) {
                        string = null;
                    } else {
                        string = a10.getString(a11);
                    }
                    g5.s e10 = z.e(a10.getInt(a12));
                    if (a10.isNull(a13)) {
                        string2 = null;
                    } else {
                        string2 = a10.getString(a13);
                    }
                    if (a10.isNull(a14)) {
                        string3 = null;
                    } else {
                        string3 = a10.getString(a14);
                    }
                    if (a10.isNull(a15)) {
                        blob = null;
                    } else {
                        blob = a10.getBlob(a15);
                    }
                    androidx.work.c a41 = androidx.work.c.a(blob);
                    if (a10.isNull(a16)) {
                        blob2 = null;
                    } else {
                        blob2 = a10.getBlob(a16);
                    }
                    androidx.work.c a42 = androidx.work.c.a(blob2);
                    long j10 = a10.getLong(a17);
                    long j11 = a10.getLong(a18);
                    long j12 = a10.getLong(a19);
                    int i16 = a10.getInt(a20);
                    g5.a b9 = z.b(a10.getInt(a21));
                    long j13 = a10.getLong(a22);
                    long j14 = a10.getLong(a23);
                    int i17 = i15;
                    long j15 = a10.getLong(i17);
                    int i18 = a11;
                    int i19 = a25;
                    long j16 = a10.getLong(i19);
                    a25 = i19;
                    int i20 = a26;
                    if (a10.getInt(i20) != 0) {
                        a26 = i20;
                        i10 = a27;
                        z10 = true;
                    } else {
                        a26 = i20;
                        i10 = a27;
                        z10 = false;
                    }
                    g5.q d5 = z.d(a10.getInt(i10));
                    a27 = i10;
                    int i21 = a28;
                    int i22 = a10.getInt(i21);
                    a28 = i21;
                    int i23 = a29;
                    int i24 = a10.getInt(i23);
                    a29 = i23;
                    int i25 = a30;
                    long j17 = a10.getLong(i25);
                    a30 = i25;
                    int i26 = a31;
                    int i27 = a10.getInt(i26);
                    a31 = i26;
                    int i28 = a32;
                    int i29 = a10.getInt(i28);
                    a32 = i28;
                    int i30 = a33;
                    g5.m c10 = z.c(a10.getInt(i30));
                    a33 = i30;
                    int i31 = a34;
                    if (a10.getInt(i31) != 0) {
                        a34 = i31;
                        i11 = a35;
                        z11 = true;
                    } else {
                        a34 = i31;
                        i11 = a35;
                        z11 = false;
                    }
                    if (a10.getInt(i11) != 0) {
                        a35 = i11;
                        i12 = a36;
                        z12 = true;
                    } else {
                        a35 = i11;
                        i12 = a36;
                        z12 = false;
                    }
                    if (a10.getInt(i12) != 0) {
                        a36 = i12;
                        i13 = a37;
                        z13 = true;
                    } else {
                        a36 = i12;
                        i13 = a37;
                        z13 = false;
                    }
                    if (a10.getInt(i13) != 0) {
                        a37 = i13;
                        i14 = a38;
                        z14 = true;
                    } else {
                        a37 = i13;
                        i14 = a38;
                        z14 = false;
                    }
                    long j18 = a10.getLong(i14);
                    a38 = i14;
                    int i32 = a39;
                    long j19 = a10.getLong(i32);
                    a39 = i32;
                    int i33 = a40;
                    if (!a10.isNull(i33)) {
                        bArr = a10.getBlob(i33);
                    }
                    a40 = i33;
                    arrayList.add(new s(string, e10, string2, string3, a41, a42, j10, j11, j12, new g5.d(c10, z11, z12, z13, z14, j18, j19, z.a(bArr)), i16, b9, j13, j14, j15, j16, z10, d5, i22, i24, j17, i27, i29));
                    a11 = i18;
                    i15 = i17;
                }
                a10.close();
                qVar.M();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a10.close();
                qVar.M();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qVar = C;
        }
    }

    @Override // p5.t
    public final void m(String str, androidx.work.c cVar) {
        n4.o oVar = this.f27092a;
        oVar.b();
        o oVar2 = this.f27098g;
        r4.f a10 = oVar2.a();
        byte[] b9 = androidx.work.c.b(cVar);
        if (b9 == null) {
            a10.f0(1);
        } else {
            a10.V(b9, 1);
        }
        if (str == null) {
            a10.f0(2);
        } else {
            a10.o(2, str);
        }
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            oVar2.d(a10);
        }
    }

    @Override // p5.t
    public final ArrayList n() {
        n4.q qVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        n4.q C = n4.q.C(0, "SELECT * FROM workspec WHERE state=1");
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "id");
            int a12 = p4.a.a(a10, "state");
            int a13 = p4.a.a(a10, "worker_class_name");
            int a14 = p4.a.a(a10, "input_merger_class_name");
            int a15 = p4.a.a(a10, "input");
            int a16 = p4.a.a(a10, "output");
            int a17 = p4.a.a(a10, "initial_delay");
            int a18 = p4.a.a(a10, "interval_duration");
            int a19 = p4.a.a(a10, "flex_duration");
            int a20 = p4.a.a(a10, "run_attempt_count");
            int a21 = p4.a.a(a10, "backoff_policy");
            int a22 = p4.a.a(a10, "backoff_delay_duration");
            int a23 = p4.a.a(a10, "last_enqueue_time");
            int a24 = p4.a.a(a10, "minimum_retention_duration");
            qVar = C;
            try {
                int a25 = p4.a.a(a10, "schedule_requested_at");
                int a26 = p4.a.a(a10, "run_in_foreground");
                int a27 = p4.a.a(a10, "out_of_quota_policy");
                int a28 = p4.a.a(a10, "period_count");
                int a29 = p4.a.a(a10, "generation");
                int a30 = p4.a.a(a10, "next_schedule_time_override");
                int a31 = p4.a.a(a10, "next_schedule_time_override_generation");
                int a32 = p4.a.a(a10, "stop_reason");
                int a33 = p4.a.a(a10, "required_network_type");
                int a34 = p4.a.a(a10, "requires_charging");
                int a35 = p4.a.a(a10, "requires_device_idle");
                int a36 = p4.a.a(a10, "requires_battery_not_low");
                int a37 = p4.a.a(a10, "requires_storage_not_low");
                int a38 = p4.a.a(a10, "trigger_content_update_delay");
                int a39 = p4.a.a(a10, "trigger_max_content_delay");
                int a40 = p4.a.a(a10, "content_uri_triggers");
                int i15 = a24;
                ArrayList arrayList = new ArrayList(a10.getCount());
                while (a10.moveToNext()) {
                    byte[] bArr = null;
                    if (a10.isNull(a11)) {
                        string = null;
                    } else {
                        string = a10.getString(a11);
                    }
                    g5.s e10 = z.e(a10.getInt(a12));
                    if (a10.isNull(a13)) {
                        string2 = null;
                    } else {
                        string2 = a10.getString(a13);
                    }
                    if (a10.isNull(a14)) {
                        string3 = null;
                    } else {
                        string3 = a10.getString(a14);
                    }
                    if (a10.isNull(a15)) {
                        blob = null;
                    } else {
                        blob = a10.getBlob(a15);
                    }
                    androidx.work.c a41 = androidx.work.c.a(blob);
                    if (a10.isNull(a16)) {
                        blob2 = null;
                    } else {
                        blob2 = a10.getBlob(a16);
                    }
                    androidx.work.c a42 = androidx.work.c.a(blob2);
                    long j10 = a10.getLong(a17);
                    long j11 = a10.getLong(a18);
                    long j12 = a10.getLong(a19);
                    int i16 = a10.getInt(a20);
                    g5.a b9 = z.b(a10.getInt(a21));
                    long j13 = a10.getLong(a22);
                    long j14 = a10.getLong(a23);
                    int i17 = i15;
                    long j15 = a10.getLong(i17);
                    int i18 = a11;
                    int i19 = a25;
                    long j16 = a10.getLong(i19);
                    a25 = i19;
                    int i20 = a26;
                    if (a10.getInt(i20) != 0) {
                        a26 = i20;
                        i10 = a27;
                        z10 = true;
                    } else {
                        a26 = i20;
                        i10 = a27;
                        z10 = false;
                    }
                    g5.q d5 = z.d(a10.getInt(i10));
                    a27 = i10;
                    int i21 = a28;
                    int i22 = a10.getInt(i21);
                    a28 = i21;
                    int i23 = a29;
                    int i24 = a10.getInt(i23);
                    a29 = i23;
                    int i25 = a30;
                    long j17 = a10.getLong(i25);
                    a30 = i25;
                    int i26 = a31;
                    int i27 = a10.getInt(i26);
                    a31 = i26;
                    int i28 = a32;
                    int i29 = a10.getInt(i28);
                    a32 = i28;
                    int i30 = a33;
                    g5.m c10 = z.c(a10.getInt(i30));
                    a33 = i30;
                    int i31 = a34;
                    if (a10.getInt(i31) != 0) {
                        a34 = i31;
                        i11 = a35;
                        z11 = true;
                    } else {
                        a34 = i31;
                        i11 = a35;
                        z11 = false;
                    }
                    if (a10.getInt(i11) != 0) {
                        a35 = i11;
                        i12 = a36;
                        z12 = true;
                    } else {
                        a35 = i11;
                        i12 = a36;
                        z12 = false;
                    }
                    if (a10.getInt(i12) != 0) {
                        a36 = i12;
                        i13 = a37;
                        z13 = true;
                    } else {
                        a36 = i12;
                        i13 = a37;
                        z13 = false;
                    }
                    if (a10.getInt(i13) != 0) {
                        a37 = i13;
                        i14 = a38;
                        z14 = true;
                    } else {
                        a37 = i13;
                        i14 = a38;
                        z14 = false;
                    }
                    long j18 = a10.getLong(i14);
                    a38 = i14;
                    int i32 = a39;
                    long j19 = a10.getLong(i32);
                    a39 = i32;
                    int i33 = a40;
                    if (!a10.isNull(i33)) {
                        bArr = a10.getBlob(i33);
                    }
                    a40 = i33;
                    arrayList.add(new s(string, e10, string2, string3, a41, a42, j10, j11, j12, new g5.d(c10, z11, z12, z13, z14, j18, j19, z.a(bArr)), i16, b9, j13, j14, j15, j16, z10, d5, i22, i24, j17, i27, i29));
                    a11 = i18;
                    i15 = i17;
                }
                a10.close();
                qVar.M();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a10.close();
                qVar.M();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qVar = C;
        }
    }

    @Override // p5.t
    public final void o(int i10, String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        h hVar = this.f27104n;
        r4.f a10 = hVar.a();
        a10.J(1, i10);
        if (str == null) {
            a10.f0(2);
        } else {
            a10.o(2, str);
        }
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            hVar.d(a10);
        }
    }

    @Override // p5.t
    public final boolean p() {
        boolean z10 = false;
        n4.q C = n4.q.C(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            if (a10.moveToFirst()) {
                if (a10.getInt(0) != 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.t
    public final ArrayList q(String str) {
        String string;
        n4.q C = n4.q.C(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            ArrayList arrayList = new ArrayList(a10.getCount());
            while (a10.moveToNext()) {
                if (a10.isNull(0)) {
                    string = null;
                } else {
                    string = a10.getString(0);
                }
                arrayList.add(string);
            }
            return arrayList;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.t
    public final ArrayList r() {
        n4.q qVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        n4.q C = n4.q.C(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "id");
            int a12 = p4.a.a(a10, "state");
            int a13 = p4.a.a(a10, "worker_class_name");
            int a14 = p4.a.a(a10, "input_merger_class_name");
            int a15 = p4.a.a(a10, "input");
            int a16 = p4.a.a(a10, "output");
            int a17 = p4.a.a(a10, "initial_delay");
            int a18 = p4.a.a(a10, "interval_duration");
            int a19 = p4.a.a(a10, "flex_duration");
            int a20 = p4.a.a(a10, "run_attempt_count");
            int a21 = p4.a.a(a10, "backoff_policy");
            int a22 = p4.a.a(a10, "backoff_delay_duration");
            int a23 = p4.a.a(a10, "last_enqueue_time");
            int a24 = p4.a.a(a10, "minimum_retention_duration");
            qVar = C;
            try {
                int a25 = p4.a.a(a10, "schedule_requested_at");
                int a26 = p4.a.a(a10, "run_in_foreground");
                int a27 = p4.a.a(a10, "out_of_quota_policy");
                int a28 = p4.a.a(a10, "period_count");
                int a29 = p4.a.a(a10, "generation");
                int a30 = p4.a.a(a10, "next_schedule_time_override");
                int a31 = p4.a.a(a10, "next_schedule_time_override_generation");
                int a32 = p4.a.a(a10, "stop_reason");
                int a33 = p4.a.a(a10, "required_network_type");
                int a34 = p4.a.a(a10, "requires_charging");
                int a35 = p4.a.a(a10, "requires_device_idle");
                int a36 = p4.a.a(a10, "requires_battery_not_low");
                int a37 = p4.a.a(a10, "requires_storage_not_low");
                int a38 = p4.a.a(a10, "trigger_content_update_delay");
                int a39 = p4.a.a(a10, "trigger_max_content_delay");
                int a40 = p4.a.a(a10, "content_uri_triggers");
                int i15 = a24;
                ArrayList arrayList = new ArrayList(a10.getCount());
                while (a10.moveToNext()) {
                    byte[] bArr = null;
                    if (a10.isNull(a11)) {
                        string = null;
                    } else {
                        string = a10.getString(a11);
                    }
                    g5.s e10 = z.e(a10.getInt(a12));
                    if (a10.isNull(a13)) {
                        string2 = null;
                    } else {
                        string2 = a10.getString(a13);
                    }
                    if (a10.isNull(a14)) {
                        string3 = null;
                    } else {
                        string3 = a10.getString(a14);
                    }
                    if (a10.isNull(a15)) {
                        blob = null;
                    } else {
                        blob = a10.getBlob(a15);
                    }
                    androidx.work.c a41 = androidx.work.c.a(blob);
                    if (a10.isNull(a16)) {
                        blob2 = null;
                    } else {
                        blob2 = a10.getBlob(a16);
                    }
                    androidx.work.c a42 = androidx.work.c.a(blob2);
                    long j10 = a10.getLong(a17);
                    long j11 = a10.getLong(a18);
                    long j12 = a10.getLong(a19);
                    int i16 = a10.getInt(a20);
                    g5.a b9 = z.b(a10.getInt(a21));
                    long j13 = a10.getLong(a22);
                    long j14 = a10.getLong(a23);
                    int i17 = i15;
                    long j15 = a10.getLong(i17);
                    int i18 = a11;
                    int i19 = a25;
                    long j16 = a10.getLong(i19);
                    a25 = i19;
                    int i20 = a26;
                    if (a10.getInt(i20) != 0) {
                        a26 = i20;
                        i10 = a27;
                        z10 = true;
                    } else {
                        a26 = i20;
                        i10 = a27;
                        z10 = false;
                    }
                    g5.q d5 = z.d(a10.getInt(i10));
                    a27 = i10;
                    int i21 = a28;
                    int i22 = a10.getInt(i21);
                    a28 = i21;
                    int i23 = a29;
                    int i24 = a10.getInt(i23);
                    a29 = i23;
                    int i25 = a30;
                    long j17 = a10.getLong(i25);
                    a30 = i25;
                    int i26 = a31;
                    int i27 = a10.getInt(i26);
                    a31 = i26;
                    int i28 = a32;
                    int i29 = a10.getInt(i28);
                    a32 = i28;
                    int i30 = a33;
                    g5.m c10 = z.c(a10.getInt(i30));
                    a33 = i30;
                    int i31 = a34;
                    if (a10.getInt(i31) != 0) {
                        a34 = i31;
                        i11 = a35;
                        z11 = true;
                    } else {
                        a34 = i31;
                        i11 = a35;
                        z11 = false;
                    }
                    if (a10.getInt(i11) != 0) {
                        a35 = i11;
                        i12 = a36;
                        z12 = true;
                    } else {
                        a35 = i11;
                        i12 = a36;
                        z12 = false;
                    }
                    if (a10.getInt(i12) != 0) {
                        a36 = i12;
                        i13 = a37;
                        z13 = true;
                    } else {
                        a36 = i12;
                        i13 = a37;
                        z13 = false;
                    }
                    if (a10.getInt(i13) != 0) {
                        a37 = i13;
                        i14 = a38;
                        z14 = true;
                    } else {
                        a37 = i13;
                        i14 = a38;
                        z14 = false;
                    }
                    long j18 = a10.getLong(i14);
                    a38 = i14;
                    int i32 = a39;
                    long j19 = a10.getLong(i32);
                    a39 = i32;
                    int i33 = a40;
                    if (!a10.isNull(i33)) {
                        bArr = a10.getBlob(i33);
                    }
                    a40 = i33;
                    arrayList.add(new s(string, e10, string2, string3, a41, a42, j10, j11, j12, new g5.d(c10, z11, z12, z13, z14, j18, j19, z.a(bArr)), i16, b9, j13, j14, j15, j16, z10, d5, i22, i24, j17, i27, i29));
                    a11 = i18;
                    i15 = i17;
                }
                a10.close();
                qVar.M();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a10.close();
                qVar.M();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qVar = C;
        }
    }

    @Override // p5.t
    public final g5.s s(String str) {
        Integer valueOf;
        n4.q C = n4.q.C(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            g5.s sVar = null;
            if (a10.moveToFirst()) {
                if (a10.isNull(0)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(a10.getInt(0));
                }
                if (valueOf != null) {
                    sVar = z.e(valueOf.intValue());
                }
            }
            return sVar;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.t
    public final s t(String str) {
        n4.q qVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        int i14;
        n4.q C = n4.q.C(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "id");
            int a12 = p4.a.a(a10, "state");
            int a13 = p4.a.a(a10, "worker_class_name");
            int a14 = p4.a.a(a10, "input_merger_class_name");
            int a15 = p4.a.a(a10, "input");
            int a16 = p4.a.a(a10, "output");
            int a17 = p4.a.a(a10, "initial_delay");
            int a18 = p4.a.a(a10, "interval_duration");
            int a19 = p4.a.a(a10, "flex_duration");
            int a20 = p4.a.a(a10, "run_attempt_count");
            int a21 = p4.a.a(a10, "backoff_policy");
            int a22 = p4.a.a(a10, "backoff_delay_duration");
            int a23 = p4.a.a(a10, "last_enqueue_time");
            int a24 = p4.a.a(a10, "minimum_retention_duration");
            qVar = C;
            try {
                int a25 = p4.a.a(a10, "schedule_requested_at");
                int a26 = p4.a.a(a10, "run_in_foreground");
                int a27 = p4.a.a(a10, "out_of_quota_policy");
                int a28 = p4.a.a(a10, "period_count");
                int a29 = p4.a.a(a10, "generation");
                int a30 = p4.a.a(a10, "next_schedule_time_override");
                int a31 = p4.a.a(a10, "next_schedule_time_override_generation");
                int a32 = p4.a.a(a10, "stop_reason");
                int a33 = p4.a.a(a10, "required_network_type");
                int a34 = p4.a.a(a10, "requires_charging");
                int a35 = p4.a.a(a10, "requires_device_idle");
                int a36 = p4.a.a(a10, "requires_battery_not_low");
                int a37 = p4.a.a(a10, "requires_storage_not_low");
                int a38 = p4.a.a(a10, "trigger_content_update_delay");
                int a39 = p4.a.a(a10, "trigger_max_content_delay");
                int a40 = p4.a.a(a10, "content_uri_triggers");
                s sVar = null;
                byte[] blob3 = null;
                if (a10.moveToFirst()) {
                    if (a10.isNull(a11)) {
                        string = null;
                    } else {
                        string = a10.getString(a11);
                    }
                    g5.s e10 = z.e(a10.getInt(a12));
                    if (a10.isNull(a13)) {
                        string2 = null;
                    } else {
                        string2 = a10.getString(a13);
                    }
                    if (a10.isNull(a14)) {
                        string3 = null;
                    } else {
                        string3 = a10.getString(a14);
                    }
                    if (a10.isNull(a15)) {
                        blob = null;
                    } else {
                        blob = a10.getBlob(a15);
                    }
                    androidx.work.c a41 = androidx.work.c.a(blob);
                    if (a10.isNull(a16)) {
                        blob2 = null;
                    } else {
                        blob2 = a10.getBlob(a16);
                    }
                    androidx.work.c a42 = androidx.work.c.a(blob2);
                    long j10 = a10.getLong(a17);
                    long j11 = a10.getLong(a18);
                    long j12 = a10.getLong(a19);
                    int i15 = a10.getInt(a20);
                    g5.a b9 = z.b(a10.getInt(a21));
                    long j13 = a10.getLong(a22);
                    long j14 = a10.getLong(a23);
                    long j15 = a10.getLong(a24);
                    long j16 = a10.getLong(a25);
                    if (a10.getInt(a26) != 0) {
                        i10 = a27;
                        z10 = true;
                    } else {
                        z10 = false;
                        i10 = a27;
                    }
                    g5.q d5 = z.d(a10.getInt(i10));
                    int i16 = a10.getInt(a28);
                    int i17 = a10.getInt(a29);
                    long j17 = a10.getLong(a30);
                    int i18 = a10.getInt(a31);
                    int i19 = a10.getInt(a32);
                    g5.m c10 = z.c(a10.getInt(a33));
                    if (a10.getInt(a34) != 0) {
                        i11 = a35;
                        z11 = true;
                    } else {
                        z11 = false;
                        i11 = a35;
                    }
                    if (a10.getInt(i11) != 0) {
                        i12 = a36;
                        z12 = true;
                    } else {
                        z12 = false;
                        i12 = a36;
                    }
                    if (a10.getInt(i12) != 0) {
                        i13 = a37;
                        z13 = true;
                    } else {
                        z13 = false;
                        i13 = a37;
                    }
                    if (a10.getInt(i13) != 0) {
                        i14 = a38;
                        z14 = true;
                    } else {
                        z14 = false;
                        i14 = a38;
                    }
                    long j18 = a10.getLong(i14);
                    long j19 = a10.getLong(a39);
                    if (!a10.isNull(a40)) {
                        blob3 = a10.getBlob(a40);
                    }
                    sVar = new s(string, e10, string2, string3, a41, a42, j10, j11, j12, new g5.d(c10, z11, z12, z13, z14, j18, j19, z.a(blob3)), i15, b9, j13, j14, j15, j16, z10, d5, i16, i17, j17, i18, i19);
                }
                a10.close();
                qVar.M();
                return sVar;
            } catch (Throwable th2) {
                th = th2;
                a10.close();
                qVar.M();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            qVar = C;
        }
    }

    @Override // p5.t
    public final int u(String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        a aVar = this.f27100j;
        r4.f a10 = aVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        oVar.c();
        try {
            int r10 = a10.r();
            oVar.n();
            return r10;
        } finally {
            oVar.j();
            aVar.d(a10);
        }
    }

    @Override // p5.t
    public final int v(String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        m mVar = this.f27096e;
        r4.f a10 = mVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        oVar.c();
        try {
            int r10 = a10.r();
            oVar.n();
            return r10;
        } finally {
            oVar.j();
            mVar.d(a10);
        }
    }

    @Override // p5.t
    public final ArrayList w(String str) {
        byte[] blob;
        n4.q C = n4.q.C(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            ArrayList arrayList = new ArrayList(a10.getCount());
            while (a10.moveToNext()) {
                if (a10.isNull(0)) {
                    blob = null;
                } else {
                    blob = a10.getBlob(0);
                }
                arrayList.add(androidx.work.c.a(blob));
            }
            return arrayList;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.t
    public final int x(String str) {
        n4.o oVar = this.f27092a;
        oVar.b();
        q qVar = this.f27099i;
        r4.f a10 = qVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        oVar.c();
        try {
            int r10 = a10.r();
            oVar.n();
            return r10;
        } finally {
            oVar.j();
            qVar.d(a10);
        }
    }

    @Override // p5.t
    public final int y() {
        int i10 = 0;
        n4.q C = n4.q.C(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        n4.o oVar = this.f27092a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            if (a10.moveToFirst()) {
                i10 = a10.getInt(0);
            }
            return i10;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.t
    public final int z() {
        n4.o oVar = this.f27092a;
        oVar.b();
        e eVar = this.f27103m;
        r4.f a10 = eVar.a();
        oVar.c();
        try {
            int r10 = a10.r();
            oVar.n();
            return r10;
        } finally {
            oVar.j();
            eVar.d(a10);
        }
    }
}
