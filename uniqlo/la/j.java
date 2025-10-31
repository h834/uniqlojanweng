package la;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import la.p;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements p.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22362a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f22363b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22364c;

    public /* synthetic */ j(long j10, ea.s sVar) {
        this.f22363b = j10;
        this.f22364c = sVar;
    }

    @Override // la.p.a, fq.c, ba.g
    public final Object apply(Object obj) {
        int i10 = this.f22362a;
        long j10 = this.f22363b;
        Object obj2 = this.f22364c;
        switch (i10) {
            case 0:
                p pVar = (p) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                pVar.getClass();
                String[] strArr = {String.valueOf(j10)};
                p.n0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new gl.i(pVar, 6));
                return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
            default:
                ea.s sVar = (ea.s) obj2;
                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j10));
                if (sQLiteDatabase2.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{sVar.b(), String.valueOf(oa.a.a(sVar.d()))}) < 1) {
                    contentValues.put("backend_name", sVar.b());
                    contentValues.put("priority", Integer.valueOf(oa.a.a(sVar.d())));
                    sQLiteDatabase2.insert("transport_contexts", null, contentValues);
                }
                return null;
        }
    }

    public /* synthetic */ j(p pVar, long j10) {
        this.f22364c = pVar;
        this.f22363b = j10;
    }
}
