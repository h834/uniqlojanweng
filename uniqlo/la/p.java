package la;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import ha.a;
import ha.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import ma.a;

/* compiled from: SQLiteEventStore.java */
/* loaded from: classes.dex */
public final class p implements d, ma.a, c {

    /* renamed from: f, reason: collision with root package name */
    public static final ba.c f22380f = new ba.c("proto");

    /* renamed from: a, reason: collision with root package name */
    public final w f22381a;

    /* renamed from: b, reason: collision with root package name */
    public final na.a f22382b;

    /* renamed from: c, reason: collision with root package name */
    public final na.a f22383c;

    /* renamed from: d, reason: collision with root package name */
    public final e f22384d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<String> f22385e;

    /* compiled from: SQLiteEventStore.java */
    /* loaded from: classes.dex */
    public interface a<T, U> {
        U apply(T t7);
    }

    /* compiled from: SQLiteEventStore.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f22386a;

        /* renamed from: b, reason: collision with root package name */
        public final String f22387b;

        public b(String str, String str2) {
            this.f22386a = str;
            this.f22387b = str2;
        }
    }

    public p(na.a aVar, na.a aVar2, e eVar, w wVar, wr.a<String> aVar3) {
        this.f22381a = wVar;
        this.f22382b = aVar;
        this.f22383c = aVar2;
        this.f22384d = eVar;
        this.f22385e = aVar3;
    }

    public static Long e0(SQLiteDatabase sQLiteDatabase, ea.s sVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(sVar.b(), String.valueOf(oa.a.a(sVar.d()))));
        if (sVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(sVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) n0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new a2.b(13));
    }

    public static String m0(Iterable<i> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<i> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().b());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static <T> T n0(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // la.c
    public final ha.a C() {
        int i10 = ha.a.f15744e;
        a.C0209a c0209a = new a.C0209a();
        HashMap hashMap = new HashMap();
        SQLiteDatabase d02 = d0();
        d02.beginTransaction();
        try {
            ha.a aVar = (ha.a) n0(d02.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new l(this, hashMap, c0209a, 2));
            d02.setTransactionSuccessful();
            return aVar;
        } finally {
            d02.endTransaction();
        }
    }

    @Override // la.d
    public final Iterable<ea.s> D() {
        return (Iterable) h0(new a2.j(13));
    }

    @Override // la.d
    public final Iterable<i> G(ea.s sVar) {
        return (Iterable) h0(new k(this, sVar, 1));
    }

    @Override // la.d
    public final la.b I(ea.s sVar, ea.n nVar) {
        int i10 = 0;
        Object[] objArr = {sVar.d(), nVar.k(), sVar.b()};
        String c10 = ia.a.c("SQLiteEventStore");
        if (Log.isLoggable(c10, 3)) {
            Log.d(c10, String.format("Storing event with priority=%s, name=%s for destination %s", objArr));
        }
        long longValue = ((Long) h0(new l(this, nVar, sVar, i10))).longValue();
        if (longValue < 1) {
            return null;
        }
        return new la.b(longValue, sVar, nVar);
    }

    @Override // ma.a
    public final <T> T M(a.InterfaceC0310a<T> interfaceC0310a) {
        SQLiteDatabase d02 = d0();
        na.a aVar = this.f22383c;
        long a10 = aVar.a();
        while (true) {
            try {
                d02.beginTransaction();
                try {
                    T execute = interfaceC0310a.execute();
                    d02.setTransactionSuccessful();
                    return execute;
                } finally {
                    d02.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.a() < this.f22384d.a() + a10) {
                    SystemClock.sleep(50L);
                } else {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e10);
                }
            }
        }
    }

    @Override // la.c
    public final void a(final long j10, final c.a aVar, final String str) {
        h0(new a() { // from class: la.m
            @Override // la.p.a, fq.c, ba.g
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                String str2 = str;
                c.a aVar2 = aVar;
                boolean booleanValue = ((Boolean) p.n0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(aVar2.getNumber())}), new a2.c(12))).booleanValue();
                long j11 = j10;
                if (!booleanValue) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str2);
                    contentValues.put("reason", Integer.valueOf(aVar2.getNumber()));
                    contentValues.put("events_dropped_count", Long.valueOf(j11));
                    sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                } else {
                    sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j11 + " WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(aVar2.getNumber())});
                }
                return null;
            }
        });
    }

    @Override // la.d
    public final int b() {
        return ((Integer) h0(new j(this, this.f22382b.a() - this.f22384d.b()))).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f22381a.close();
    }

    public final SQLiteDatabase d0() {
        Object apply;
        w wVar = this.f22381a;
        Objects.requireNonNull(wVar);
        a2.b bVar = new a2.b(11);
        na.a aVar = this.f22383c;
        long a10 = aVar.a();
        while (true) {
            try {
                apply = wVar.getWritableDatabase();
                break;
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.a() >= this.f22384d.a() + a10) {
                    apply = bVar.apply(e10);
                    break;
                }
                SystemClock.sleep(50L);
            }
        }
        return (SQLiteDatabase) apply;
    }

    @Override // la.c
    public final void h() {
        h0(new a1.b(this, 5));
    }

    public final <T> T h0(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase d02 = d0();
        d02.beginTransaction();
        try {
            T apply = aVar.apply(d02);
            d02.setTransactionSuccessful();
            return apply;
        } finally {
            d02.endTransaction();
        }
    }

    public final ArrayList i0(SQLiteDatabase sQLiteDatabase, ea.s sVar, int i10) {
        ArrayList arrayList = new ArrayList();
        Long e0 = e0(sQLiteDatabase, sVar);
        if (e0 == null) {
            return arrayList;
        }
        n0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{e0.toString()}, null, null, null, String.valueOf(i10)), new i2.q(2, this, arrayList, sVar));
        return arrayList;
    }

    @Override // la.d
    public final void j(Iterable<i> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        d0().compileStatement("DELETE FROM events WHERE _id in " + m0(iterable)).execute();
    }

    @Override // la.d
    public final void l(long j10, ea.s sVar) {
        h0(new j(j10, sVar));
    }

    @Override // la.d
    public final boolean l0(ea.s sVar) {
        return ((Boolean) h0(new k(this, sVar, 0))).booleanValue();
    }

    @Override // la.d
    public final void v0(Iterable<i> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        h0(new l(this, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m0(iterable), "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", 1));
    }

    @Override // la.d
    public final long x(ea.s sVar) {
        return ((Long) n0(d0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{sVar.b(), String.valueOf(oa.a.a(sVar.d()))}), new a2.c(11))).longValue();
    }
}
