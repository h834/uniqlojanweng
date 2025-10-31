package yb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.internal.measurement.zzkb;
import com.google.android.gms.internal.measurement.zzr;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class r1 extends o5 implements g {

    /* renamed from: e, reason: collision with root package name */
    public final w.b f37242e;

    /* renamed from: f, reason: collision with root package name */
    public final w.b f37243f;

    /* renamed from: i, reason: collision with root package name */
    public final w.b f37244i;

    /* renamed from: p, reason: collision with root package name */
    public final w.b f37245p;

    /* renamed from: q, reason: collision with root package name */
    public final w.b f37246q;

    /* renamed from: r, reason: collision with root package name */
    public final w.b f37247r;

    /* renamed from: s, reason: collision with root package name */
    public final u1 f37248s;

    /* renamed from: t, reason: collision with root package name */
    public final x1 f37249t;
    public final w.b u;

    /* renamed from: v, reason: collision with root package name */
    public final w.b f37250v;

    /* renamed from: w, reason: collision with root package name */
    public final w.b f37251w;

    public r1(s5 s5Var) {
        super(s5Var);
        this.f37242e = new w.b();
        this.f37243f = new w.b();
        this.f37244i = new w.b();
        this.f37245p = new w.b();
        this.f37246q = new w.b();
        this.u = new w.b();
        this.f37250v = new w.b();
        this.f37251w = new w.b();
        this.f37247r = new w.b();
        this.f37248s = new u1(this);
        this.f37249t = new x1(this, 0);
    }

    public static w.b r(zzfr.zzd zzdVar) {
        w.b bVar = new w.b();
        if (zzdVar != null) {
            for (zzfr.zzh zzhVar : zzdVar.zzn()) {
                bVar.put(zzhVar.zzb(), zzhVar.zzc());
            }
        }
        return bVar;
    }

    public static z2.a s(zzfr.zza.zze zzeVar) {
        int i10 = z1.f37461b[zzeVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return null;
                    }
                    return z2.a.AD_PERSONALIZATION;
                }
                return z2.a.AD_USER_DATA;
            }
            return z2.a.ANALYTICS_STORAGE;
        }
        return z2.a.AD_STORAGE;
    }

    public final boolean A(String str, String str2) {
        Boolean bool;
        i();
        I(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f37245p.getOrDefault(str, null);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean B(String str, z2.a aVar) {
        i();
        I(str);
        zzfr.zza y10 = y(str);
        if (y10 == null) {
            return false;
        }
        Iterator<zzfr.zza.C0110zza> it = y10.zzd().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zzfr.zza.C0110zza next = it.next();
            if (aVar == s(next.zzc())) {
                if (next.zzb() == zzfr.zza.zzd.GRANTED) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean C(String str, String str2) {
        Boolean bool;
        i();
        I(str);
        if ("1".equals(a(str, "measurement.upload.blacklist_internal")) && e6.o0(str2)) {
            return true;
        }
        if ("1".equals(a(str, "measurement.upload.blacklist_public")) && e6.p0(str2)) {
            return true;
        }
        Map map = (Map) this.f37244i.getOrDefault(str, null);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String D(String str) {
        i();
        I(str);
        return (String) this.u.getOrDefault(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean E(String str) {
        zzfr.zzd zzdVar;
        if (TextUtils.isEmpty(str) || (zzdVar = (zzfr.zzd) this.f37246q.getOrDefault(str, null)) == null || zzdVar.zza() == 0) {
            return false;
        }
        return true;
    }

    public final boolean F(String str) {
        i();
        I(str);
        zzfr.zza y10 = y(str);
        if (y10 == null || !y10.zzh() || y10.zzg()) {
            return true;
        }
        return false;
    }

    public final boolean G(String str) {
        i();
        I(str);
        w.b bVar = this.f37243f;
        if (bVar.getOrDefault(str, null) != 0 && ((Set) bVar.getOrDefault(str, null)).contains("app_instance_id")) {
            return true;
        }
        return false;
    }

    public final boolean H(String str) {
        i();
        I(str);
        w.b bVar = this.f37243f;
        if (bVar.getOrDefault(str, null) != 0) {
            if (((Set) bVar.getOrDefault(str, null)).contains("os_version") || ((Set) bVar.getOrDefault(str, null)).contains("device_info")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0111: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:274), block:B:32:0x0111 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Type inference failed for: r4v6, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(String str) {
        SQLiteException e10;
        Cursor cursor;
        Cursor cursor2;
        h6.c cVar;
        m();
        i();
        com.google.android.gms.common.internal.r.f(str);
        w.b bVar = this.f37246q;
        Cursor cursor3 = null;
        if (bVar.getOrDefault(str, null) == 0) {
            j k10 = k();
            com.google.android.gms.common.internal.r.f(str);
            k10.i();
            k10.m();
            try {
                try {
                    cursor = k10.q().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                    } catch (SQLiteException e11) {
                        e10 = e11;
                        k10.zzj().f37404i.c("Error querying remote config. appId", w0.o(str), e10);
                        if (cursor != null) {
                            cursor.close();
                        }
                        cVar = null;
                        w.b bVar2 = this.f37251w;
                        w.b bVar3 = this.f37250v;
                        w.b bVar4 = this.u;
                        w.b bVar5 = this.f37242e;
                        if (cVar == null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor3 = cursor2;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e12) {
                e10 = e12;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor3 != null) {
                }
                throw th;
            }
            if (!cursor.moveToFirst()) {
                cursor.close();
            } else {
                ?? blob = cursor.getBlob(0);
                String string = cursor.getString(1);
                String string2 = cursor.getString(2);
                if (cursor.moveToNext()) {
                    k10.zzj().f37404i.b("Got multiple records for app config, expected one. appId", w0.o(str));
                }
                if (blob == 0) {
                    cursor.close();
                } else {
                    cVar = new h6.c((Serializable) blob, string, string2);
                    cursor.close();
                    w.b bVar22 = this.f37251w;
                    w.b bVar32 = this.f37250v;
                    w.b bVar42 = this.u;
                    w.b bVar52 = this.f37242e;
                    if (cVar == null) {
                        bVar52.put(str, null);
                        this.f37244i.put(str, null);
                        this.f37243f.put(str, null);
                        this.f37245p.put(str, null);
                        bVar.put(str, null);
                        bVar42.put(str, null);
                        bVar32.put(str, null);
                        bVar22.put(str, null);
                        this.f37247r.put(str, null);
                        return;
                    }
                    zzfr.zzd.zza zzcd = q(str, (byte[]) cVar.f15587a).zzcd();
                    u(str, zzcd);
                    bVar52.put(str, r((zzfr.zzd) ((zzjt) zzcd.zzai())));
                    bVar.put(str, (zzfr.zzd) ((zzjt) zzcd.zzai()));
                    v(str, (zzfr.zzd) ((zzjt) zzcd.zzai()));
                    bVar42.put(str, zzcd.zzc());
                    bVar32.put(str, (String) cVar.f15588b);
                    bVar22.put(str, (String) cVar.f15589c);
                    return;
                }
            }
            cVar = null;
            w.b bVar222 = this.f37251w;
            w.b bVar322 = this.f37250v;
            w.b bVar422 = this.u;
            w.b bVar522 = this.f37242e;
            if (cVar == null) {
            }
        }
    }

    @Override // yb.g
    public final String a(String str, String str2) {
        i();
        I(str);
        Map map = (Map) this.f37242e.getOrDefault(str, null);
        if (map == null) {
            return null;
        }
        return (String) map.get(str2);
    }

    @Override // yb.o5
    public final boolean o() {
        return false;
    }

    public final long p(String str) {
        String a10 = a(str, "measurement.account.time_zone_offset_minutes");
        if (!TextUtils.isEmpty(a10)) {
            try {
                return Long.parseLong(a10);
            } catch (NumberFormatException e10) {
                w0 zzj = zzj();
                zzj.f37407r.c("Unable to parse timezone offset. appId", w0.o(str), e10);
                return 0L;
            }
        }
        return 0L;
    }

    public final zzfr.zzd q(String str, byte[] bArr) {
        Long l10;
        if (bArr == null) {
            return zzfr.zzd.zzg();
        }
        try {
            zzfr.zzd zzdVar = (zzfr.zzd) ((zzjt) ((zzfr.zzd.zza) a6.w(zzfr.zzd.zze(), bArr)).zzai());
            y0 y0Var = zzj().f37411w;
            String str2 = null;
            if (zzdVar.zzr()) {
                l10 = Long.valueOf(zzdVar.zzc());
            } else {
                l10 = null;
            }
            if (zzdVar.zzp()) {
                str2 = zzdVar.zzi();
            }
            y0Var.c("Parsed config. version, gmp_app_id", l10, str2);
            return zzdVar;
        } catch (zzkb e10) {
            zzj().f37407r.c("Unable to merge remote config. appId", w0.o(str), e10);
            return zzfr.zzd.zzg();
        } catch (RuntimeException e11) {
            zzj().f37407r.c("Unable to merge remote config. appId", w0.o(str), e11);
            return zzfr.zzd.zzg();
        }
    }

    public final c3 t(String str, z2.a aVar) {
        i();
        I(str);
        zzfr.zza y10 = y(str);
        if (y10 == null) {
            return c3.UNINITIALIZED;
        }
        for (zzfr.zza.C0110zza c0110zza : y10.zzf()) {
            if (s(c0110zza.zzc()) == aVar) {
                int i10 = z1.f37462c[c0110zza.zzb().ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        return c3.UNINITIALIZED;
                    }
                    return c3.GRANTED;
                }
                return c3.DENIED;
            }
        }
        return c3.UNINITIALIZED;
    }

    public final void u(String str, zzfr.zzd.zza zzaVar) {
        HashSet hashSet = new HashSet();
        w.b bVar = new w.b();
        w.b bVar2 = new w.b();
        w.b bVar3 = new w.b();
        if (zzaVar != null) {
            Iterator<zzfr.zzb> it = zzaVar.zze().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().zzb());
            }
            for (int i10 = 0; i10 < zzaVar.zza(); i10++) {
                zzfr.zzc.zza zzcd = zzaVar.zza(i10).zzcd();
                if (zzcd.zzb().isEmpty()) {
                    zzj().f37407r.a("EventConfig contained null event name");
                } else {
                    String zzb = zzcd.zzb();
                    String p10 = nd.d.p(zzcd.zzb(), mp.t.f23589y0, mp.t.A0);
                    if (!TextUtils.isEmpty(p10)) {
                        zzcd = zzcd.zza(p10);
                        zzaVar.zza(i10, zzcd);
                    }
                    if (zzcd.zze() && zzcd.zzc()) {
                        bVar.put(zzb, Boolean.TRUE);
                    }
                    if (zzcd.zzf() && zzcd.zzd()) {
                        bVar2.put(zzcd.zzb(), Boolean.TRUE);
                    }
                    if (zzcd.zzg()) {
                        if (zzcd.zza() >= 2 && zzcd.zza() <= 65535) {
                            bVar3.put(zzcd.zzb(), Integer.valueOf(zzcd.zza()));
                        } else {
                            w0 zzj = zzj();
                            zzj.f37407r.c("Invalid sampling rate. Event name, sample rate", zzcd.zzb(), Integer.valueOf(zzcd.zza()));
                        }
                    }
                }
            }
        }
        this.f37243f.put(str, hashSet);
        this.f37244i.put(str, bVar);
        this.f37245p.put(str, bVar2);
        this.f37247r.put(str, bVar3);
    }

    public final void v(String str, zzfr.zzd zzdVar) {
        int zza = zzdVar.zza();
        u1 u1Var = this.f37248s;
        if (zza == 0) {
            u1Var.remove(str);
            return;
        }
        w0 zzj = zzj();
        zzj.f37411w.b("EES programs found", Integer.valueOf(zzdVar.zza()));
        zzgd.zzc zzcVar = zzdVar.zzm().get(0);
        try {
            zzb zzbVar = new zzb();
            zzbVar.zza("internal.remoteConfig", new t1(this, str));
            zzbVar.zza("internal.appMetadata", new s1(this, str));
            zzbVar.zza("internal.logger", new Callable() { // from class: yb.v1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new zzr(r1.this.f37249t);
                }
            });
            zzbVar.zza(zzcVar);
            u1Var.put(str, zzbVar);
            zzj().f37411w.c("EES program loaded for appId, activities", str, Integer.valueOf(zzcVar.zza().zza()));
            Iterator<zzgd.zzb> it = zzcVar.zza().zzd().iterator();
            while (it.hasNext()) {
                zzj().f37411w.b("EES program activity", it.next().zzb());
            }
        } catch (zzc unused) {
            zzj().f37404i.b("Failed to load EES program. appId", str);
        }
    }

    public final boolean w(String str, String str2, String str3, byte[] bArr) {
        byte[] bArr2;
        Integer num;
        boolean z10;
        boolean z11;
        m();
        i();
        com.google.android.gms.common.internal.r.f(str);
        zzfr.zzd.zza zzcd = q(str, bArr).zzcd();
        if (zzcd == null) {
            return false;
        }
        u(str, zzcd);
        v(str, (zzfr.zzd) ((zzjt) zzcd.zzai()));
        w.b bVar = this.f37246q;
        bVar.put(str, (zzfr.zzd) ((zzjt) zzcd.zzai()));
        this.u.put(str, zzcd.zzc());
        this.f37250v.put(str, str2);
        this.f37251w.put(str, str3);
        this.f37242e.put(str, r((zzfr.zzd) ((zzjt) zzcd.zzai())));
        j k10 = k();
        ArrayList arrayList = new ArrayList(zzcd.zzd());
        String str4 = "app_id=? and audience_id=?";
        int i10 = 0;
        while (i10 < arrayList.size()) {
            zzfo.zza.C0109zza zzcd2 = ((zzfo.zza) arrayList.get(i10)).zzcd();
            if (zzcd2.zza() != 0) {
                int i11 = 0;
                while (i11 < zzcd2.zza()) {
                    zzfo.zzb.zza zzcd3 = zzcd2.zza(i11).zzcd();
                    zzfo.zzb.zza zzaVar = (zzfo.zzb.zza) ((zzjt.zzb) zzcd3.clone());
                    w.b bVar2 = bVar;
                    String p10 = nd.d.p(zzcd3.zzb(), mp.t.f23589y0, mp.t.A0);
                    if (p10 != null) {
                        zzaVar.zza(p10);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z12 = z11;
                    int i12 = 0;
                    while (i12 < zzcd3.zza()) {
                        zzfo.zzc zza = zzcd3.zza(i12);
                        zzfo.zzb.zza zzaVar2 = zzcd3;
                        zzfr.zzd.zza zzaVar3 = zzcd;
                        String str5 = str4;
                        String p11 = nd.d.p(zza.zze(), aj.t.f1129x, aj.t.f1130y);
                        if (p11 != null) {
                            zzaVar.zza(i12, (zzfo.zzc) ((zzjt) zza.zzcd().zza(p11).zzai()));
                            z12 = true;
                        }
                        i12++;
                        zzcd3 = zzaVar2;
                        zzcd = zzaVar3;
                        str4 = str5;
                    }
                    zzfr.zzd.zza zzaVar4 = zzcd;
                    String str6 = str4;
                    if (z12) {
                        zzcd2 = zzcd2.zza(i11, zzaVar);
                        arrayList.set(i10, (zzfo.zza) ((zzjt) zzcd2.zzai()));
                    }
                    i11++;
                    bVar = bVar2;
                    zzcd = zzaVar4;
                    str4 = str6;
                }
            }
            zzfr.zzd.zza zzaVar5 = zzcd;
            w.b bVar3 = bVar;
            String str7 = str4;
            if (zzcd2.zzb() != 0) {
                for (int i13 = 0; i13 < zzcd2.zzb(); i13++) {
                    zzfo.zze zzb = zzcd2.zzb(i13);
                    String p12 = nd.d.p(zzb.zze(), d3.f36903a, d3.f36904b);
                    if (p12 != null) {
                        zzfo.zza.C0109zza zza2 = zzcd2.zza(i13, zzb.zzcd().zza(p12));
                        arrayList.set(i10, (zzfo.zza) ((zzjt) zza2.zzai()));
                        zzcd2 = zza2;
                    }
                }
            }
            i10++;
            bVar = bVar3;
            zzcd = zzaVar5;
            str4 = str7;
        }
        zzfr.zzd.zza zzaVar6 = zzcd;
        w.b bVar4 = bVar;
        String str8 = str4;
        k10.m();
        k10.i();
        com.google.android.gms.common.internal.r.f(str);
        SQLiteDatabase q10 = k10.q();
        q10.beginTransaction();
        try {
            k10.m();
            k10.i();
            com.google.android.gms.common.internal.r.f(str);
            SQLiteDatabase q11 = k10.q();
            q11.delete("property_filters", "app_id=?", new String[]{str});
            q11.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                zzfo.zza zzaVar7 = (zzfo.zza) it.next();
                k10.m();
                k10.i();
                com.google.android.gms.common.internal.r.f(str);
                com.google.android.gms.common.internal.r.j(zzaVar7);
                if (!zzaVar7.zzg()) {
                    k10.zzj().f37407r.b("Audience with no ID. appId", w0.o(str));
                } else {
                    int zza3 = zzaVar7.zza();
                    Iterator<zzfo.zzb> it2 = zzaVar7.zze().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!it2.next().zzl()) {
                                k10.zzj().f37407r.c("Event filter with no ID. Audience definition ignored. appId, audienceId", w0.o(str), Integer.valueOf(zza3));
                                break;
                            }
                        } else {
                            Iterator<zzfo.zze> it3 = zzaVar7.zzf().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (!it3.next().zzi()) {
                                        k10.zzj().f37407r.c("Property filter with no ID. Audience definition ignored. appId, audienceId", w0.o(str), Integer.valueOf(zza3));
                                        break;
                                    }
                                } else {
                                    Iterator<zzfo.zzb> it4 = zzaVar7.zze().iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (!k10.R(str, zza3, it4.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        } else {
                                            z10 = true;
                                            break;
                                        }
                                    }
                                    if (z10) {
                                        Iterator<zzfo.zze> it5 = zzaVar7.zzf().iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                break;
                                            }
                                            if (!k10.S(str, zza3, it5.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z10) {
                                        k10.m();
                                        k10.i();
                                        com.google.android.gms.common.internal.r.f(str);
                                        SQLiteDatabase q12 = k10.q();
                                        String str9 = str8;
                                        q12.delete("property_filters", str9, new String[]{str, String.valueOf(zza3)});
                                        q12.delete("event_filters", str9, new String[]{str, String.valueOf(zza3)});
                                        str8 = str9;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                zzfo.zza zzaVar8 = (zzfo.zza) it6.next();
                if (zzaVar8.zzg()) {
                    num = Integer.valueOf(zzaVar8.zza());
                } else {
                    num = null;
                }
                arrayList2.add(num);
            }
            k10.c0(str, arrayList2);
            q10.setTransactionSuccessful();
            try {
                zzaVar6.zzb();
                bArr2 = ((zzfr.zzd) ((zzjt) zzaVar6.zzai())).zzca();
            } catch (RuntimeException e10) {
                zzj().f37407r.c("Unable to serialize reduced-size config. Storing full config instead. appId", w0.o(str), e10);
                bArr2 = bArr;
            }
            j k11 = k();
            com.google.android.gms.common.internal.r.f(str);
            k11.i();
            k11.m();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArr2);
            contentValues.put("config_last_modified_time", str2);
            contentValues.put("e_tag", str3);
            try {
                if (k11.q().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    k11.zzj().f37404i.b("Failed to update remote config (got 0). appId", w0.o(str));
                }
            } catch (SQLiteException e11) {
                k11.zzj().f37404i.c("Error storing remote config. appId", w0.o(str), e11);
            }
            bVar4.put(str, (zzfr.zzd) ((zzjt) zzaVar6.zzai()));
            return true;
        } finally {
            q10.endTransaction();
        }
    }

    public final int x(String str, String str2) {
        Integer num;
        i();
        I(str);
        Map map = (Map) this.f37247r.getOrDefault(str, null);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final zzfr.zza y(String str) {
        i();
        I(str);
        zzfr.zzd z10 = z(str);
        if (z10 != null && z10.zzo()) {
            return z10.zzd();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzfr.zzd z(String str) {
        m();
        i();
        com.google.android.gms.common.internal.r.f(str);
        I(str);
        return (zzfr.zzd) this.f37246q.getOrDefault(str, null);
    }
}
