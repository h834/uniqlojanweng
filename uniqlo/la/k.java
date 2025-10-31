package la;

import android.database.sqlite.SQLiteDatabase;
import ea.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Set;
import la.p;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements p.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f22366b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ea.s f22367c;

    public /* synthetic */ k(p pVar, ea.s sVar, int i10) {
        this.f22365a = i10;
        this.f22366b = pVar;
        this.f22367c = sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8  */
    @Override // la.p.a, fq.c, ba.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        ListIterator listIterator;
        int i10 = this.f22365a;
        ea.s sVar = this.f22367c;
        p pVar = this.f22366b;
        switch (i10) {
            case 0:
                pVar.getClass();
                Long e0 = p.e0((SQLiteDatabase) obj, sVar);
                if (e0 == null) {
                    return Boolean.FALSE;
                }
                return (Boolean) p.n0(pVar.d0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{e0.toString()}), new a2.k(9));
            default:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                e eVar = pVar.f22384d;
                ArrayList i02 = pVar.i0(sQLiteDatabase, sVar, eVar.c());
                for (ba.e eVar2 : ba.e.values()) {
                    if (eVar2 != sVar.d()) {
                        int c10 = eVar.c() - i02.size();
                        if (c10 > 0) {
                            i02.addAll(pVar.i0(sQLiteDatabase, sVar.e(eVar2), c10));
                        } else {
                            HashMap hashMap = new HashMap();
                            StringBuilder sb2 = new StringBuilder("event_id IN (");
                            for (int i11 = 0; i11 < i02.size(); i11++) {
                                sb2.append(((i) i02.get(i11)).b());
                                if (i11 < i02.size() - 1) {
                                    sb2.append(',');
                                }
                            }
                            sb2.append(')');
                            p.n0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new a1.c(hashMap, 10));
                            listIterator = i02.listIterator();
                            while (listIterator.hasNext()) {
                                i iVar = (i) listIterator.next();
                                if (hashMap.containsKey(Long.valueOf(iVar.b()))) {
                                    h.a m4 = iVar.a().m();
                                    for (p.b bVar : (Set) hashMap.get(Long.valueOf(iVar.b()))) {
                                        m4.a(bVar.f22386a, bVar.f22387b);
                                    }
                                    listIterator.set(new b(iVar.b(), iVar.c(), m4.b()));
                                }
                            }
                            return i02;
                        }
                    }
                }
                HashMap hashMap2 = new HashMap();
                StringBuilder sb22 = new StringBuilder("event_id IN (");
                while (i11 < i02.size()) {
                }
                sb22.append(')');
                p.n0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb22.toString(), null, null, null, null), new a1.c(hashMap2, 10));
                listIterator = i02.listIterator();
                while (listIterator.hasNext()) {
                }
                return i02;
        }
    }
}
