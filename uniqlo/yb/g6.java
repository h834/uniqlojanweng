package yb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zzoe;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w.g;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class g6 extends o5 {

    /* renamed from: e, reason: collision with root package name */
    public String f36969e;

    /* renamed from: f, reason: collision with root package name */
    public HashSet f36970f;

    /* renamed from: i, reason: collision with root package name */
    public w.b f36971i;

    /* renamed from: p, reason: collision with root package name */
    public Long f36972p;

    /* renamed from: q, reason: collision with root package name */
    public Long f36973q;

    public g6(s5 s5Var) {
        super(s5Var);
    }

    @Override // yb.o5
    public final boolean o() {
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:1|(2:2|(2:4|(2:6|7)(1:303))(2:304|305))|8|(1:302)(1:12)|13|(1:301)(1:17)|(3:19|20|21)|25|(6:28|29|30|31|32|(2:34|35)(8:(7:36|37|38|39|(3:41|(1:43)|44)|45|(1:48)(1:47))|49|50|51|52|53|54|(7:56|57|58|59|(5:61|(12:63|64|65|66|67|(6:69|70|71|72|(3:74|(6:77|(1:109)(2:81|(7:83|(4:86|(2:88|89)(1:91)|90|84)|92|93|(4:96|(3:98|99|100)(1:102)|101|94)|103|104)(2:108|107))|105|106|107|75)|110)|111)|(7:202|203|204|205|206|(1:208)|209)|212|71|72|(0)|111)(1:236)|112|(10:115|(3:119|(4:122|(5:124|125|(1:127)(1:131)|128|129)(1:132)|130|120)|133)|134|(3:138|(4:141|(2:148|149)(2:145|146)|147|139)|150)|151|(3:153|(6:156|(2:158|(3:160|(2:162|163)(1:165)|164))|166|(0)(0)|164|154)|167)|168|(3:177|(8:180|(1:182)|183|(1:185)|186|(3:188|189|190)(1:192)|191|178)|193)|194|113)|200)|237|(2:247|248)(2:241|(2:243|244)(2:245|246)))(9:249|(6:250|251|252|253|254|(1:257)(1:256))|258|59|(0)|237|(1:239)|247|248)))|300|50|51|52|53|54|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x01eb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0215, code lost:
    
        r3.zzj().f37404i.c("Database error querying filter results. appId", yb.w0.o(r4), r0);
        r0 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0228, code lost:
    
        if (r2 != null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x022a, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0213, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0214, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x020f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0210, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04ea A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01c3 A[Catch: SQLiteException -> 0x01eb, all -> 0x05ba, TRY_ENTER, TryCatch #10 {all -> 0x05ba, blocks: (B:54:0x01b5, B:56:0x01bb, B:249:0x01c3, B:250:0x01c9, B:252:0x01d1, B:253:0x01e3, B:254:0x0201, B:261:0x01ee, B:264:0x0215), top: B:51:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bb A[Catch: SQLiteException -> 0x01eb, all -> 0x05ba, TRY_LEAVE, TryCatch #10 {all -> 0x05ba, blocks: (B:54:0x01b5, B:56:0x01bb, B:249:0x01c3, B:250:0x01c9, B:252:0x01d1, B:253:0x01e3, B:254:0x0201, B:261:0x01ee, B:264:0x0215), top: B:51:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList p(String str, List list, List list2, Long l10, Long l11, boolean z10) {
        int i10;
        int i11;
        boolean z11;
        Map map;
        Cursor cursor;
        Map map2;
        Map map3;
        Iterator it;
        List<zzfo.zzb> list3;
        boolean z12;
        Map map4;
        Cursor cursor2;
        Cursor cursor3;
        Map emptyMap;
        Map map5;
        Iterator it2;
        Cursor cursor4;
        Cursor cursor5;
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.j(list);
        com.google.android.gms.common.internal.r.j(list2);
        this.f36969e = str;
        this.f36970f = new HashSet();
        this.f36971i = new w.b();
        this.f36972p = l10;
        this.f36973q = l11;
        Iterator it3 = list.iterator();
        while (true) {
            i10 = 0;
            i11 = 1;
            if (!it3.hasNext()) {
                z11 = false;
                break;
            }
            if ("_s".equals(((zzfy.zzf) it3.next()).zzg())) {
                z11 = true;
                break;
            }
        }
        boolean z13 = zzoe.zza() && e().v(this.f36969e, b0.f36815o0);
        boolean z14 = zzoe.zza() && e().v(this.f36969e, b0.f36813n0);
        if (z11) {
            j k10 = k();
            String str2 = this.f36969e;
            k10.m();
            k10.i();
            com.google.android.gms.common.internal.r.f(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                k10.q().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e10) {
                k10.zzj().f37404i.c("Error resetting session-scoped event counts. appId", w0.o(str2), e10);
            }
        }
        Map emptyMap2 = Collections.emptyMap();
        boolean z15 = false;
        try {
            if (z14 && z13) {
                j k11 = k();
                String str3 = this.f36969e;
                com.google.android.gms.common.internal.r.f(str3);
                w.b bVar = new w.b();
                try {
                    cursor5 = k11.q().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str3}, null, null, null);
                    try {
                    } catch (SQLiteException e11) {
                        e = e11;
                        try {
                            k11.zzj().f37404i.c("Database error querying filters. appId", w0.o(str3), e);
                            emptyMap2 = Collections.emptyMap();
                            if (cursor5 != null) {
                                cursor5.close();
                            }
                            map = emptyMap2;
                            j k12 = k();
                            String str4 = this.f36969e;
                            k12.m();
                            k12.i();
                            com.google.android.gms.common.internal.r.f(str4);
                            cursor = k12.q().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str4}, null, null, null);
                            if (!cursor.moveToFirst()) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor4 = cursor5;
                            cursor5 = cursor4;
                            if (cursor5 != null) {
                                cursor5.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (cursor5 != null) {
                        }
                        throw th;
                    }
                } catch (SQLiteException e12) {
                    e = e12;
                    cursor5 = null;
                } catch (Throwable th4) {
                    th = th4;
                    cursor4 = null;
                    cursor5 = cursor4;
                    if (cursor5 != null) {
                    }
                    throw th;
                }
                if (!cursor5.moveToFirst()) {
                    emptyMap2 = Collections.emptyMap();
                    cursor5.close();
                } else {
                    while (true) {
                        try {
                            zzfo.zzb zzbVar = (zzfo.zzb) ((zzjt) ((zzfo.zzb.zza) a6.w(zzfo.zzb.zzc(), cursor5.getBlob(1))).zzai());
                            if (zzbVar.zzk()) {
                                int i12 = cursor5.getInt(i10);
                                List list4 = (List) bVar.getOrDefault(Integer.valueOf(i12), z15);
                                if (list4 == null) {
                                    list4 = new ArrayList();
                                    bVar.put(Integer.valueOf(i12), list4);
                                }
                                list4.add(zzbVar);
                            }
                        } catch (IOException e13) {
                            k11.zzj().f37404i.c("Failed to merge filter. appId", w0.o(str3), e13);
                        }
                        if (!cursor5.moveToNext()) {
                            break;
                        }
                        z15 = false;
                        i10 = 0;
                    }
                    cursor5.close();
                    map = bVar;
                    j k122 = k();
                    String str42 = this.f36969e;
                    k122.m();
                    k122.i();
                    com.google.android.gms.common.internal.r.f(str42);
                    cursor = k122.q().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str42}, null, null, null);
                    if (!cursor.moveToFirst()) {
                        Map emptyMap3 = Collections.emptyMap();
                        cursor.close();
                        map2 = emptyMap3;
                        if (!map2.isEmpty()) {
                            HashSet hashSet = new HashSet(map2.keySet());
                            if (z11) {
                                String str5 = this.f36969e;
                                j k13 = k();
                                String str6 = this.f36969e;
                                k13.m();
                                k13.i();
                                com.google.android.gms.common.internal.r.f(str6);
                                w.b bVar2 = new w.b();
                                try {
                                    cursor3 = k13.q().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                    try {
                                        try {
                                        } catch (Throwable th5) {
                                            th = th5;
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e14) {
                                        e = e14;
                                    }
                                } catch (SQLiteException e15) {
                                    e = e15;
                                    cursor3 = null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    cursor2 = null;
                                    cursor3 = cursor2;
                                    if (cursor3 != null) {
                                    }
                                    throw th;
                                }
                                if (!cursor3.moveToFirst()) {
                                    Map emptyMap4 = Collections.emptyMap();
                                    cursor3.close();
                                    emptyMap = emptyMap4;
                                    com.google.android.gms.common.internal.r.f(str5);
                                    w.b bVar3 = new w.b();
                                    if (!map2.isEmpty()) {
                                        Iterator it4 = map2.keySet().iterator();
                                        Map map6 = emptyMap;
                                        while (it4.hasNext()) {
                                            int intValue = ((Integer) it4.next()).intValue();
                                            zzfy.zzm zzmVar = (zzfy.zzm) map2.get(Integer.valueOf(intValue));
                                            List<Integer> list5 = (List) map6.get(Integer.valueOf(intValue));
                                            if (list5 != null && !list5.isEmpty()) {
                                                List<Long> B = j().B(zzmVar.zzi(), list5);
                                                if (B.isEmpty()) {
                                                    map6 = map6;
                                                } else {
                                                    zzfy.zzm.zza zzb = zzmVar.zzcd().zzb().zzb(B);
                                                    map5 = map6;
                                                    zzb.zzd().zzd(j().B(zzmVar.zzk(), list5));
                                                    ArrayList arrayList = new ArrayList();
                                                    Iterator<zzfy.zze> it5 = zzmVar.zzh().iterator();
                                                    while (it5.hasNext()) {
                                                        Iterator it6 = it4;
                                                        zzfy.zze next = it5.next();
                                                        Iterator<zzfy.zze> it7 = it5;
                                                        if (!list5.contains(Integer.valueOf(next.zza()))) {
                                                            arrayList.add(next);
                                                        }
                                                        it4 = it6;
                                                        it5 = it7;
                                                    }
                                                    it2 = it4;
                                                    zzb.zza().zza(arrayList);
                                                    ArrayList arrayList2 = new ArrayList();
                                                    for (zzfy.zzn zznVar : zzmVar.zzj()) {
                                                        if (!list5.contains(Integer.valueOf(zznVar.zzb()))) {
                                                            arrayList2.add(zznVar);
                                                        }
                                                    }
                                                    zzb.zzc().zzc(arrayList2);
                                                    bVar3.put(Integer.valueOf(intValue), (zzfy.zzm) ((zzjt) zzb.zzai()));
                                                }
                                            } else {
                                                map5 = map6;
                                                it2 = it4;
                                                bVar3.put(Integer.valueOf(intValue), zzmVar);
                                            }
                                            map6 = map5;
                                            it4 = it2;
                                            map6 = map6;
                                        }
                                    }
                                    map3 = bVar3;
                                }
                                do {
                                    int i13 = cursor3.getInt(0);
                                    try {
                                        List list6 = (List) bVar2.getOrDefault(Integer.valueOf(i13), null);
                                        if (list6 == null) {
                                            list6 = new ArrayList();
                                            bVar2.put(Integer.valueOf(i13), list6);
                                        }
                                        list6.add(Integer.valueOf(cursor3.getInt(1)));
                                    } catch (SQLiteException e16) {
                                        e = e16;
                                        try {
                                            k13.zzj().f37404i.c("Database error querying scoped filters. appId", w0.o(str6), e);
                                            emptyMap = Collections.emptyMap();
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            com.google.android.gms.common.internal.r.f(str5);
                                            w.b bVar32 = new w.b();
                                            if (!map2.isEmpty()) {
                                            }
                                            map3 = bVar32;
                                            it = hashSet.iterator();
                                            while (it.hasNext()) {
                                            }
                                            if (!zznm.zza()) {
                                            }
                                            s(list, true);
                                            r(list2);
                                            return t();
                                        } catch (Throwable th7) {
                                            th = th7;
                                            cursor2 = cursor3;
                                            cursor3 = cursor2;
                                            if (cursor3 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                } while (cursor3.moveToNext());
                                cursor3.close();
                                emptyMap = bVar2;
                                com.google.android.gms.common.internal.r.f(str5);
                                w.b bVar322 = new w.b();
                                if (!map2.isEmpty()) {
                                }
                                map3 = bVar322;
                            } else {
                                map3 = map2;
                            }
                            it = hashSet.iterator();
                            while (it.hasNext()) {
                                int intValue2 = ((Integer) it.next()).intValue();
                                zzfy.zzm zzmVar2 = (zzfy.zzm) map3.get(Integer.valueOf(intValue2));
                                BitSet bitSet = new BitSet();
                                BitSet bitSet2 = new BitSet();
                                w.b bVar4 = new w.b();
                                if (zzmVar2 != null && zzmVar2.zza() != 0) {
                                    for (zzfy.zze zzeVar : zzmVar2.zzh()) {
                                        if (zzeVar.zzf()) {
                                            bVar4.put(Integer.valueOf(zzeVar.zza()), zzeVar.zze() ? Long.valueOf(zzeVar.zzb()) : null);
                                        }
                                    }
                                }
                                w.b bVar5 = new w.b();
                                if (zzmVar2 != null && zzmVar2.zzc() != 0) {
                                    for (zzfy.zzn zznVar2 : zzmVar2.zzj()) {
                                        if (!zznVar2.zzf() || zznVar2.zza() <= 0) {
                                            map4 = map3;
                                        } else {
                                            map4 = map3;
                                            bVar5.put(Integer.valueOf(zznVar2.zzb()), Long.valueOf(zznVar2.zza(zznVar2.zza() - 1)));
                                        }
                                        map3 = map4;
                                    }
                                }
                                Map map7 = map3;
                                if (zzmVar2 != null) {
                                    for (int i14 = 0; i14 < (zzmVar2.zzd() << 6); i14++) {
                                        if (a6.O(i14, zzmVar2.zzk())) {
                                            zzj().f37411w.c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(intValue2), Integer.valueOf(i14));
                                            bitSet2.set(i14);
                                            if (a6.O(i14, zzmVar2.zzi())) {
                                                bitSet.set(i14);
                                                z12 = true;
                                                if (z12) {
                                                    bVar4.remove(Integer.valueOf(i14));
                                                }
                                            }
                                        }
                                        z12 = false;
                                        if (z12) {
                                        }
                                    }
                                }
                                zzfy.zzm zzmVar3 = (zzfy.zzm) map2.get(Integer.valueOf(intValue2));
                                if (z14 && z13 && (list3 = (List) map.get(Integer.valueOf(intValue2))) != null && this.f36973q != null && this.f36972p != null) {
                                    for (zzfo.zzb zzbVar2 : list3) {
                                        int zzb2 = zzbVar2.zzb();
                                        long longValue = this.f36973q.longValue() / 1000;
                                        if (zzbVar2.zzi()) {
                                            longValue = this.f36972p.longValue() / 1000;
                                        }
                                        if (bVar4.containsKey(Integer.valueOf(zzb2))) {
                                            bVar4.put(Integer.valueOf(zzb2), Long.valueOf(longValue));
                                        }
                                        if (bVar5.containsKey(Integer.valueOf(zzb2))) {
                                            bVar5.put(Integer.valueOf(zzb2), Long.valueOf(longValue));
                                        }
                                    }
                                }
                                this.f36971i.put(Integer.valueOf(intValue2), new i6(this, this.f36969e, zzmVar3, bitSet, bitSet2, bVar4, bVar5));
                                map3 = map7;
                            }
                        }
                        if (!zznm.zza() && e().v(null, b0.X0)) {
                            s(list, z10);
                            if (z10) {
                                return new ArrayList();
                            }
                            r(list2);
                            return t();
                        }
                        s(list, true);
                        r(list2);
                        return t();
                    }
                    w.b bVar6 = new w.b();
                    int i15 = 0;
                    while (true) {
                        int i16 = cursor.getInt(i15);
                        try {
                            bVar6.put(Integer.valueOf(i16), (zzfy.zzm) ((zzjt) ((zzfy.zzm.zza) a6.w(zzfy.zzm.zze(), cursor.getBlob(i11))).zzai()));
                        } catch (IOException e17) {
                            k122.zzj().f37404i.d("Failed to merge filter results. appId, audienceId, error", w0.o(str42), Integer.valueOf(i16), e17);
                        }
                        if (!cursor.moveToNext()) {
                            break;
                        }
                        i15 = 0;
                        i11 = 1;
                    }
                    cursor.close();
                    map2 = bVar6;
                    if (!map2.isEmpty()) {
                    }
                    if (!zznm.zza()) {
                    }
                    s(list, true);
                    r(list2);
                    return t();
                }
            }
            cursor = k122.q().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str42}, null, null, null);
            if (!cursor.moveToFirst()) {
            }
        } catch (Throwable th8) {
            th = th8;
            SQLiteCursor sQLiteCursor = "audience_id";
            if (sQLiteCursor != 0) {
                sQLiteCursor.close();
            }
            throw th;
        }
        map = emptyMap2;
        j k1222 = k();
        String str422 = this.f36969e;
        k1222.m();
        k1222.i();
        com.google.android.gms.common.internal.r.f(str422);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final i6 q(Integer num) {
        if (this.f36971i.containsKey(num)) {
            return (i6) this.f36971i.getOrDefault(num, null);
        }
        i6 i6Var = new i6(this, this.f36969e);
        this.f36971i.put(num, i6Var);
        return i6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x041d A[LOOP:3: B:56:0x013e->B:96:0x041d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0438 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(List<zzfy.zzo> list) {
        Iterator it;
        int i10;
        Iterator it2;
        w.b bVar;
        Iterator<zzfy.zzo> it3;
        Map map;
        g6 g6Var;
        zzfo.zze zzeVar;
        Integer num;
        boolean z10;
        boolean z11;
        boolean z12;
        Boolean b9;
        Boolean bool;
        Boolean bool2;
        Object obj;
        boolean z13;
        Boolean bool3;
        Integer num2;
        Cursor cursor;
        Map emptyMap;
        g6 g6Var2 = this;
        if (list.isEmpty()) {
            return;
        }
        w.b bVar2 = new w.b();
        Iterator<zzfy.zzo> it4 = list.iterator();
        g6 g6Var3 = g6Var2;
        while (it4.hasNext()) {
            zzfy.zzo next = it4.next();
            String zzg = next.zzg();
            Map map2 = (Map) bVar2.getOrDefault(zzg, null);
            boolean z14 = true;
            int i11 = 0;
            if (map2 == null) {
                j k10 = k();
                String str = g6Var3.f36969e;
                k10.m();
                k10.i();
                com.google.android.gms.common.internal.r.f(str);
                com.google.android.gms.common.internal.r.f(zzg);
                w.b bVar3 = new w.b();
                try {
                    cursor = k10.q().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, zzg}, null, null, null);
                    try {
                        try {
                        } catch (SQLiteException e10) {
                            e = e10;
                            k10.zzj().f37404i.c("Database error querying filters. appId", w0.o(str), e);
                            emptyMap = Collections.emptyMap();
                            if (cursor != null) {
                                cursor.close();
                            }
                            map2 = emptyMap;
                            bVar2.put(zzg, map2);
                            it = map2.keySet().iterator();
                            i10 = 2;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                i10 = 2;
                                z14 = true;
                                i11 = 0;
                                it = it2;
                                g6Var2 = g6Var;
                                bVar2 = bVar;
                                it4 = it3;
                                map2 = map;
                            }
                            g6Var2 = g6Var2;
                            bVar2 = bVar2;
                            it4 = it4;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    cursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
                if (!cursor.moveToFirst()) {
                    emptyMap = Collections.emptyMap();
                    cursor.close();
                    map2 = emptyMap;
                    bVar2.put(zzg, map2);
                } else {
                    boolean z15 = false;
                    while (true) {
                        try {
                            zzfo.zze zzeVar2 = (zzfo.zze) ((zzjt) ((zzfo.zze.zza) a6.w(zzfo.zze.zzc(), cursor.getBlob(1))).zzai());
                            int i12 = cursor.getInt(0);
                            List list2 = (List) bVar3.getOrDefault(Integer.valueOf(i12), z15);
                            if (list2 == null) {
                                list2 = new ArrayList();
                                bVar3.put(Integer.valueOf(i12), list2);
                            }
                            list2.add(zzeVar2);
                        } catch (IOException e12) {
                            k10.zzj().f37404i.c("Failed to merge filter", w0.o(str), e12);
                        }
                        if (!cursor.moveToNext()) {
                            break;
                        } else {
                            z15 = false;
                        }
                    }
                    cursor.close();
                    map2 = bVar3;
                    bVar2.put(zzg, map2);
                }
            }
            it = map2.keySet().iterator();
            i10 = 2;
            while (true) {
                if (!it.hasNext()) {
                    int intValue = ((Integer) it.next()).intValue();
                    if (g6Var3.f36970f.contains(Integer.valueOf(intValue))) {
                        zzj().f37411w.b("Skipping failed audience ID", Integer.valueOf(intValue));
                        break;
                    }
                    Iterator it5 = ((List) map2.get(Integer.valueOf(intValue))).iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            zzeVar = (zzfo.zze) it5.next();
                            if (zzj().q(i10)) {
                                w0 zzj = zzj();
                                Integer valueOf = Integer.valueOf(intValue);
                                if (zzeVar.zzi()) {
                                    num2 = Integer.valueOf(zzeVar.zza());
                                } else {
                                    num2 = null;
                                }
                                zzj.f37411w.d("Evaluating filter. audience, filter, property", valueOf, num2, f().g(zzeVar.zze()));
                                w0 zzj2 = zzj();
                                a6 j10 = j();
                                StringBuilder o10 = a0.a.o("\nproperty_filter {\n");
                                if (zzeVar.zzi()) {
                                    a6.L(o10, i11, "filter_id", Integer.valueOf(zzeVar.zza()));
                                }
                                a6.L(o10, i11, "property_name", j10.f().g(zzeVar.zze()));
                                it2 = it;
                                String y10 = a6.y(zzeVar.zzf(), zzeVar.zzg(), zzeVar.zzh());
                                if (!y10.isEmpty()) {
                                    a6.L(o10, i11, "filter_type", y10);
                                }
                                j10.J(o10, 1, zzeVar.zzb());
                                o10.append("}\n");
                                zzj2.f37411w.b("Filter definition", o10.toString());
                            } else {
                                it2 = it;
                            }
                            if (!zzeVar.zzi() || zzeVar.zza() > 256) {
                                break;
                            }
                            String str2 = g6Var3.f36969e;
                            l6 l6Var = new l6(g6Var3, str2, intValue, zzeVar);
                            Long l10 = g6Var3.f36972p;
                            Long l11 = g6Var3.f36973q;
                            int zza = zzeVar.zza();
                            Integer num3 = null;
                            i6 i6Var = (i6) g6Var3.f36971i.getOrDefault(Integer.valueOf(intValue), null);
                            if (i6Var == null) {
                                z10 = false;
                            } else {
                                z10 = i6Var.f37023d.get(zza);
                            }
                            if (zzoe.zza() && e().v(str2, b0.f36811m0)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            boolean zzf = zzeVar.zzf();
                            boolean zzg2 = zzeVar.zzg();
                            boolean zzh = zzeVar.zzh();
                            if (!zzf && !zzg2 && !zzh) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            if (z10 && !z12) {
                                w0 zzj3 = zzj();
                                Integer valueOf2 = Integer.valueOf(intValue);
                                if (zzeVar.zzi()) {
                                    num3 = Integer.valueOf(zzeVar.zza());
                                }
                                zzj3.f37411w.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf2, num3);
                                bVar = bVar2;
                                it3 = it4;
                                map = map2;
                            } else {
                                zzfo.zzc zzb = zzeVar.zzb();
                                boolean zzf2 = zzb.zzf();
                                if (next.zzk()) {
                                    if (!zzb.zzh()) {
                                        bVar = bVar2;
                                        zzj().f37407r.b("No number filter for long property. property", f().g(next.zzg()));
                                        it3 = it4;
                                        map = map2;
                                        b9 = null;
                                        w0 zzj4 = zzj();
                                        if (b9 != null) {
                                            obj = "null";
                                        } else {
                                            obj = b9;
                                        }
                                        zzj4.f37411w.b("Property filter result", obj);
                                        if (b9 != null) {
                                            z13 = false;
                                            z14 = z13;
                                            if (!z14) {
                                                q(Integer.valueOf(intValue)).a(l6Var);
                                                i10 = 2;
                                                i11 = 0;
                                                it = it2;
                                                g6Var2 = this;
                                                g6Var3 = g6Var2;
                                                bVar2 = bVar;
                                                it4 = it3;
                                                map2 = map;
                                            } else {
                                                g6Var = this;
                                                g6Var.f36970f.add(Integer.valueOf(intValue));
                                                g6Var3 = g6Var;
                                                break;
                                            }
                                        } else {
                                            l6Var.f36774a = Boolean.TRUE;
                                            if (!zzh || b9.booleanValue()) {
                                                if (!z10 || zzeVar.zzf()) {
                                                    l6Var.f36775b = b9;
                                                }
                                                if (b9.booleanValue() && z12 && next.zzl()) {
                                                    long zzd = next.zzd();
                                                    if (l10 != null) {
                                                        zzd = l10.longValue();
                                                    }
                                                    if (z11 && zzeVar.zzf() && !zzeVar.zzg() && l11 != null) {
                                                        zzd = l11.longValue();
                                                    }
                                                    if (zzeVar.zzg()) {
                                                        l6Var.f36777d = Long.valueOf(zzd);
                                                    } else {
                                                        l6Var.f36776c = Long.valueOf(zzd);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        bVar = bVar2;
                                        it3 = it4;
                                        map = map2;
                                        try {
                                            bool3 = b.d(new BigDecimal(next.zzc()), zzb.zzc(), 0.0d);
                                        } catch (NumberFormatException unused) {
                                            bool3 = null;
                                        }
                                        b9 = b.b(bool3, zzf2);
                                        w0 zzj42 = zzj();
                                        if (b9 != null) {
                                        }
                                        zzj42.f37411w.b("Property filter result", obj);
                                        if (b9 != null) {
                                        }
                                    }
                                } else {
                                    bVar = bVar2;
                                    it3 = it4;
                                    map = map2;
                                    if (next.zzi()) {
                                        if (!zzb.zzh()) {
                                            zzj().f37407r.b("No number filter for double property. property", f().g(next.zzg()));
                                            b9 = null;
                                            w0 zzj422 = zzj();
                                            if (b9 != null) {
                                            }
                                            zzj422.f37411w.b("Property filter result", obj);
                                            if (b9 != null) {
                                            }
                                        } else {
                                            double zza2 = next.zza();
                                            try {
                                                bool2 = b.d(new BigDecimal(zza2), zzb.zzc(), Math.ulp(zza2));
                                            } catch (NumberFormatException unused2) {
                                                bool2 = null;
                                            }
                                            b9 = b.b(bool2, zzf2);
                                            w0 zzj4222 = zzj();
                                            if (b9 != null) {
                                            }
                                            zzj4222.f37411w.b("Property filter result", obj);
                                            if (b9 != null) {
                                            }
                                        }
                                    } else {
                                        if (next.zzm()) {
                                            if (!zzb.zzj()) {
                                                if (!zzb.zzh()) {
                                                    zzj().f37407r.b("No string or number filter defined. property", f().g(next.zzg()));
                                                } else if (a6.R(next.zzh())) {
                                                    String zzh2 = next.zzh();
                                                    zzfo.zzd zzc = zzb.zzc();
                                                    if (a6.R(zzh2)) {
                                                        try {
                                                            bool = b.d(new BigDecimal(zzh2), zzc, 0.0d);
                                                        } catch (NumberFormatException unused3) {
                                                            bool = null;
                                                        }
                                                        b9 = b.b(bool, zzf2);
                                                    }
                                                    bool = null;
                                                    b9 = b.b(bool, zzf2);
                                                } else {
                                                    zzj().f37407r.c("Invalid user property value for Numeric number filter. property, value", f().g(next.zzg()), next.zzh());
                                                }
                                            } else {
                                                b9 = b.b(b.c(next.zzh(), zzb.zzd(), zzj()), zzf2);
                                            }
                                            w0 zzj42222 = zzj();
                                            if (b9 != null) {
                                            }
                                            zzj42222.f37411w.b("Property filter result", obj);
                                            if (b9 != null) {
                                            }
                                        } else {
                                            zzj().f37407r.b("User property has no value, property", f().g(next.zzg()));
                                        }
                                        b9 = null;
                                        w0 zzj422222 = zzj();
                                        if (b9 != null) {
                                        }
                                        zzj422222.f37411w.b("Property filter result", obj);
                                        if (b9 != null) {
                                        }
                                    }
                                }
                            }
                            z13 = true;
                            z14 = z13;
                            if (!z14) {
                            }
                        } else {
                            it2 = it;
                            bVar = bVar2;
                            it3 = it4;
                            map = map2;
                            g6Var = g6Var2;
                            break;
                        }
                    }
                    bVar = bVar2;
                    it3 = it4;
                    map = map2;
                    g6Var = g6Var2;
                    w0 zzj5 = zzj();
                    x0 o11 = w0.o(g6Var3.f36969e);
                    if (zzeVar.zzi()) {
                        num = Integer.valueOf(zzeVar.zza());
                    } else {
                        num = null;
                    }
                    zzj5.f37407r.c("Invalid property filter ID. appId, id", o11, String.valueOf(num));
                    z14 = false;
                    if (!z14) {
                        g6Var3.f36970f.add(Integer.valueOf(intValue));
                    }
                    i10 = 2;
                    z14 = true;
                    i11 = 0;
                    it = it2;
                    g6Var2 = g6Var;
                    bVar2 = bVar;
                    it4 = it3;
                    map2 = map;
                }
            }
            g6Var2 = g6Var2;
            bVar2 = bVar2;
            it4 = it4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x085f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x02fa, code lost:
    
        if (r54 != false) goto L121;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x08fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x08e0 A[LOOP:2: B:48:0x0435->B:99:0x08e0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(List<zzfy.zzf> list, boolean z10) {
        boolean z11;
        boolean z12;
        Iterator<zzfy.zzf> it;
        Long l10;
        zzfy.zzf zzfVar;
        w.b bVar;
        zzfy.zzf zzfVar2;
        v vVar;
        boolean z13;
        Iterator it2;
        Map map;
        w.b bVar2;
        Iterator it3;
        Long l11;
        long j10;
        v vVar2;
        boolean z14;
        boolean z15;
        long j11;
        Iterator it4;
        Long l12;
        Long l13;
        boolean z16;
        boolean z17;
        boolean z18;
        Boolean bool;
        boolean z19;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Long l14;
        Double d5;
        Object obj;
        Long l15;
        Long l16;
        Boolean bool5;
        Integer num;
        Integer num2;
        int i10;
        Cursor cursor;
        Cursor cursor2;
        zzfy.zzf zzfVar3;
        Long l17;
        Cursor cursor3;
        Pair pair;
        Object obj2;
        String str;
        if (list.isEmpty()) {
            return;
        }
        w.b bVar3 = new w.b();
        Iterator<zzfy.zzf> it5 = list.iterator();
        long j12 = 0;
        Long l18 = null;
        zzfy.zzf zzfVar4 = null;
        while (it5.hasNext()) {
            zzfy.zzf next = it5.next();
            String str2 = this.f36969e;
            String zzg = next.zzg();
            List<zzfy.zzh> zzh = next.zzh();
            j();
            Long l19 = (Long) a6.Q(next, "_eid");
            if (l19 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 && zzg.equals("_ep")) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                com.google.android.gms.common.internal.r.j(l19);
                j();
                String str3 = (String) a6.Q(next, "_en");
                if (TextUtils.isEmpty(str3)) {
                    zzj().f37405p.b("Extra parameter without an event name. eventId", l19);
                    it = it5;
                    zzfVar3 = zzfVar4;
                    l17 = l18;
                } else {
                    if (zzfVar4 != null && l18 != null && l19.longValue() == l18.longValue()) {
                        it = it5;
                    } else {
                        j k10 = k();
                        k10.i();
                        k10.m();
                        try {
                            try {
                                it = it5;
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = null;
                            }
                            try {
                                cursor3 = k10.q().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str2, String.valueOf(l19)});
                                try {
                                    try {
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                        zzfVar3 = zzfVar4;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                                zzfVar3 = zzfVar4;
                                l17 = l18;
                                cursor3 = null;
                                k10.zzj().f37404i.b("Error selecting main event", e);
                                if (cursor3 != null) {
                                }
                                pair = null;
                                if (pair == null) {
                                }
                                zzj().f37405p.c("Extra parameter without existing main event. eventName, eventId", str3, l19);
                                zzfVar = null;
                                zzfVar4 = zzfVar3;
                                l18 = l17;
                                if (zzfVar != null) {
                                }
                                bVar = bVar3;
                                zzfVar2 = zzfVar4;
                                it5 = it;
                                zzfVar4 = zzfVar2;
                                bVar3 = bVar;
                                l18 = l18;
                                j12 = j12;
                            }
                        } catch (SQLiteException e12) {
                            e = e12;
                            it = it5;
                        }
                        if (!cursor3.moveToFirst()) {
                            k10.zzj().f37411w.a("Main event not found");
                            cursor3.close();
                            zzfVar3 = zzfVar4;
                            l17 = l18;
                        } else {
                            zzfVar3 = zzfVar4;
                            try {
                                try {
                                    pair = Pair.create((zzfy.zzf) ((zzjt) ((zzfy.zzf.zza) a6.w(zzfy.zzf.zze(), cursor3.getBlob(0))).zzai()), Long.valueOf(cursor3.getLong(1)));
                                    cursor3.close();
                                    l17 = l18;
                                } catch (SQLiteException e13) {
                                    e = e13;
                                    l17 = l18;
                                    k10.zzj().f37404i.b("Error selecting main event", e);
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    pair = null;
                                    if (pair == null) {
                                    }
                                    zzj().f37405p.c("Extra parameter without existing main event. eventName, eventId", str3, l19);
                                    zzfVar = null;
                                    zzfVar4 = zzfVar3;
                                    l18 = l17;
                                    if (zzfVar != null) {
                                    }
                                    bVar = bVar3;
                                    zzfVar2 = zzfVar4;
                                    it5 = it;
                                    zzfVar4 = zzfVar2;
                                    bVar3 = bVar;
                                    l18 = l18;
                                    j12 = j12;
                                }
                            } catch (IOException e14) {
                                l17 = l18;
                                try {
                                    k10.zzj().f37404i.d("Failed to merge main event. appId, eventId", w0.o(str2), l19, e14);
                                    cursor3.close();
                                } catch (SQLiteException e15) {
                                    e = e15;
                                    k10.zzj().f37404i.b("Error selecting main event", e);
                                    if (cursor3 != null) {
                                    }
                                    pair = null;
                                    if (pair == null) {
                                    }
                                    zzj().f37405p.c("Extra parameter without existing main event. eventName, eventId", str3, l19);
                                    zzfVar = null;
                                    zzfVar4 = zzfVar3;
                                    l18 = l17;
                                    if (zzfVar != null) {
                                    }
                                    bVar = bVar3;
                                    zzfVar2 = zzfVar4;
                                    it5 = it;
                                    zzfVar4 = zzfVar2;
                                    bVar3 = bVar;
                                    l18 = l18;
                                    j12 = j12;
                                }
                            }
                            if (pair == null && (obj2 = pair.first) != null) {
                                zzfVar4 = (zzfy.zzf) obj2;
                                j12 = ((Long) pair.second).longValue();
                                j();
                                l18 = (Long) a6.Q(zzfVar4, "_eid");
                            } else {
                                zzj().f37405p.c("Extra parameter without existing main event. eventName, eventId", str3, l19);
                            }
                        }
                        pair = null;
                        if (pair == null) {
                        }
                        zzj().f37405p.c("Extra parameter without existing main event. eventName, eventId", str3, l19);
                    }
                    j12--;
                    if (j12 <= 0) {
                        j k11 = k();
                        k11.i();
                        k11.zzj().f37411w.b("Clearing complex main event info. appId", str2);
                        try {
                            k11.q().execSQL("delete from main_event_params where app_id=?", new String[]{str2});
                        } catch (SQLiteException e16) {
                            k11.zzj().f37404i.b("Error clearing complex main event", e16);
                        }
                        str = str3;
                    } else {
                        str = str3;
                        k().J(str2, l19, j12, zzfVar4);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (zzfy.zzh zzhVar : zzfVar4.zzh()) {
                        j();
                        if (a6.v(next, zzhVar.zzg()) == null) {
                            arrayList.add(zzhVar);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        arrayList.addAll(zzh);
                        zzh = arrayList;
                    } else {
                        zzj().f37405p.b("No unique parameters in main event. eventName", str);
                    }
                    zzg = str;
                }
                zzfVar = null;
                zzfVar4 = zzfVar3;
                l18 = l17;
                if (zzfVar != null) {
                    j k12 = k();
                    String str4 = this.f36969e;
                    String zzg2 = zzfVar.zzg();
                    v i02 = k12.i0(str4, next.zzg());
                    if (i02 == null) {
                        k12.zzj().f37407r.c("Event aggregate wasn't created during raw event logging. appId, event", w0.o(str4), k12.f().b(zzg2));
                        vVar = new v(str4, next.zzg(), 1L, 1L, 1L, next.zzd(), 0L, null, null, null, null);
                    } else {
                        vVar = new v(i02.f37356a, i02.f37357b, i02.f37358c + 1, i02.f37359d + 1, i02.f37360e + 1, i02.f37361f, i02.f37362g, i02.h, i02.f37363i, i02.f37364j, i02.f37365k);
                    }
                    v vVar3 = vVar;
                    k().L("events", vVar3);
                    if (zznm.zza()) {
                        z13 = false;
                        if (e().v(null, b0.X0)) {
                        }
                    } else {
                        z13 = false;
                    }
                    String zzg3 = zzfVar.zzg();
                    Map map2 = (Map) bVar3.getOrDefault(zzg3, z13);
                    if (map2 == null) {
                        j k13 = k();
                        String str5 = this.f36969e;
                        k13.m();
                        k13.i();
                        com.google.android.gms.common.internal.r.f(str5);
                        com.google.android.gms.common.internal.r.f(zzg3);
                        w.b bVar4 = new w.b();
                        try {
                            cursor = k13.q().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str5, zzg3}, null, null, null);
                            try {
                                try {
                                    if (!cursor.moveToFirst()) {
                                        map2 = Collections.emptyMap();
                                        cursor.close();
                                        zzfVar2 = zzfVar4;
                                    } else {
                                        while (true) {
                                            try {
                                                zzfo.zzb zzbVar = (zzfo.zzb) ((zzjt) ((zzfo.zzb.zza) a6.w(zzfo.zzb.zzc(), cursor.getBlob(1))).zzai());
                                                int i11 = cursor.getInt(0);
                                                zzfVar2 = zzfVar4;
                                                try {
                                                    List list2 = (List) bVar4.getOrDefault(Integer.valueOf(i11), null);
                                                    if (list2 == null) {
                                                        list2 = new ArrayList();
                                                        bVar4.put(Integer.valueOf(i11), list2);
                                                    }
                                                    list2.add(zzbVar);
                                                } catch (SQLiteException e17) {
                                                    e = e17;
                                                    k13.zzj().f37404i.c("Database error querying filters. appId", w0.o(str5), e);
                                                    map2 = Collections.emptyMap();
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    bVar3.put(zzg3, map2);
                                                    it2 = map2.keySet().iterator();
                                                    while (it2.hasNext()) {
                                                    }
                                                    bVar = bVar3;
                                                    it5 = it;
                                                    zzfVar4 = zzfVar2;
                                                    bVar3 = bVar;
                                                    l18 = l18;
                                                    j12 = j12;
                                                }
                                            } catch (IOException e18) {
                                                zzfVar2 = zzfVar4;
                                                k13.zzj().f37404i.c("Failed to merge filter. appId", w0.o(str5), e18);
                                            }
                                            if (!cursor.moveToNext()) {
                                                break;
                                            } else {
                                                zzfVar4 = zzfVar2;
                                            }
                                        }
                                        cursor.close();
                                        map2 = bVar4;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e19) {
                                e = e19;
                                zzfVar2 = zzfVar4;
                            }
                        } catch (SQLiteException e20) {
                            e = e20;
                            zzfVar2 = zzfVar4;
                            cursor = null;
                        } catch (Throwable th5) {
                            th = th5;
                            cursor = null;
                        }
                        bVar3.put(zzg3, map2);
                    } else {
                        zzfVar2 = zzfVar4;
                    }
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        int intValue = ((Integer) it2.next()).intValue();
                        if (this.f36970f.contains(Integer.valueOf(intValue))) {
                            zzj().f37411w.b("Skipping failed audience ID", Integer.valueOf(intValue));
                        } else {
                            Iterator it6 = ((List) map2.get(Integer.valueOf(intValue))).iterator();
                            boolean z20 = true;
                            while (true) {
                                if (it6.hasNext()) {
                                    zzfo.zzb zzbVar2 = (zzfo.zzb) it6.next();
                                    String str6 = this.f36969e;
                                    k6 k6Var = new k6(this, str6, intValue, zzbVar2);
                                    Long l20 = this.f36972p;
                                    Long l21 = this.f36973q;
                                    map = map2;
                                    int zzb = zzbVar2.zzb();
                                    bVar2 = bVar3;
                                    it3 = it2;
                                    l11 = l18;
                                    i6 i6Var = (i6) this.f36971i.getOrDefault(Integer.valueOf(intValue), null);
                                    if (i6Var == null) {
                                        z14 = false;
                                    } else {
                                        z14 = i6Var.f37023d.get(zzb);
                                    }
                                    if (zzoe.zza() && e().v(str6, b0.f36815o0)) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (zzbVar2.zzj()) {
                                        j11 = vVar3.f37360e;
                                    } else {
                                        j11 = vVar3.f37358c;
                                    }
                                    j10 = j12;
                                    if (zzj().q(2)) {
                                        w0 zzj = zzj();
                                        Integer valueOf = Integer.valueOf(intValue);
                                        if (zzbVar2.zzl()) {
                                            num2 = Integer.valueOf(zzbVar2.zzb());
                                        } else {
                                            num2 = null;
                                        }
                                        vVar2 = vVar3;
                                        Integer num3 = num2;
                                        it4 = it6;
                                        l12 = l20;
                                        zzj.f37411w.d("Evaluating filter. audience, filter, event", valueOf, num3, f().b(zzbVar2.zzf()));
                                        w0 zzj2 = zzj();
                                        a6 j13 = j();
                                        StringBuilder o10 = a0.a.o("\nevent_filter {\n");
                                        if (zzbVar2.zzl()) {
                                            l13 = l21;
                                            i10 = 0;
                                            a6.L(o10, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                        } else {
                                            l13 = l21;
                                            i10 = 0;
                                        }
                                        a6.L(o10, i10, "event_name", j13.f().b(zzbVar2.zzf()));
                                        String y10 = a6.y(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                        if (!y10.isEmpty()) {
                                            a6.L(o10, 0, "filter_type", y10);
                                        }
                                        if (zzbVar2.zzk()) {
                                            a6.K(o10, 1, "event_count_filter", zzbVar2.zze());
                                        }
                                        if (zzbVar2.zza() > 0) {
                                            o10.append("  filters {\n");
                                            Iterator<zzfo.zzc> it7 = zzbVar2.zzg().iterator();
                                            while (it7.hasNext()) {
                                                j13.J(o10, 2, it7.next());
                                            }
                                        }
                                        z16 = true;
                                        a6.I(o10, 1);
                                        o10.append("}\n}\n");
                                        zzj2.f37411w.b("Filter definition", o10.toString());
                                    } else {
                                        vVar2 = vVar3;
                                        it4 = it6;
                                        l12 = l20;
                                        l13 = l21;
                                        z16 = true;
                                    }
                                    if (zzbVar2.zzl() && zzbVar2.zzb() <= 256) {
                                        boolean zzh2 = zzbVar2.zzh();
                                        boolean zzi = zzbVar2.zzi();
                                        boolean zzj3 = zzbVar2.zzj();
                                        if (!zzh2 && !zzi && !zzj3) {
                                            z18 = false;
                                        } else {
                                            z18 = z16;
                                        }
                                        if (z14 && !z18) {
                                            w0 zzj4 = zzj();
                                            Integer valueOf2 = Integer.valueOf(intValue);
                                            if (zzbVar2.zzl()) {
                                                num = Integer.valueOf(zzbVar2.zzb());
                                            } else {
                                                num = null;
                                            }
                                            zzj4.f37411w.c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf2, num);
                                            z20 = z16;
                                            if (z20) {
                                            }
                                        } else {
                                            String zzg4 = zzfVar.zzg();
                                            if (zzbVar2.zzk()) {
                                                try {
                                                    bool5 = b.d(new BigDecimal(j11), zzbVar2.zze(), 0.0d);
                                                } catch (NumberFormatException unused) {
                                                    bool5 = null;
                                                }
                                                if (bool5 != null) {
                                                    if (!bool5.booleanValue()) {
                                                        bool = Boolean.FALSE;
                                                        w0 zzj5 = zzj();
                                                        if (bool == null) {
                                                            obj = "null";
                                                        } else {
                                                            obj = bool;
                                                        }
                                                        zzj5.f37411w.b("Event filter result", obj);
                                                        if (bool != null) {
                                                            Boolean bool6 = Boolean.TRUE;
                                                            k6Var.f36774a = bool6;
                                                            if (bool.booleanValue()) {
                                                                k6Var.f36775b = bool6;
                                                                if (z18 && zzfVar.zzk()) {
                                                                    Long valueOf3 = Long.valueOf(zzfVar.zzd());
                                                                    if (zzbVar2.zzi()) {
                                                                        if (z15 && zzbVar2.zzk()) {
                                                                            l16 = l12;
                                                                        } else {
                                                                            l16 = valueOf3;
                                                                        }
                                                                        k6Var.f36777d = l16;
                                                                    } else {
                                                                        if (z15 && zzbVar2.zzk()) {
                                                                            l15 = l13;
                                                                        } else {
                                                                            l15 = valueOf3;
                                                                        }
                                                                        k6Var.f36776c = l15;
                                                                    }
                                                                }
                                                            }
                                                            z17 = true;
                                                            z20 = z17;
                                                            if (z20) {
                                                                q(Integer.valueOf(intValue)).a(k6Var);
                                                                map2 = map;
                                                                bVar3 = bVar2;
                                                                it2 = it3;
                                                                l18 = l11;
                                                                j12 = j10;
                                                                it6 = it4;
                                                                vVar3 = vVar2;
                                                            } else {
                                                                this.f36970f.add(Integer.valueOf(intValue));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                bool = null;
                                                w0 zzj52 = zzj();
                                                if (bool == null) {
                                                }
                                                zzj52.f37411w.b("Event filter result", obj);
                                                if (bool != null) {
                                                }
                                            }
                                            HashSet hashSet = new HashSet();
                                            Iterator<zzfo.zzc> it8 = zzbVar2.zzg().iterator();
                                            while (true) {
                                                if (it8.hasNext()) {
                                                    zzfo.zzc next2 = it8.next();
                                                    if (next2.zze().isEmpty()) {
                                                        zzj().f37407r.b("null or empty param name in filter. event", f().b(zzg4));
                                                        break;
                                                    }
                                                    hashSet.add(next2.zze());
                                                } else {
                                                    w.b bVar5 = new w.b();
                                                    Iterator<zzfy.zzh> it9 = zzfVar.zzh().iterator();
                                                    while (true) {
                                                        if (it9.hasNext()) {
                                                            zzfy.zzh next3 = it9.next();
                                                            if (hashSet.contains(next3.zzg())) {
                                                                if (next3.zzl()) {
                                                                    String zzg5 = next3.zzg();
                                                                    if (next3.zzl()) {
                                                                        l14 = Long.valueOf(next3.zzd());
                                                                    } else {
                                                                        l14 = null;
                                                                    }
                                                                    bVar5.put(zzg5, l14);
                                                                } else if (next3.zzj()) {
                                                                    String zzg6 = next3.zzg();
                                                                    if (next3.zzj()) {
                                                                        d5 = Double.valueOf(next3.zza());
                                                                    } else {
                                                                        d5 = null;
                                                                    }
                                                                    bVar5.put(zzg6, d5);
                                                                } else if (next3.zzn()) {
                                                                    bVar5.put(next3.zzg(), next3.zzh());
                                                                } else {
                                                                    zzj().f37407r.c("Unknown value for param. event, param", f().b(zzg4), f().f(next3.zzg()));
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            Iterator<zzfo.zzc> it10 = zzbVar2.zzg().iterator();
                                                            while (true) {
                                                                if (it10.hasNext()) {
                                                                    zzfo.zzc next4 = it10.next();
                                                                    if (next4.zzg() && next4.zzf()) {
                                                                        z19 = true;
                                                                    } else {
                                                                        z19 = false;
                                                                    }
                                                                    String zze = next4.zze();
                                                                    if (zze.isEmpty()) {
                                                                        zzj().f37407r.b("Event has empty param name. event", f().b(zzg4));
                                                                        break;
                                                                    }
                                                                    V orDefault = bVar5.getOrDefault(zze, null);
                                                                    if (orDefault instanceof Long) {
                                                                        if (!next4.zzh()) {
                                                                            zzj().f37407r.c("No number filter for long param. event, param", f().b(zzg4), f().f(zze));
                                                                            break;
                                                                        }
                                                                        try {
                                                                            bool2 = b.d(new BigDecimal(((Long) orDefault).longValue()), next4.zzc(), 0.0d);
                                                                        } catch (NumberFormatException unused2) {
                                                                            bool2 = null;
                                                                        }
                                                                        if (bool2 != null) {
                                                                            if (bool2.booleanValue() == z19) {
                                                                                bool = Boolean.FALSE;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    } else if (orDefault instanceof Double) {
                                                                        if (!next4.zzh()) {
                                                                            zzj().f37407r.c("No number filter for double param. event, param", f().b(zzg4), f().f(zze));
                                                                            break;
                                                                        }
                                                                        double doubleValue = ((Double) orDefault).doubleValue();
                                                                        try {
                                                                            bool3 = b.d(new BigDecimal(doubleValue), next4.zzc(), Math.ulp(doubleValue));
                                                                        } catch (NumberFormatException unused3) {
                                                                            bool3 = null;
                                                                        }
                                                                        if (bool3 != null) {
                                                                            if (bool3.booleanValue() == z19) {
                                                                                bool = Boolean.FALSE;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    } else if (orDefault instanceof String) {
                                                                        if (next4.zzj()) {
                                                                            bool4 = b.c((String) orDefault, next4.zzd(), zzj());
                                                                        } else if (next4.zzh()) {
                                                                            String str7 = (String) orDefault;
                                                                            if (a6.R(str7)) {
                                                                                zzfo.zzd zzc = next4.zzc();
                                                                                if (a6.R(str7)) {
                                                                                    try {
                                                                                        bool4 = b.d(new BigDecimal(str7), zzc, 0.0d);
                                                                                    } catch (NumberFormatException unused4) {
                                                                                        bool4 = null;
                                                                                    }
                                                                                }
                                                                                bool4 = null;
                                                                            } else {
                                                                                zzj().f37407r.c("Invalid param value for number filter. event, param", f().b(zzg4), f().f(zze));
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            zzj().f37407r.c("No filter for String param. event, param", f().b(zzg4), f().f(zze));
                                                                            break;
                                                                        }
                                                                        if (bool4 != null) {
                                                                            if (bool4.booleanValue() == z19) {
                                                                                bool = Boolean.FALSE;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    } else if (orDefault == 0) {
                                                                        zzj().f37411w.c("Missing param for filter. event, param", f().b(zzg4), f().f(zze));
                                                                        bool = Boolean.FALSE;
                                                                    } else {
                                                                        zzj().f37407r.c("Unknown param type. event, param", f().b(zzg4), f().f(zze));
                                                                    }
                                                                } else {
                                                                    bool = Boolean.TRUE;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            bool = null;
                                            w0 zzj522 = zzj();
                                            if (bool == null) {
                                            }
                                            zzj522.f37411w.b("Event filter result", obj);
                                            if (bool != null) {
                                            }
                                        }
                                    } else {
                                        Integer num4 = null;
                                        w0 zzj6 = zzj();
                                        x0 o11 = w0.o(str6);
                                        if (zzbVar2.zzl()) {
                                            num4 = Integer.valueOf(zzbVar2.zzb());
                                        }
                                        zzj6.f37407r.c("Invalid event filter ID. appId, id", o11, String.valueOf(num4));
                                    }
                                    z17 = false;
                                    z20 = z17;
                                    if (z20) {
                                    }
                                } else {
                                    map = map2;
                                    bVar2 = bVar3;
                                    it3 = it2;
                                    l11 = l18;
                                    j10 = j12;
                                    vVar2 = vVar3;
                                    break;
                                }
                            }
                            if (!z20) {
                                this.f36970f.add(Integer.valueOf(intValue));
                            }
                            map2 = map;
                            bVar3 = bVar2;
                            it2 = it3;
                            l18 = l11;
                            j12 = j10;
                            vVar3 = vVar2;
                        }
                    }
                    bVar = bVar3;
                    it5 = it;
                    zzfVar4 = zzfVar2;
                    bVar3 = bVar;
                    l18 = l18;
                    j12 = j12;
                }
                bVar = bVar3;
                zzfVar2 = zzfVar4;
                it5 = it;
                zzfVar4 = zzfVar2;
                bVar3 = bVar;
                l18 = l18;
                j12 = j12;
            } else {
                it = it5;
                zzfy.zzf zzfVar5 = zzfVar4;
                Long l22 = l18;
                if (z11) {
                    j();
                    Object obj3 = 0L;
                    Object Q = a6.Q(next, "_epc");
                    if (Q != null) {
                        obj3 = Q;
                    }
                    j12 = ((Long) obj3).longValue();
                    if (j12 <= 0) {
                        zzj().f37405p.b("Complex event with zero extra param count. eventName", zzg);
                        l10 = l19;
                    } else {
                        j k14 = k();
                        com.google.android.gms.common.internal.r.j(l19);
                        l10 = l19;
                        k14.J(str2, l19, j12, next);
                    }
                    l18 = l10;
                    zzfVar4 = next;
                } else {
                    zzfVar4 = zzfVar5;
                    l18 = l22;
                }
            }
            zzfVar = (zzfy.zzf) ((zzjt) next.zzcd().zza(zzg).zzd().zza(zzh).zzai());
            if (zzfVar != null) {
            }
            bVar = bVar3;
            zzfVar2 = zzfVar4;
            it5 = it;
            zzfVar4 = zzfVar2;
            bVar3 = bVar;
            l18 = l18;
            j12 = j12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public final ArrayList t() {
        ArrayList arrayList;
        List list;
        ArrayList arrayList2 = new ArrayList();
        g.c cVar = (g.c) this.f36971i.keySet();
        cVar.removeAll(this.f36970f);
        Iterator<K> it = cVar.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) it.next()).intValue();
            i6 i6Var = (i6) this.f36971i.getOrDefault(Integer.valueOf(intValue), null);
            com.google.android.gms.common.internal.r.j(i6Var);
            zzfy.zzd.zza zzb = zzfy.zzd.zzb();
            zzb.zza(intValue);
            zzb.zza(i6Var.f37021b);
            zzfy.zzm zzmVar = i6Var.f37022c;
            if (zzmVar != null) {
                zzb.zza(zzmVar);
            }
            zzfy.zzm.zza zzd = zzfy.zzm.zze().zzb(a6.z(i6Var.f37023d)).zzd(a6.z(i6Var.f37024e));
            Map<Integer, Long> map = i6Var.f37025f;
            if (map == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(map.size());
                Iterator<Integer> it2 = map.keySet().iterator();
                while (it2.hasNext()) {
                    int intValue2 = it2.next().intValue();
                    Long l10 = map.get(Integer.valueOf(intValue2));
                    if (l10 != null) {
                        arrayList.add((zzfy.zze) ((zzjt) zzfy.zze.zzc().zza(intValue2).zza(l10.longValue()).zzai()));
                    }
                }
            }
            if (arrayList != null) {
                zzd.zza(arrayList);
            }
            w.b bVar = i6Var.f37026g;
            if (bVar == null) {
                list = Collections.emptyList();
            } else {
                ArrayList arrayList3 = new ArrayList(bVar.f33700c);
                Iterator it3 = ((g.c) bVar.keySet()).iterator();
                while (true) {
                    g.a aVar = (g.a) it3;
                    if (!aVar.hasNext()) {
                        break;
                    }
                    Integer num = (Integer) aVar.next();
                    zzfy.zzn.zza zza = zzfy.zzn.zzc().zza(num.intValue());
                    List list2 = (List) bVar.getOrDefault(num, null);
                    if (list2 != null) {
                        Collections.sort(list2);
                        zza.zza(list2);
                    }
                    arrayList3.add((zzfy.zzn) ((zzjt) zza.zzai()));
                }
                list = arrayList3;
            }
            zzd.zzc(list);
            zzb.zza(zzd);
            zzfy.zzd zzdVar = (zzfy.zzd) ((zzjt) zzb.zzai());
            arrayList2.add(zzdVar);
            j k10 = k();
            String str = this.f36969e;
            zzfy.zzm zzd2 = zzdVar.zzd();
            k10.m();
            k10.i();
            com.google.android.gms.common.internal.r.f(str);
            com.google.android.gms.common.internal.r.j(zzd2);
            byte[] zzca = zzd2.zzca();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(intValue));
            contentValues.put("current_results", zzca);
            try {
                if (k10.q().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    k10.zzj().f37404i.b("Failed to insert filter results (got -1). appId", w0.o(str));
                }
            } catch (SQLiteException e10) {
                k10.zzj().f37404i.c("Error storing filter results. appId", w0.o(str), e10);
            }
        }
        return arrayList2;
    }
}
