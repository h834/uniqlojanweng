package la;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import ha.a;
import ha.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import la.p;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements p.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22368a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f22369b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22370c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22371d;

    public /* synthetic */ l(p pVar, Object obj, Object obj2, int i10) {
        this.f22368a = i10;
        this.f22369b = pVar;
        this.f22370c = obj;
        this.f22371d = obj2;
    }

    @Override // la.p.a, fq.c, ba.g
    public final Object apply(Object obj) {
        boolean z10;
        long insert;
        boolean z11;
        byte[] bArr;
        int i10 = this.f22368a;
        p pVar = this.f22369b;
        Object obj2 = this.f22371d;
        Object obj3 = this.f22370c;
        switch (i10) {
            case 0:
                ea.n nVar = (ea.n) obj3;
                ea.s sVar = (ea.s) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = pVar.d0().compileStatement("PRAGMA page_size").simpleQueryForLong() * pVar.d0().compileStatement("PRAGMA page_count").simpleQueryForLong();
                e eVar = pVar.f22384d;
                if (simpleQueryForLong >= eVar.e()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    pVar.a(1L, c.a.CACHE_FULL, nVar.k());
                    return -1L;
                }
                Long e0 = p.e0(sQLiteDatabase, sVar);
                if (e0 != null) {
                    insert = e0.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", sVar.b());
                    contentValues.put("priority", Integer.valueOf(oa.a.a(sVar.d())));
                    contentValues.put("next_request_ms", (Integer) 0);
                    if (sVar.c() != null) {
                        contentValues.put("extras", Base64.encodeToString(sVar.c(), 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int d5 = eVar.d();
                byte[] bArr2 = nVar.d().f12682b;
                if (bArr2.length <= d5) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", nVar.k());
                contentValues2.put("timestamp_ms", Long.valueOf(nVar.e()));
                contentValues2.put("uptime_ms", Long.valueOf(nVar.l()));
                contentValues2.put("payload_encoding", nVar.d().f12681a.f6676a);
                contentValues2.put("code", nVar.c());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z11));
                if (z11) {
                    bArr = bArr2;
                } else {
                    bArr = new byte[0];
                }
                contentValues2.put("payload", bArr);
                contentValues2.put("product_id", nVar.i());
                contentValues2.put("pseudonymous_id", nVar.j());
                contentValues2.put("experiment_ids_clear_blob", nVar.f());
                contentValues2.put("experiment_ids_encrypted_blob", nVar.g());
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z11) {
                    int ceil = (int) Math.ceil(bArr2.length / d5);
                    for (int i11 = 1; i11 <= ceil; i11++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i11 - 1) * d5, Math.min(i11 * d5, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i11));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(nVar.b()).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 1:
                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) obj;
                pVar.getClass();
                sQLiteDatabase2.compileStatement((String) obj3).execute();
                p.n0(sQLiteDatabase2.rawQuery((String) obj2, null), new a1.d(pVar, 10));
                sQLiteDatabase2.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                return null;
            default:
                Map map = (Map) obj3;
                a.C0209a c0209a = (a.C0209a) obj2;
                Cursor cursor = (Cursor) obj;
                pVar.getClass();
                while (cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    int i12 = cursor.getInt(1);
                    c.a aVar = c.a.REASON_UNKNOWN;
                    if (i12 != aVar.getNumber()) {
                        c.a aVar2 = c.a.MESSAGE_TOO_OLD;
                        if (i12 != aVar2.getNumber()) {
                            aVar2 = c.a.CACHE_FULL;
                            if (i12 != aVar2.getNumber()) {
                                aVar2 = c.a.PAYLOAD_TOO_BIG;
                                if (i12 != aVar2.getNumber()) {
                                    aVar2 = c.a.MAX_RETRIES_REACHED;
                                    if (i12 != aVar2.getNumber()) {
                                        aVar2 = c.a.INVALID_PAYLOD;
                                        if (i12 != aVar2.getNumber()) {
                                            aVar2 = c.a.SERVER_ERROR;
                                            if (i12 != aVar2.getNumber()) {
                                                ia.a.a(Integer.valueOf(i12), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        aVar = aVar2;
                    }
                    long j10 = cursor.getLong(2);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    ((List) map.get(string)).add(new ha.c(j10, aVar));
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i13 = ha.d.f15756c;
                    new ArrayList();
                    c0209a.f15750b.add(new ha.d((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                final long a10 = pVar.f22382b.a();
                SQLiteDatabase d02 = pVar.d0();
                d02.beginTransaction();
                try {
                    ha.f fVar = (ha.f) p.n0(d02.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new p.a() { // from class: la.o
                        @Override // la.p.a, fq.c, ba.g
                        public final Object apply(Object obj4) {
                            Cursor cursor2 = (Cursor) obj4;
                            cursor2.moveToNext();
                            return new ha.f(cursor2.getLong(0), a10);
                        }
                    });
                    d02.setTransactionSuccessful();
                    d02.endTransaction();
                    c0209a.f15749a = fVar;
                    c0209a.f15751c = new ha.b(new ha.e(pVar.d0().compileStatement("PRAGMA page_size").simpleQueryForLong() * pVar.d0().compileStatement("PRAGMA page_count").simpleQueryForLong(), e.f22358a.f22350b));
                    c0209a.f15752d = pVar.f22385e.get();
                    return new ha.a(c0209a.f15749a, Collections.unmodifiableList(c0209a.f15750b), c0209a.f15751c, c0209a.f15752d);
                } catch (Throwable th2) {
                    d02.endTransaction();
                    throw th2;
                }
        }
    }
}
