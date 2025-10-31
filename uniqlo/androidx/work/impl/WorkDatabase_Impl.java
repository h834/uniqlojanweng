package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import h5.d0;
import h5.e0;
import h5.f0;
import h5.g0;
import h5.h0;
import h5.i0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import n4.b;
import n4.i;
import n4.p;
import p4.c;
import p5.c;
import p5.e;
import p5.g;
import p5.h;
import p5.j;
import p5.k;
import p5.n;
import p5.o;
import p5.q;
import p5.r;
import p5.t;
import p5.u;
import p5.x;
import p5.y;
import r4.c;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: l, reason: collision with root package name */
    public volatile u f6000l;

    /* renamed from: m, reason: collision with root package name */
    public volatile c f6001m;

    /* renamed from: n, reason: collision with root package name */
    public volatile y f6002n;

    /* renamed from: o, reason: collision with root package name */
    public volatile k f6003o;

    /* renamed from: p, reason: collision with root package name */
    public volatile o f6004p;

    /* renamed from: q, reason: collision with root package name */
    public volatile r f6005q;

    /* renamed from: r, reason: collision with root package name */
    public volatile g f6006r;

    /* loaded from: classes.dex */
    public class a extends p.a {
        public a() {
        }

        @Override // n4.p.a
        public final void a(s4.c cVar) {
            cVar.n("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.n("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            cVar.n("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            cVar.n("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            cVar.n("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            cVar.n("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.n("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            cVar.n("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.n("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            cVar.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            cVar.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
        }

        @Override // n4.p.a
        public final p.b b(s4.c cVar) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("work_spec_id", new c.a(1, 1, "work_spec_id", "TEXT", null, true));
            hashMap.put("prerequisite_id", new c.a(2, 1, "prerequisite_id", "TEXT", null, true));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new c.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new c.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new c.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new c.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            p4.c cVar2 = new p4.c("Dependency", hashMap, hashSet, hashSet2);
            p4.c a10 = p4.c.a(cVar, "Dependency");
            if (!cVar2.equals(a10)) {
                return new p.b("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + cVar2 + "\n Found:\n" + a10, false);
            }
            HashMap hashMap2 = new HashMap(30);
            hashMap2.put("id", new c.a(1, 1, "id", "TEXT", null, true));
            hashMap2.put("state", new c.a(0, 1, "state", "INTEGER", null, true));
            hashMap2.put("worker_class_name", new c.a(0, 1, "worker_class_name", "TEXT", null, true));
            hashMap2.put("input_merger_class_name", new c.a(0, 1, "input_merger_class_name", "TEXT", null, true));
            hashMap2.put("input", new c.a(0, 1, "input", "BLOB", null, true));
            hashMap2.put("output", new c.a(0, 1, "output", "BLOB", null, true));
            hashMap2.put("initial_delay", new c.a(0, 1, "initial_delay", "INTEGER", null, true));
            hashMap2.put("interval_duration", new c.a(0, 1, "interval_duration", "INTEGER", null, true));
            hashMap2.put("flex_duration", new c.a(0, 1, "flex_duration", "INTEGER", null, true));
            hashMap2.put("run_attempt_count", new c.a(0, 1, "run_attempt_count", "INTEGER", null, true));
            hashMap2.put("backoff_policy", new c.a(0, 1, "backoff_policy", "INTEGER", null, true));
            hashMap2.put("backoff_delay_duration", new c.a(0, 1, "backoff_delay_duration", "INTEGER", null, true));
            hashMap2.put("last_enqueue_time", new c.a(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
            hashMap2.put("minimum_retention_duration", new c.a(0, 1, "minimum_retention_duration", "INTEGER", null, true));
            hashMap2.put("schedule_requested_at", new c.a(0, 1, "schedule_requested_at", "INTEGER", null, true));
            hashMap2.put("run_in_foreground", new c.a(0, 1, "run_in_foreground", "INTEGER", null, true));
            hashMap2.put("out_of_quota_policy", new c.a(0, 1, "out_of_quota_policy", "INTEGER", null, true));
            hashMap2.put("period_count", new c.a(0, 1, "period_count", "INTEGER", "0", true));
            hashMap2.put("generation", new c.a(0, 1, "generation", "INTEGER", "0", true));
            hashMap2.put("next_schedule_time_override", new c.a(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
            hashMap2.put("next_schedule_time_override_generation", new c.a(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
            hashMap2.put("stop_reason", new c.a(0, 1, "stop_reason", "INTEGER", "-256", true));
            hashMap2.put("required_network_type", new c.a(0, 1, "required_network_type", "INTEGER", null, true));
            hashMap2.put("requires_charging", new c.a(0, 1, "requires_charging", "INTEGER", null, true));
            hashMap2.put("requires_device_idle", new c.a(0, 1, "requires_device_idle", "INTEGER", null, true));
            hashMap2.put("requires_battery_not_low", new c.a(0, 1, "requires_battery_not_low", "INTEGER", null, true));
            hashMap2.put("requires_storage_not_low", new c.a(0, 1, "requires_storage_not_low", "INTEGER", null, true));
            hashMap2.put("trigger_content_update_delay", new c.a(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
            hashMap2.put("trigger_max_content_delay", new c.a(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
            hashMap2.put("content_uri_triggers", new c.a(0, 1, "content_uri_triggers", "BLOB", null, true));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new c.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new c.d("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            p4.c cVar3 = new p4.c("WorkSpec", hashMap2, hashSet3, hashSet4);
            p4.c a11 = p4.c.a(cVar, "WorkSpec");
            if (!cVar3.equals(a11)) {
                return new p.b("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + cVar3 + "\n Found:\n" + a11, false);
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put("tag", new c.a(1, 1, "tag", "TEXT", null, true));
            hashMap3.put("work_spec_id", new c.a(2, 1, "work_spec_id", "TEXT", null, true));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new c.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new c.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            p4.c cVar4 = new p4.c("WorkTag", hashMap3, hashSet5, hashSet6);
            p4.c a12 = p4.c.a(cVar, "WorkTag");
            if (!cVar4.equals(a12)) {
                return new p.b("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + cVar4 + "\n Found:\n" + a12, false);
            }
            HashMap hashMap4 = new HashMap(3);
            hashMap4.put("work_spec_id", new c.a(1, 1, "work_spec_id", "TEXT", null, true));
            hashMap4.put("generation", new c.a(2, 1, "generation", "INTEGER", "0", true));
            hashMap4.put("system_id", new c.a(0, 1, "system_id", "INTEGER", null, true));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new c.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            p4.c cVar5 = new p4.c("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
            p4.c a13 = p4.c.a(cVar, "SystemIdInfo");
            if (!cVar5.equals(a13)) {
                return new p.b("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + cVar5 + "\n Found:\n" + a13, false);
            }
            HashMap hashMap5 = new HashMap(2);
            hashMap5.put("name", new c.a(1, 1, "name", "TEXT", null, true));
            hashMap5.put("work_spec_id", new c.a(2, 1, "work_spec_id", "TEXT", null, true));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new c.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new c.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            p4.c cVar6 = new p4.c("WorkName", hashMap5, hashSet8, hashSet9);
            p4.c a14 = p4.c.a(cVar, "WorkName");
            if (!cVar6.equals(a14)) {
                return new p.b("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + cVar6 + "\n Found:\n" + a14, false);
            }
            HashMap hashMap6 = new HashMap(2);
            hashMap6.put("work_spec_id", new c.a(1, 1, "work_spec_id", "TEXT", null, true));
            hashMap6.put("progress", new c.a(0, 1, "progress", "BLOB", null, true));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new c.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            p4.c cVar7 = new p4.c("WorkProgress", hashMap6, hashSet10, new HashSet(0));
            p4.c a15 = p4.c.a(cVar, "WorkProgress");
            if (!cVar7.equals(a15)) {
                return new p.b("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + cVar7 + "\n Found:\n" + a15, false);
            }
            HashMap hashMap7 = new HashMap(2);
            hashMap7.put("key", new c.a(1, 1, "key", "TEXT", null, true));
            hashMap7.put("long_value", new c.a(0, 1, "long_value", "INTEGER", null, false));
            p4.c cVar8 = new p4.c("Preference", hashMap7, new HashSet(0), new HashSet(0));
            p4.c a16 = p4.c.a(cVar, "Preference");
            if (!cVar8.equals(a16)) {
                return new p.b("Preference(androidx.work.impl.model.Preference).\n Expected:\n" + cVar8 + "\n Found:\n" + a16, false);
            }
            return new p.b(null, true);
        }
    }

    @Override // n4.o
    public final i d() {
        return new i(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // n4.o
    public final r4.c e(b bVar) {
        p callback = new p(bVar, new a());
        Context context = bVar.f23979a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = bVar.f23980b;
        Intrinsics.checkNotNullParameter(callback, "callback");
        return bVar.f23981c.a(new c.b(context, str, callback, false, false));
    }

    @Override // n4.o
    public final List f(@NonNull LinkedHashMap linkedHashMap) {
        return Arrays.asList(new d0(), new e0(), new f0(), new g0(), new h0(), new i0());
    }

    @Override // n4.o
    public final Set<Class<Object>> h() {
        return new HashSet();
    }

    @Override // n4.o
    public final Map<Class<?>, List<Class<?>>> i() {
        HashMap hashMap = new HashMap();
        hashMap.put(t.class, Collections.emptyList());
        hashMap.put(p5.b.class, Collections.emptyList());
        hashMap.put(x.class, Collections.emptyList());
        hashMap.put(j.class, Collections.emptyList());
        hashMap.put(n.class, Collections.emptyList());
        hashMap.put(q.class, Collections.emptyList());
        hashMap.put(e.class, Collections.emptyList());
        hashMap.put(h.class, Collections.emptyList());
        return hashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final p5.b p() {
        p5.c cVar;
        if (this.f6001m != null) {
            return this.f6001m;
        }
        synchronized (this) {
            if (this.f6001m == null) {
                this.f6001m = new p5.c(this);
            }
            cVar = this.f6001m;
        }
        return cVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final e q() {
        g gVar;
        if (this.f6006r != null) {
            return this.f6006r;
        }
        synchronized (this) {
            if (this.f6006r == null) {
                this.f6006r = new g(this);
            }
            gVar = this.f6006r;
        }
        return gVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final j r() {
        k kVar;
        if (this.f6003o != null) {
            return this.f6003o;
        }
        synchronized (this) {
            if (this.f6003o == null) {
                this.f6003o = new k(this);
            }
            kVar = this.f6003o;
        }
        return kVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final n s() {
        o oVar;
        if (this.f6004p != null) {
            return this.f6004p;
        }
        synchronized (this) {
            if (this.f6004p == null) {
                this.f6004p = new o(this);
            }
            oVar = this.f6004p;
        }
        return oVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final q t() {
        r rVar;
        if (this.f6005q != null) {
            return this.f6005q;
        }
        synchronized (this) {
            if (this.f6005q == null) {
                this.f6005q = new r(this);
            }
            rVar = this.f6005q;
        }
        return rVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final t u() {
        u uVar;
        if (this.f6000l != null) {
            return this.f6000l;
        }
        synchronized (this) {
            if (this.f6000l == null) {
                this.f6000l = new u(this);
            }
            uVar = this.f6000l;
        }
        return uVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final x v() {
        y yVar;
        if (this.f6002n != null) {
            return this.f6002n;
        }
        synchronized (this) {
            if (this.f6002n == null) {
                this.f6002n = new y(this);
            }
            yVar = this.f6002n;
        }
        return yVar;
    }
}
