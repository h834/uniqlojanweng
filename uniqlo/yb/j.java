package yb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zzny;
import com.google.android.gms.internal.measurement.zzov;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpu;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class j extends o5 {

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f37027i = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f37028p = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f37029q = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;"};

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f37030r = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f37031s = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f37032t = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] u = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: v, reason: collision with root package name */
    public static final String[] f37033v = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: w, reason: collision with root package name */
    public static final String[] f37034w = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* renamed from: x, reason: collision with root package name */
    public static final String[] f37035x = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* renamed from: e, reason: collision with root package name */
    public final o f37036e;

    /* renamed from: f, reason: collision with root package name */
    public final j5 f37037f;

    public j(s5 s5Var) {
        super(s5Var);
        this.f37037f = new j5(zzb());
        this.f37036e = new o(this, zza());
    }

    public static void E(ContentValues contentValues, Object obj) {
        com.google.android.gms.common.internal.r.f("value");
        com.google.android.gms.common.internal.r.j(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (obj instanceof Double) {
                contentValues.put("value", (Double) obj);
                return;
            }
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        zzj().f37404i.b("Read more than the max allowed conditional properties, ignoring extra", java.lang.Integer.valueOf(com.facebook.stetho.websocket.CloseCodes.NORMAL_CLOSURE));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<d> A(String str, String[] strArr) {
        i();
        m();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = q().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return arrayList;
                }
                while (true) {
                    if (arrayList.size() >= 1000) {
                        break;
                    }
                    boolean z10 = false;
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    String string3 = cursor.getString(2);
                    Object v4 = v(cursor, 3);
                    if (cursor.getInt(4) != 0) {
                        z10 = true;
                    }
                    String string4 = cursor.getString(5);
                    long j10 = cursor.getLong(6);
                    a6 j11 = j();
                    byte[] blob = cursor.getBlob(7);
                    Parcelable.Creator<z> creator = z.CREATOR;
                    z zVar = (z) j11.t(blob, creator);
                    arrayList.add(new d(string, string2, new z5(string3, string2, cursor.getLong(10), v4), cursor.getLong(8), z10, string4, zVar, j10, (z) j().t(cursor.getBlob(9), creator), cursor.getLong(11), (z) j().t(cursor.getBlob(12), creator)));
                    if (!cursor.moveToNext()) {
                        break;
                    }
                }
                cursor.close();
                return arrayList;
            } catch (SQLiteException e10) {
                zzj().f37404i.b("Error querying conditional user property value", e10);
                List<d> emptyList = Collections.emptyList();
                if (cursor != null) {
                    cursor.close();
                }
                return emptyList;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final m B(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        String[] strArr = {str};
        m mVar = new m();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase q10 = q();
                Cursor query = q10.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    zzj().f37407r.b("Not updating daily counts, app is not known. appId", w0.o(str));
                    query.close();
                    return mVar;
                }
                if (query.getLong(0) == j10) {
                    mVar.f37129b = query.getLong(1);
                    mVar.f37128a = query.getLong(2);
                    mVar.f37130c = query.getLong(3);
                    mVar.f37131d = query.getLong(4);
                    mVar.f37132e = query.getLong(5);
                    mVar.f37133f = query.getLong(6);
                    mVar.f37134g = query.getLong(7);
                }
                if (z10) {
                    mVar.f37129b += j11;
                }
                if (z11) {
                    mVar.f37128a += j11;
                }
                if (z12) {
                    mVar.f37130c += j11;
                }
                if (z13) {
                    mVar.f37131d += j11;
                }
                if (z14) {
                    mVar.f37132e += j11;
                }
                if (z15) {
                    mVar.f37133f += j11;
                }
                if (z16) {
                    mVar.f37134g += j11;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j10));
                contentValues.put("daily_public_events_count", Long.valueOf(mVar.f37128a));
                contentValues.put("daily_events_count", Long.valueOf(mVar.f37129b));
                contentValues.put("daily_conversions_count", Long.valueOf(mVar.f37130c));
                contentValues.put("daily_error_events_count", Long.valueOf(mVar.f37131d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(mVar.f37132e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(mVar.f37133f));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(mVar.f37134g));
                q10.update("apps", contentValues, "app_id=?", strArr);
                query.close();
                return mVar;
            } catch (SQLiteException e10) {
                zzj().f37404i.c("Error updating daily counts. appId", w0.o(str), e10);
                if (0 != 0) {
                    cursor.close();
                }
                return mVar;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final m C(long j10, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        return B(j10, str, 1L, false, false, z10, false, z11, z12, z13);
    }

    public final void D(ContentValues contentValues) {
        try {
            SQLiteDatabase q10 = q();
            if (contentValues.getAsString("app_id") == null) {
                zzj().f37406q.b("Value of the primary key is not set.", w0.o("app_id"));
            } else if (q10.update("consent_settings", contentValues, "app_id = ?", new String[]{r3}) == 0 && q10.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                zzj().f37404i.c("Failed to insert/update table (got -1). key", w0.o("consent_settings"), w0.o("app_id"));
            }
        } catch (SQLiteException e10) {
            zzj().f37404i.d("Error storing into table. key", w0.o("consent_settings"), w0.o("app_id"), e10);
        }
    }

    public final void F(zzfy.zzk zzkVar, boolean z10) {
        i();
        m();
        com.google.android.gms.common.internal.r.j(zzkVar);
        com.google.android.gms.common.internal.r.f(zzkVar.zzz());
        if (zzkVar.zzbj()) {
            x0();
            ((mp.t) zzb()).getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (zzkVar.zzm() < currentTimeMillis - e.x() || zzkVar.zzm() > e.x() + currentTimeMillis) {
                w0 zzj = zzj();
                zzj.f37407r.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", w0.o(zzkVar.zzz()), Long.valueOf(currentTimeMillis), Long.valueOf(zzkVar.zzm()));
            }
            try {
                byte[] S = j().S(zzkVar.zzca());
                w0 zzj2 = zzj();
                zzj2.f37411w.b("Saving bundle, size", Integer.valueOf(S.length));
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", zzkVar.zzz());
                contentValues.put("bundle_end_timestamp", Long.valueOf(zzkVar.zzm()));
                contentValues.put("data", S);
                contentValues.put("has_realtime", Integer.valueOf(z10 ? 1 : 0));
                if (zzkVar.zzbq()) {
                    contentValues.put("retry_count", Integer.valueOf(zzkVar.zzg()));
                }
                try {
                    if (q().insert("queue", null, contentValues) == -1) {
                        zzj().f37404i.b("Failed to insert bundle (got -1). appId", w0.o(zzkVar.zzz()));
                        return;
                    }
                    return;
                } catch (SQLiteException e10) {
                    w0 zzj3 = zzj();
                    zzj3.f37404i.c("Error storing bundle. appId", w0.o(zzkVar.zzz()), e10);
                    return;
                }
            } catch (IOException e11) {
                w0 zzj4 = zzj();
                zzj4.f37404i.c("Data loss. Failed to serialize bundle. appId", w0.o(zzkVar.zzz()), e11);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public final void G(Long l10) {
        i();
        m();
        com.google.android.gms.common.internal.r.j(l10);
        if ((zzpu.zza() && !e().v(null, b0.A0)) || !W()) {
            return;
        }
        if (Z("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l10 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
            zzj().f37407r.a("The number of upload retries exceeds the limit. Will remain unchanged.");
        }
        try {
            q().execSQL("UPDATE upload_queue SET retry_count = retry_count + 1 WHERE rowid = " + l10 + " AND retry_count < 2147483647");
        } catch (SQLiteException e10) {
            zzj().f37404i.b("Error incrementing retry count. error", e10);
        }
    }

    public final void H(String str, Bundle bundle) {
        j jVar = this;
        i();
        m();
        n nVar = new n(jVar, str);
        List<l> a10 = nVar.a();
        while (!a10.isEmpty()) {
            for (l lVar : a10) {
                a6 j10 = j();
                zzfy.zzf zzfVar = lVar.f37087d;
                Bundle bundle2 = new Bundle();
                for (zzfy.zzh zzhVar : zzfVar.zzh()) {
                    if (zzhVar.zzj()) {
                        bundle2.putDouble(zzhVar.zzg(), zzhVar.zza());
                    } else if (zzhVar.zzk()) {
                        bundle2.putFloat(zzhVar.zzg(), zzhVar.zzb());
                    } else if (zzhVar.zzl()) {
                        bundle2.putLong(zzhVar.zzg(), zzhVar.zzd());
                    } else if (zzhVar.zzn()) {
                        bundle2.putString(zzhVar.zzg(), zzhVar.zzh());
                    } else if (!zzhVar.zzi().isEmpty()) {
                        bundle2.putParcelableArray(zzhVar.zzg(), a6.T(zzhVar.zzi()));
                    } else {
                        j10.zzj().f37404i.b("Unexpected parameter type for parameter", zzhVar);
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                zzfVar.zzg();
                if (string == null) {
                    string = "";
                }
                zzfVar.zzd();
                h().A(bundle2, bundle);
                d2 d2Var = (d2) jVar.f15764b;
                zzfy.zzf zzfVar2 = lVar.f37087d;
                w wVar = new w(d2Var, string, str, zzfVar2.zzg(), zzfVar2.zzd(), zzfVar2.zzc(), bundle2);
                long j11 = lVar.f37084a;
                i();
                m();
                String str2 = wVar.f37395a;
                com.google.android.gms.common.internal.r.f(str2);
                byte[] zzca = j().u(wVar).zzca();
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str2);
                contentValues.put("name", wVar.f37396b);
                contentValues.put("timestamp", Long.valueOf(wVar.f37398d));
                contentValues.put("metadata_fingerprint", Long.valueOf(lVar.f37085b));
                contentValues.put("data", zzca);
                contentValues.put("realtime", Integer.valueOf(lVar.f37086c ? 1 : 0));
                try {
                    long update = q().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j11)});
                    if (update != 1) {
                        zzj().f37404i.c("Failed to update raw event. appId, updatedRows", w0.o(str2), Long.valueOf(update));
                    }
                } catch (SQLiteException e10) {
                    zzj().f37404i.c("Error updating raw event. appId", w0.o(str2), e10);
                }
                jVar = this;
            }
            a10 = nVar.a();
            jVar = this;
        }
    }

    public final void I(String str, zzfy.zzj zzjVar, String str2, Map map, q5 q5Var) {
        int delete;
        i();
        m();
        com.google.android.gms.common.internal.r.j(zzjVar);
        com.google.android.gms.common.internal.r.f(str);
        if (zzpu.zza() && !e().v(null, b0.A0)) {
            return;
        }
        i();
        m();
        if (W()) {
            s5 s5Var = this.f37204c;
            long a10 = s5Var.f37285q.f37472i.a();
            ((mp.t) zzb()).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a10) > b0.f36835z.a(null).longValue()) {
                s5Var.f37285q.f37472i.b(elapsedRealtime);
                i();
                m();
                if (W() && (delete = q().delete("upload_queue", X(), new String[0])) > 0) {
                    zzj().f37411w.b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        byte[] zzca = zzjVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", zzca);
        contentValues.put("upload_uri", str2);
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        if (size > 0) {
            sb2.append((CharSequence) arrayList.get(0));
            int i10 = 1;
            while (i10 < size) {
                sb2.append((CharSequence) "\r\n");
                Object obj = arrayList.get(i10);
                i10++;
                sb2.append((CharSequence) obj);
            }
        }
        contentValues.put("upload_headers", sb2.toString());
        contentValues.put("upload_type", Integer.valueOf(q5Var.zza()));
        ((mp.t) zzb()).getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        try {
            if (q().insert("upload_queue", null, contentValues) == -1) {
                zzj().f37404i.b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            }
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error storing MeasurementBatch to upload_queue. appId", str, e10);
        }
    }

    public final void J(String str, Long l10, long j10, zzfy.zzf zzfVar) {
        i();
        m();
        com.google.android.gms.common.internal.r.j(zzfVar);
        com.google.android.gms.common.internal.r.f(str);
        byte[] zzca = zzfVar.zzca();
        w0 zzj = zzj();
        zzj.f37411w.c("Saving complex main event, appId, data size", f().b(str), Integer.valueOf(zzca.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", zzca);
        try {
            if (q().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                zzj().f37404i.b("Failed to insert complex main event (got -1). appId", w0.o(str));
            }
        } catch (SQLiteException e10) {
            w0 zzj2 = zzj();
            zzj2.f37404i.c("Error storing complex main event. appId", w0.o(str), e10);
        }
    }

    public final void K(String str, String str2) {
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f(str2);
        i();
        m();
        try {
            q().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            zzj().f37404i.d("Error deleting conditional property", w0.o(str), f().g(str2), e10);
        }
    }

    public final void L(String str, v vVar) {
        Long l10;
        com.google.android.gms.common.internal.r.j(vVar);
        i();
        m();
        ContentValues contentValues = new ContentValues();
        String str2 = vVar.f37356a;
        contentValues.put("app_id", str2);
        contentValues.put("name", vVar.f37357b);
        contentValues.put("lifetime_count", Long.valueOf(vVar.f37358c));
        contentValues.put("current_bundle_count", Long.valueOf(vVar.f37359d));
        contentValues.put("last_fire_timestamp", Long.valueOf(vVar.f37361f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(vVar.f37362g));
        contentValues.put("last_bundled_day", vVar.h);
        contentValues.put("last_sampled_complex_event_id", vVar.f37363i);
        contentValues.put("last_sampling_rate", vVar.f37364j);
        contentValues.put("current_session_count", Long.valueOf(vVar.f37360e));
        Boolean bool = vVar.f37365k;
        if (bool != null && bool.booleanValue()) {
            l10 = 1L;
        } else {
            l10 = null;
        }
        contentValues.put("last_exempt_from_sampling", l10);
        try {
            if (q().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().f37404i.b("Failed to insert/update event aggregates (got -1). appId", w0.o(str2));
            }
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error storing event aggregates. appId", w0.o(str2), e10);
        }
    }

    public final void M(String str, z2 z2Var) {
        com.google.android.gms.common.internal.r.j(str);
        i();
        m();
        d0(str, n0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", z2Var.o());
        D(contentValues);
    }

    public final void N(String str, m5 m5Var) {
        i();
        m();
        com.google.android.gms.common.internal.r.f(str);
        ((mp.t) zzb()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        k0<Long> k0Var = b0.f36797h0;
        long longValue = currentTimeMillis - k0Var.a(null).longValue();
        long j10 = m5Var.f37152b;
        if (j10 < longValue || j10 > k0Var.a(null).longValue() + currentTimeMillis) {
            w0 zzj = zzj();
            zzj.f37407r.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", w0.o(str), Long.valueOf(currentTimeMillis), Long.valueOf(j10));
        }
        zzj().f37411w.a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", m5Var.f37151a);
        contentValues.put("source", Integer.valueOf(m5Var.f37153c));
        contentValues.put("timestamp_millis", Long.valueOf(j10));
        try {
            if (q().insert("trigger_uris", null, contentValues) == -1) {
                zzj().f37404i.b("Failed to insert trigger URI (got -1). appId", w0.o(str));
            }
        } catch (SQLiteException e10) {
            w0 zzj2 = zzj();
            zzj2.f37404i.c("Error storing trigger URI. appId", w0.o(str), e10);
        }
    }

    public final void O(List<Long> list) {
        i();
        m();
        if (list.size() != 0) {
            if (!W()) {
                return;
            }
            String i10 = a0.f.i("(", TextUtils.join(",", list), ")");
            if (Z("SELECT COUNT(1) FROM queue WHERE rowid IN " + i10 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                zzj().f37407r.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                q().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + i10 + " AND (retry_count IS NULL OR retry_count < 2147483647)");
                return;
            } catch (SQLiteException e10) {
                zzj().f37404i.b("Error incrementing retry count. error", e10);
                return;
            }
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    public final void P(v vVar) {
        L("events", vVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0040, code lost:
    
        if (r5.C(r1).j(yb.z2.a.ANALYTICS_STORAGE) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0372  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(l0 l0Var, boolean z10) {
        boolean zza;
        d2 d2Var;
        ArrayList arrayList;
        SQLiteDatabase q10;
        i();
        m();
        String f10 = l0Var.f();
        com.google.android.gms.common.internal.r.j(f10);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", f10);
        boolean zza2 = zznm.zza();
        s5 s5Var = this.f37204c;
        try {
            if (zza2 && e().v(null, b0.X0)) {
                if (z10) {
                    contentValues.put("app_instance_id", (String) null);
                }
                contentValues.put("gmp_app_id", l0Var.j());
                zza = zznm.zza();
                d2Var = l0Var.f37088a;
                if (zza || !e().v(null, b0.X0) || s5Var.C(f10).j(z2.a.AD_STORAGE)) {
                    a2 a2Var = d2Var.f36895r;
                    d2.d(a2Var);
                    a2Var.i();
                    contentValues.put("resettable_device_id_hash", l0Var.f37092e);
                }
                a2 a2Var2 = d2Var.f36895r;
                d2.d(a2Var2);
                a2Var2.i();
                contentValues.put("last_bundle_index", Long.valueOf(l0Var.f37094g));
                a2 a2Var3 = d2Var.f36895r;
                d2.d(a2Var3);
                a2Var3.i();
                contentValues.put("last_bundle_start_timestamp", Long.valueOf(l0Var.h));
                a2 a2Var4 = d2Var.f36895r;
                d2.d(a2Var4);
                a2Var4.i();
                contentValues.put("last_bundle_end_timestamp", Long.valueOf(l0Var.f37095i));
                contentValues.put("app_version", l0Var.h());
                a2 a2Var5 = d2Var.f36895r;
                d2.d(a2Var5);
                a2Var5.i();
                contentValues.put("app_store", l0Var.f37098l);
                a2 a2Var6 = d2Var.f36895r;
                d2.d(a2Var6);
                a2Var6.i();
                contentValues.put("gmp_version", Long.valueOf(l0Var.f37099m));
                a2 a2Var7 = d2Var.f36895r;
                d2.d(a2Var7);
                a2Var7.i();
                contentValues.put("dev_cert_hash", Long.valueOf(l0Var.f37100n));
                a2 a2Var8 = d2Var.f36895r;
                d2.d(a2Var8);
                a2Var8.i();
                contentValues.put("measurement_enabled", Boolean.valueOf(l0Var.f37101o));
                a2 a2Var9 = d2Var.f36895r;
                d2.d(a2Var9);
                a2Var9.i();
                contentValues.put("day", Long.valueOf(l0Var.J));
                a2 a2Var10 = d2Var.f36895r;
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("daily_public_events_count", Long.valueOf(l0Var.K));
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("daily_events_count", Long.valueOf(l0Var.L));
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("daily_conversions_count", Long.valueOf(l0Var.M));
                a2 a2Var11 = d2Var.f36895r;
                d2.d(a2Var11);
                a2Var11.i();
                contentValues.put("config_fetched_time", Long.valueOf(l0Var.R));
                a2 a2Var12 = d2Var.f36895r;
                d2.d(a2Var12);
                a2Var12.i();
                contentValues.put("failed_config_fetch_time", Long.valueOf(l0Var.S));
                contentValues.put("app_version_int", Long.valueOf(l0Var.y()));
                contentValues.put("firebase_instance_id", l0Var.i());
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("daily_error_events_count", Long.valueOf(l0Var.N));
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("daily_realtime_events_count", Long.valueOf(l0Var.O));
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("health_monitor_sample", l0Var.P);
                a2 a2Var13 = d2Var.f36895r;
                d2.d(a2Var13);
                a2Var13.i();
                contentValues.put("android_id", (Long) 0L);
                a2 a2Var14 = d2Var.f36895r;
                d2.d(a2Var14);
                a2Var14.i();
                contentValues.put("adid_reporting_enabled", Boolean.valueOf(l0Var.f37102p));
                contentValues.put("admob_app_id", l0Var.d());
                contentValues.put("dynamite_version", Long.valueOf(l0Var.M()));
                if (zznm.zza() || !e().v(null, b0.X0) || s5Var.C(f10).j(z2.a.ANALYTICS_STORAGE)) {
                    a2 a2Var15 = d2Var.f36895r;
                    d2.d(a2Var15);
                    a2Var15.i();
                    contentValues.put("session_stitching_token", l0Var.u);
                }
                contentValues.put("sgtm_upload_enabled", Boolean.valueOf(l0Var.o()));
                a2 a2Var16 = d2Var.f36895r;
                d2.d(a2Var16);
                a2Var16.i();
                contentValues.put("target_os_version", Long.valueOf(l0Var.f37108w));
                a2 a2Var17 = d2Var.f36895r;
                d2.d(a2Var17);
                a2Var17.i();
                contentValues.put("session_stitching_token_hash", Long.valueOf(l0Var.f37109x));
                if (zzpn.zza() && e().v(f10, b0.G0)) {
                    a2 a2Var18 = d2Var.f36895r;
                    d2.d(a2Var18);
                    a2Var18.i();
                    contentValues.put("ad_services_version", Integer.valueOf(l0Var.f37110y));
                    a2 a2Var19 = d2Var.f36895r;
                    d2.d(a2Var19);
                    a2Var19.i();
                    contentValues.put("attribution_eligibility_status", Long.valueOf(l0Var.C));
                }
                a2 a2Var20 = d2Var.f36895r;
                d2.d(a2Var20);
                a2Var20.i();
                contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(l0Var.f37111z));
                contentValues.put("npa_metadata_value", l0Var.R());
                if (zzpu.zza() && e().v(f10, b0.f36830w0)) {
                    h();
                    if (e6.m0(f10)) {
                        a2 a2Var21 = d2Var.f36895r;
                        d2.d(a2Var21);
                        a2Var21.i();
                        contentValues.put("bundle_delivery_index", Long.valueOf(l0Var.G));
                    }
                }
                if (zzpu.zza() && e().v(f10, b0.f36832x0)) {
                    contentValues.put("sgtm_preview_key", l0Var.l());
                }
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("dma_consent_state", Integer.valueOf(l0Var.E));
                d2.d(a2Var10);
                a2Var10.i();
                contentValues.put("daily_realtime_dcu_count", Integer.valueOf(l0Var.F));
                contentValues.put("serialized_npa_metadata", l0Var.k());
                a2 a2Var22 = d2Var.f36895r;
                d2.d(a2Var22);
                a2Var22.i();
                arrayList = l0Var.f37106t;
                if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        zzj().f37407r.b("Safelisted events should not be an empty list. appId", f10);
                    } else {
                        contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
                    }
                }
                if (zzny.zza() && e().v(null, b0.f36825t0) && !contentValues.containsKey("safelisted_events")) {
                    contentValues.put("safelisted_events", (String) null);
                }
                if (e().v(null, b0.V0)) {
                    a2 a2Var23 = d2Var.f36895r;
                    d2.d(a2Var23);
                    a2Var23.i();
                    contentValues.put("unmatched_pfo", l0Var.A);
                    a2 a2Var24 = d2Var.f36895r;
                    d2.d(a2Var24);
                    a2Var24.i();
                    contentValues.put("unmatched_uwa", l0Var.B);
                }
                if (zzov.zza() && e().v(f10, b0.T0)) {
                    a2 a2Var25 = d2Var.f36895r;
                    d2.d(a2Var25);
                    a2Var25.i();
                    contentValues.put("ad_campaign_info", l0Var.I);
                }
                q10 = q();
                if (q10.update("apps", contentValues, "app_id = ?", new String[]{f10}) != 0 && q10.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                    zzj().f37404i.b("Failed to insert/update app (got -1). appId", w0.o(f10));
                    return;
                }
                return;
            }
            q10 = q();
            if (q10.update("apps", contentValues, "app_id = ?", new String[]{f10}) != 0) {
                return;
            } else {
                return;
            }
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error storing app. appId", w0.o(f10), e10);
            return;
        }
        contentValues.put("app_instance_id", l0Var.g());
        contentValues.put("gmp_app_id", l0Var.j());
        zza = zznm.zza();
        d2Var = l0Var.f37088a;
        if (zza) {
        }
        a2 a2Var26 = d2Var.f36895r;
        d2.d(a2Var26);
        a2Var26.i();
        contentValues.put("resettable_device_id_hash", l0Var.f37092e);
        a2 a2Var27 = d2Var.f36895r;
        d2.d(a2Var27);
        a2Var27.i();
        contentValues.put("last_bundle_index", Long.valueOf(l0Var.f37094g));
        a2 a2Var32 = d2Var.f36895r;
        d2.d(a2Var32);
        a2Var32.i();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(l0Var.h));
        a2 a2Var42 = d2Var.f36895r;
        d2.d(a2Var42);
        a2Var42.i();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(l0Var.f37095i));
        contentValues.put("app_version", l0Var.h());
        a2 a2Var52 = d2Var.f36895r;
        d2.d(a2Var52);
        a2Var52.i();
        contentValues.put("app_store", l0Var.f37098l);
        a2 a2Var62 = d2Var.f36895r;
        d2.d(a2Var62);
        a2Var62.i();
        contentValues.put("gmp_version", Long.valueOf(l0Var.f37099m));
        a2 a2Var72 = d2Var.f36895r;
        d2.d(a2Var72);
        a2Var72.i();
        contentValues.put("dev_cert_hash", Long.valueOf(l0Var.f37100n));
        a2 a2Var82 = d2Var.f36895r;
        d2.d(a2Var82);
        a2Var82.i();
        contentValues.put("measurement_enabled", Boolean.valueOf(l0Var.f37101o));
        a2 a2Var92 = d2Var.f36895r;
        d2.d(a2Var92);
        a2Var92.i();
        contentValues.put("day", Long.valueOf(l0Var.J));
        a2 a2Var102 = d2Var.f36895r;
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("daily_public_events_count", Long.valueOf(l0Var.K));
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("daily_events_count", Long.valueOf(l0Var.L));
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("daily_conversions_count", Long.valueOf(l0Var.M));
        a2 a2Var112 = d2Var.f36895r;
        d2.d(a2Var112);
        a2Var112.i();
        contentValues.put("config_fetched_time", Long.valueOf(l0Var.R));
        a2 a2Var122 = d2Var.f36895r;
        d2.d(a2Var122);
        a2Var122.i();
        contentValues.put("failed_config_fetch_time", Long.valueOf(l0Var.S));
        contentValues.put("app_version_int", Long.valueOf(l0Var.y()));
        contentValues.put("firebase_instance_id", l0Var.i());
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("daily_error_events_count", Long.valueOf(l0Var.N));
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("daily_realtime_events_count", Long.valueOf(l0Var.O));
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("health_monitor_sample", l0Var.P);
        a2 a2Var132 = d2Var.f36895r;
        d2.d(a2Var132);
        a2Var132.i();
        contentValues.put("android_id", (Long) 0L);
        a2 a2Var142 = d2Var.f36895r;
        d2.d(a2Var142);
        a2Var142.i();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(l0Var.f37102p));
        contentValues.put("admob_app_id", l0Var.d());
        contentValues.put("dynamite_version", Long.valueOf(l0Var.M()));
        if (zznm.zza()) {
        }
        a2 a2Var152 = d2Var.f36895r;
        d2.d(a2Var152);
        a2Var152.i();
        contentValues.put("session_stitching_token", l0Var.u);
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(l0Var.o()));
        a2 a2Var162 = d2Var.f36895r;
        d2.d(a2Var162);
        a2Var162.i();
        contentValues.put("target_os_version", Long.valueOf(l0Var.f37108w));
        a2 a2Var172 = d2Var.f36895r;
        d2.d(a2Var172);
        a2Var172.i();
        contentValues.put("session_stitching_token_hash", Long.valueOf(l0Var.f37109x));
        if (zzpn.zza()) {
            a2 a2Var182 = d2Var.f36895r;
            d2.d(a2Var182);
            a2Var182.i();
            contentValues.put("ad_services_version", Integer.valueOf(l0Var.f37110y));
            a2 a2Var192 = d2Var.f36895r;
            d2.d(a2Var192);
            a2Var192.i();
            contentValues.put("attribution_eligibility_status", Long.valueOf(l0Var.C));
        }
        a2 a2Var202 = d2Var.f36895r;
        d2.d(a2Var202);
        a2Var202.i();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(l0Var.f37111z));
        contentValues.put("npa_metadata_value", l0Var.R());
        if (zzpu.zza()) {
            h();
            if (e6.m0(f10)) {
            }
        }
        if (zzpu.zza()) {
            contentValues.put("sgtm_preview_key", l0Var.l());
        }
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("dma_consent_state", Integer.valueOf(l0Var.E));
        d2.d(a2Var102);
        a2Var102.i();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(l0Var.F));
        contentValues.put("serialized_npa_metadata", l0Var.k());
        a2 a2Var222 = d2Var.f36895r;
        d2.d(a2Var222);
        a2Var222.i();
        arrayList = l0Var.f37106t;
        if (arrayList != null) {
        }
        if (zzny.zza()) {
            contentValues.put("safelisted_events", (String) null);
        }
        if (e().v(null, b0.V0)) {
        }
        if (zzov.zza()) {
            a2 a2Var252 = d2Var.f36895r;
            d2.d(a2Var252);
            a2Var252.i();
            contentValues.put("ad_campaign_info", l0Var.I);
        }
    }

    public final boolean R(String str, int i10, zzfo.zzb zzbVar) {
        Integer num;
        Boolean bool;
        m();
        i();
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.j(zzbVar);
        Integer num2 = null;
        if (zzbVar.zzf().isEmpty()) {
            w0 zzj = zzj();
            x0 o10 = w0.o(str);
            Integer valueOf = Integer.valueOf(i10);
            if (zzbVar.zzl()) {
                num2 = Integer.valueOf(zzbVar.zzb());
            }
            zzj.f37407r.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", o10, valueOf, String.valueOf(num2));
            return false;
        }
        byte[] zzca = zzbVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        if (zzbVar.zzl()) {
            num = Integer.valueOf(zzbVar.zzb());
        } else {
            num = null;
        }
        contentValues.put("filter_id", num);
        contentValues.put("event_name", zzbVar.zzf());
        if (zzbVar.zzm()) {
            bool = Boolean.valueOf(zzbVar.zzj());
        } else {
            bool = null;
        }
        contentValues.put("session_scoped", bool);
        contentValues.put("data", zzca);
        try {
            if (q().insertWithOnConflict("event_filters", null, contentValues, 5) == -1) {
                zzj().f37404i.b("Failed to insert event filter (got -1). appId", w0.o(str));
                return true;
            }
            return true;
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error storing event filter. appId", w0.o(str), e10);
            return false;
        }
    }

    public final boolean S(String str, int i10, zzfo.zze zzeVar) {
        Integer num;
        Boolean bool;
        m();
        i();
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.j(zzeVar);
        Integer num2 = null;
        if (zzeVar.zze().isEmpty()) {
            w0 zzj = zzj();
            x0 o10 = w0.o(str);
            Integer valueOf = Integer.valueOf(i10);
            if (zzeVar.zzi()) {
                num2 = Integer.valueOf(zzeVar.zza());
            }
            zzj.f37407r.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", o10, valueOf, String.valueOf(num2));
            return false;
        }
        byte[] zzca = zzeVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        if (zzeVar.zzi()) {
            num = Integer.valueOf(zzeVar.zza());
        } else {
            num = null;
        }
        contentValues.put("filter_id", num);
        contentValues.put("property_name", zzeVar.zze());
        if (zzeVar.zzj()) {
            bool = Boolean.valueOf(zzeVar.zzh());
        } else {
            bool = null;
        }
        contentValues.put("session_scoped", bool);
        contentValues.put("data", zzca);
        try {
            if (q().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                zzj().f37404i.b("Failed to insert property filter (got -1). appId", w0.o(str));
                return false;
            }
            return true;
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error storing property filter. appId", w0.o(str), e10);
            return false;
        }
    }

    public final boolean T(d dVar) {
        i();
        m();
        String str = dVar.f36869a;
        com.google.android.gms.common.internal.r.j(str);
        if (k0(str, dVar.f36871c.f37478b) == null && Z("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", dVar.f36870b);
        contentValues.put("name", dVar.f36871c.f37478b);
        Object X = dVar.f36871c.X();
        com.google.android.gms.common.internal.r.j(X);
        E(contentValues, X);
        contentValues.put("active", Boolean.valueOf(dVar.f36873e));
        contentValues.put("trigger_event_name", dVar.f36874f);
        contentValues.put("trigger_timeout", Long.valueOf(dVar.f36876p));
        h();
        contentValues.put("timed_out_event", e6.X(dVar.f36875i));
        contentValues.put("creation_timestamp", Long.valueOf(dVar.f36872d));
        h();
        contentValues.put("triggered_event", e6.X(dVar.f36877q));
        contentValues.put("triggered_timestamp", Long.valueOf(dVar.f36871c.f37479c));
        contentValues.put("time_to_live", Long.valueOf(dVar.f36878r));
        h();
        contentValues.put("expired_event", e6.X(dVar.f36879s));
        try {
            if (q().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                zzj().f37404i.b("Failed to insert/update conditional user property (got -1)", w0.o(str));
            }
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error storing conditional user property", w0.o(str), e10);
        }
        return true;
    }

    public final boolean U(w wVar, long j10, boolean z10) {
        i();
        m();
        String str = wVar.f37395a;
        com.google.android.gms.common.internal.r.f(str);
        byte[] zzca = j().u(wVar).zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("name", wVar.f37396b);
        contentValues.put("timestamp", Long.valueOf(wVar.f37398d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j10));
        contentValues.put("data", zzca);
        contentValues.put("realtime", Integer.valueOf(z10 ? 1 : 0));
        try {
            if (q().insert("raw_events", null, contentValues) == -1) {
                zzj().f37404i.b("Failed to insert raw event (got -1). appId", w0.o(str));
                return false;
            }
            return true;
        } catch (SQLiteException e10) {
            w0 zzj = zzj();
            zzj.f37404i.c("Error storing raw event. appId", w0.o(str), e10);
            return false;
        }
    }

    public final boolean V(b6 b6Var) {
        i();
        m();
        String str = b6Var.f36852a;
        String str2 = b6Var.f36854c;
        b6 k02 = k0(str, str2);
        String str3 = b6Var.f36853b;
        if (k02 == null) {
            if (e6.p0(str2)) {
                if (Z("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= e().k(str, b0.I, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(str2) && Z("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", str3);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(b6Var.f36855d));
        E(contentValues, b6Var.f36856e);
        try {
            if (q().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                zzj().f37404i.b("Failed to insert/update user property (got -1). appId", w0.o(str));
            }
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error storing user property. appId", w0.o(str), e10);
        }
        return true;
    }

    public final boolean W() {
        return zza().getDatabasePath("google_app_measurement.db").exists();
    }

    public final String X() {
        ((mp.t) zzb()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        q5 q5Var = q5.GOOGLE_SIGNAL;
        return ag.x.i("(", "(upload_type = " + q5Var.zza() + " AND (ABS(creation_timestamp - " + currentTimeMillis + ") > CAST(" + b0.F.a(null).longValue() + " AS INTEGER)))", " OR ", "(upload_type != " + q5Var.zza() + " AND (ABS(creation_timestamp - " + currentTimeMillis + ") > CAST(" + e.x() + " AS INTEGER)))", ")");
    }

    public final long Y(String str) {
        long j10;
        SQLiteException e10;
        ContentValues contentValues;
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f("first_open_count");
        i();
        m();
        SQLiteDatabase q10 = q();
        q10.beginTransaction();
        try {
            try {
                j10 = u("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (j10 == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (q10.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        zzj().f37404i.c("Failed to insert column (got -1). appId", w0.o(str), "first_open_count");
                        return -1L;
                    }
                    j10 = 0;
                }
            } finally {
                q10.endTransaction();
            }
        } catch (SQLiteException e11) {
            j10 = 0;
            e10 = e11;
        }
        try {
            contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("first_open_count", Long.valueOf(1 + j10));
        } catch (SQLiteException e12) {
            e10 = e12;
            zzj().f37404i.d("Error inserting column. appId", w0.o(str), "first_open_count", e10);
            return j10;
        }
        if (q10.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
            zzj().f37404i.c("Failed to update column (got 0). appId", w0.o(str), "first_open_count");
            return -1L;
        }
        q10.setTransactionSuccessful();
        return j10;
    }

    public final long Z(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = q().rawQuery(str, strArr);
                if (rawQuery.moveToFirst()) {
                    long j10 = rawQuery.getLong(0);
                    rawQuery.close();
                    return j10;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e10) {
                zzj().f37404i.c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0097, code lost:
    
        zzj().f37404i.b("Read more than the max allowed user properties, ignoring excess", java.lang.Integer.valueOf(com.facebook.stetho.websocket.CloseCodes.NORMAL_CLOSURE));
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<b6> a0(String str, String str2, String str3) {
        String str4;
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                try {
                    arrayList2.add(str);
                    StringBuilder sb2 = new StringBuilder("app_id=?");
                    if (!TextUtils.isEmpty(str2)) {
                        str4 = str2;
                        try {
                            arrayList2.add(str4);
                            sb2.append(" and origin=?");
                        } catch (SQLiteException e10) {
                            e = e10;
                            zzj().f37404i.d("(2)Error querying user properties", w0.o(str), str4, e);
                            List<b6> emptyList = Collections.emptyList();
                            if (cursor != null) {
                            }
                            return emptyList;
                        }
                    } else {
                        str4 = str2;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        arrayList2.add(str3 + "*");
                        sb2.append(" and name glob ?");
                    }
                    cursor = q().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb2.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return arrayList;
                    }
                    while (true) {
                        if (arrayList.size() >= 1000) {
                            break;
                        }
                        String string = cursor.getString(0);
                        long j10 = cursor.getLong(1);
                        try {
                            try {
                                Object v4 = v(cursor, 2);
                                String string2 = cursor.getString(3);
                                if (v4 == null) {
                                    try {
                                        zzj().f37404i.d("(2)Read invalid user property value, ignoring it", w0.o(str), string2, str3);
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                        str4 = string2;
                                        zzj().f37404i.d("(2)Error querying user properties", w0.o(str), str4, e);
                                        List<b6> emptyList2 = Collections.emptyList();
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        return emptyList2;
                                    }
                                } else {
                                    arrayList.add(new b6(str, string2, string, j10, v4));
                                }
                                if (!cursor.moveToNext()) {
                                    break;
                                }
                                str4 = string2;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor != null) {
                                }
                                throw th;
                            }
                        } catch (SQLiteException e12) {
                            e = e12;
                        }
                    }
                    cursor.close();
                    return arrayList;
                } catch (SQLiteException e13) {
                    e = e13;
                    str4 = str2;
                    zzj().f37404i.d("(2)Error querying user properties", w0.o(str), str4, e);
                    List<b6> emptyList22 = Collections.emptyList();
                    if (cursor != null) {
                    }
                    return emptyList22;
                }
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e14) {
            e = e14;
        }
    }

    public final void b0(Bundle bundle, String str) {
        i();
        m();
        byte[] zzca = j().u(new w((d2) this.f15764b, "", str, "dep", 0L, 0L, bundle)).zzca();
        w0 zzj = zzj();
        zzj.f37411w.c("Saving default event parameters, appId, data size", f().b(str), Integer.valueOf(zzca.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", zzca);
        try {
            if (q().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                zzj().f37404i.b("Failed to insert default event parameters (got -1). appId", w0.o(str));
            }
        } catch (SQLiteException e10) {
            w0 zzj2 = zzj();
            zzj2.f37404i.c("Error storing default event parameters. appId", w0.o(str), e10);
        }
    }

    public final void c0(String str, ArrayList arrayList) {
        com.google.android.gms.common.internal.r.f(str);
        m();
        i();
        SQLiteDatabase q10 = q();
        try {
            long Z = Z("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, e().o(str, b0.H)));
            if (Z <= max) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Integer num = (Integer) arrayList.get(i10);
                if (num == null) {
                    return;
                }
                arrayList2.add(Integer.toString(num.intValue()));
            }
            q10.delete("audience_filter_values", a0.f.i("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", a0.f.i("(", TextUtils.join(",", arrayList2), ")"), " order by rowid desc limit -1 offset ?)"), new String[]{str, Integer.toString(max)});
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Database error querying filters. appId", w0.o(str), e10);
        }
    }

    public final void d0(String str, z2 z2Var) {
        com.google.android.gms.common.internal.r.j(str);
        com.google.android.gms.common.internal.r.j(z2Var);
        i();
        m();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", z2Var.o());
        contentValues.put("consent_source", Integer.valueOf(z2Var.f37465b));
        D(contentValues);
    }

    public final long e0(String str) {
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        return u("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
    }

    public final long f0(String str) {
        com.google.android.gms.common.internal.r.f(str);
        return u("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d g0(String str, String str2) {
        Cursor cursor;
        boolean z10;
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f(str2);
        i();
        m();
        Cursor cursor2 = null;
        try {
            try {
                cursor = q().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        try {
            if (!cursor.moveToFirst()) {
                cursor.close();
                return null;
            }
            String string = cursor.getString(0);
            if (string == null) {
                string = "";
            }
            String str3 = string;
            try {
                Object v4 = v(cursor, 1);
                if (cursor.getInt(2) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                String string2 = cursor.getString(3);
                long j10 = cursor.getLong(4);
                a6 j11 = j();
                byte[] blob = cursor.getBlob(5);
                Parcelable.Creator<z> creator = z.CREATOR;
                d dVar = new d(str, str3, new z5(str2, str3, cursor.getLong(8), v4), cursor.getLong(6), z10, string2, (z) j11.t(blob, creator), j10, (z) j().t(cursor.getBlob(7), creator), cursor.getLong(9), (z) j().t(cursor.getBlob(10), creator));
                if (cursor.moveToNext()) {
                    zzj().f37404i.c("Got multiple records for conditional property, expected one", w0.o(str), f().g(str2));
                }
                cursor.close();
                return dVar;
            } catch (SQLiteException e11) {
                e = e11;
                zzj().f37404i.d("Error querying conditional property", w0.o(str), f().g(str2), e);
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            }
        } catch (SQLiteException e12) {
            e = e12;
        } catch (Throwable th4) {
            th = th4;
            cursor2 = cursor;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0143: MOVE (r18 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:324), block:B:69:0x0143 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v h0(String str, String str2, String str3) {
        Cursor cursor;
        Cursor cursor2;
        Cursor cursor3;
        long j10;
        Long valueOf;
        Long valueOf2;
        Long valueOf3;
        Boolean valueOf4;
        long j11;
        com.google.android.gms.common.internal.r.f(str2);
        com.google.android.gms.common.internal.r.f(str3);
        i();
        m();
        Cursor cursor4 = null;
        try {
            try {
                boolean z10 = false;
                cursor = q().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    long j12 = cursor.getLong(0);
                    long j13 = cursor.getLong(1);
                    long j14 = cursor.getLong(2);
                    if (cursor.isNull(3)) {
                        j10 = 0;
                    } else {
                        j10 = cursor.getLong(3);
                    }
                    if (cursor.isNull(4)) {
                        valueOf = null;
                    } else {
                        valueOf = Long.valueOf(cursor.getLong(4));
                    }
                    if (cursor.isNull(5)) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(cursor.getLong(5));
                    }
                    if (cursor.isNull(6)) {
                        valueOf3 = null;
                    } else {
                        valueOf3 = Long.valueOf(cursor.getLong(6));
                    }
                    if (!cursor.isNull(7)) {
                        try {
                            if (cursor.getLong(7) == 1) {
                                z10 = true;
                            }
                            valueOf4 = Boolean.valueOf(z10);
                        } catch (SQLiteException e10) {
                            e = e10;
                            zzj().f37404i.d("Error querying events. appId", w0.o(str2), f().b(str3), e);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        }
                    } else {
                        valueOf4 = null;
                    }
                    if (cursor.isNull(8)) {
                        j11 = 0;
                    } else {
                        j11 = cursor.getLong(8);
                    }
                    cursor3 = cursor;
                    try {
                        v vVar = new v(str2, str3, j12, j13, j11, j14, j10, valueOf, valueOf2, valueOf3, valueOf4);
                        if (cursor3.moveToNext()) {
                            zzj().f37404i.b("Got multiple records for event aggregates, expected one. appId", w0.o(str2));
                        }
                        cursor3.close();
                        return vVar;
                    } catch (SQLiteException e11) {
                        e = e11;
                        cursor = cursor3;
                        zzj().f37404i.d("Error querying events. appId", w0.o(str2), f().b(str3), e);
                        if (cursor != null) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor4 = cursor3;
                        if (cursor4 != null) {
                            cursor4.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e12) {
                    e = e12;
                    cursor3 = cursor;
                } catch (Throwable th3) {
                    th = th3;
                    cursor3 = cursor;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor4 = cursor2;
            }
        } catch (SQLiteException e13) {
            e = e13;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final v i0(String str, String str2) {
        return h0("events", str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03df A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x046c A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TRY_LEAVE, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03b6 A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TRY_LEAVE, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0376 A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01f4 A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x018c A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0203 A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x026a A[Catch: SQLiteException -> 0x02c9, all -> 0x04ac, TryCatch #12 {all -> 0x04ac, blocks: (B:5:0x0081, B:10:0x008b, B:13:0x0094, B:15:0x009a, B:17:0x00a6, B:19:0x00b9, B:21:0x00c6, B:23:0x00d2, B:25:0x00e6, B:27:0x0128, B:31:0x0132, B:38:0x0182, B:41:0x0191, B:43:0x01c0, B:52:0x01e2, B:55:0x01f8, B:57:0x0203, B:58:0x0215, B:60:0x021b, B:62:0x0227, B:64:0x024f, B:66:0x0255, B:68:0x0261, B:70:0x026a, B:72:0x0272, B:81:0x0293, B:83:0x02a6, B:102:0x02d0, B:109:0x02ee, B:115:0x030a, B:117:0x0310, B:119:0x031c, B:126:0x033a, B:131:0x0345, B:133:0x034d, B:142:0x036e, B:148:0x039b, B:156:0x03d3, B:158:0x03df, B:160:0x03e7, B:166:0x040b, B:168:0x0411, B:173:0x0433, B:175:0x0439, B:177:0x0445, B:186:0x0463, B:188:0x046c, B:195:0x03b6, B:198:0x0376, B:201:0x037f, B:213:0x0233, B:218:0x01f4, B:223:0x018c, B:228:0x00de, B:229:0x00b2, B:234:0x0497), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l0 j0(String str) {
        Throwable th2;
        SQLiteException sQLiteException;
        Cursor cursor;
        boolean z10;
        long j10;
        boolean z11;
        long j11;
        boolean z12;
        boolean z13;
        long j12;
        long j13;
        boolean z14;
        long j14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Boolean valueOf;
        String string;
        boolean z19;
        byte[] blob;
        int i10;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        s5 s5Var = this.f37204c;
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        Cursor cursor2 = null;
        try {
            try {
                boolean z24 = true;
                cursor = q().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    try {
                        l0 l0Var = new l0(s5Var.f37288t, str);
                        d2 d2Var = l0Var.f37088a;
                        if (!zznm.zza() || !e().v(null, b0.X0) || s5Var.C(str).j(z2.a.ANALYTICS_STORAGE)) {
                            l0Var.r(cursor.getString(0));
                        }
                        l0Var.C(cursor.getString(1));
                        if (!zznm.zza() || !e().v(null, b0.X0) || s5Var.C(str).j(z2.a.AD_STORAGE)) {
                            l0Var.G(cursor.getString(2));
                        }
                        l0Var.P(cursor.getLong(3));
                        l0Var.Q(cursor.getLong(4));
                        l0Var.O(cursor.getLong(5));
                        l0Var.x(cursor.getString(6));
                        l0Var.v(cursor.getString(7));
                        l0Var.L(cursor.getLong(8));
                        l0Var.J(cursor.getLong(9));
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (!cursor.isNull(10) && cursor.getInt(10) == 0) {
                                                            z10 = false;
                                                            l0Var.s(z10);
                                                            l0Var.I(cursor.getLong(11));
                                                            l0Var.F(cursor.getLong(12));
                                                            l0Var.D(cursor.getLong(13));
                                                            l0Var.z(cursor.getLong(14));
                                                            l0Var.w(cursor.getLong(15));
                                                            j10 = cursor.getLong(16);
                                                            a2 a2Var = d2Var.f36895r;
                                                            d2.d(a2Var);
                                                            a2Var.i();
                                                            boolean z25 = l0Var.Q;
                                                            if (l0Var.S == j10) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            l0Var.Q = z25 | z11;
                                                            l0Var.S = j10;
                                                            if (!cursor.isNull(17)) {
                                                                j11 = -2147483648L;
                                                            } else {
                                                                j11 = cursor.getInt(17);
                                                            }
                                                            l0Var.q(j11);
                                                            l0Var.A(cursor.getString(18));
                                                            l0Var.B(cursor.getLong(19));
                                                            l0Var.H(cursor.getLong(20));
                                                            l0Var.E(cursor.getString(21));
                                                            if (cursor.isNull(23) && cursor.getInt(23) == 0) {
                                                                z12 = false;
                                                            } else {
                                                                z12 = true;
                                                            }
                                                            a2 a2Var2 = d2Var.f36895r;
                                                            d2.d(a2Var2);
                                                            a2Var2.i();
                                                            boolean z26 = l0Var.Q;
                                                            if (l0Var.f37102p == z12) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            l0Var.Q = z26 | z13;
                                                            l0Var.f37102p = z12;
                                                            l0Var.b(cursor.getString(24));
                                                            if (!cursor.isNull(25)) {
                                                                j12 = 0;
                                                            } else {
                                                                j12 = cursor.getLong(25);
                                                            }
                                                            l0Var.K(j12);
                                                            if (!cursor.isNull(26)) {
                                                                l0Var.c(Arrays.asList(cursor.getString(26).split(",", -1)));
                                                            }
                                                            if (zznm.zza() || !e().v(null, b0.X0) || s5Var.C(str).j(z2.a.ANALYTICS_STORAGE)) {
                                                                String string2 = cursor.getString(28);
                                                                a2 a2Var3 = d2Var.f36895r;
                                                                d2.d(a2Var3);
                                                                a2Var3.i();
                                                                l0Var.Q |= !Objects.equals(l0Var.u, string2);
                                                                l0Var.u = string2;
                                                            }
                                                            if (zzpu.zza() && e().v(null, b0.f36830w0)) {
                                                                h();
                                                                if (e6.m0(str)) {
                                                                    if (!cursor.isNull(29) && cursor.getInt(29) != 0) {
                                                                        z21 = true;
                                                                    } else {
                                                                        z21 = false;
                                                                    }
                                                                    try {
                                                                        a2 a2Var4 = d2Var.f36895r;
                                                                        d2.d(a2Var4);
                                                                        a2Var4.i();
                                                                        boolean z27 = l0Var.Q;
                                                                        if (l0Var.f37107v != z21) {
                                                                            z22 = true;
                                                                        } else {
                                                                            z22 = false;
                                                                        }
                                                                        l0Var.Q = z27 | z22;
                                                                        l0Var.f37107v = z21;
                                                                        l0Var.N(cursor.getLong(39));
                                                                        if (e().v(null, b0.f36832x0)) {
                                                                            String string3 = cursor.getString(36);
                                                                            try {
                                                                                a2 a2Var5 = d2Var.f36895r;
                                                                                d2.d(a2Var5);
                                                                                a2Var5.i();
                                                                                boolean z28 = l0Var.Q;
                                                                                if (l0Var.D != string3) {
                                                                                    z23 = true;
                                                                                } else {
                                                                                    z23 = false;
                                                                                }
                                                                                l0Var.Q = z28 | z23;
                                                                                l0Var.D = string3;
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                th2 = th;
                                                                                cursor2 = cursor;
                                                                                if (cursor2 != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                    }
                                                                }
                                                            }
                                                            j13 = cursor.getLong(30);
                                                            a2 a2Var6 = d2Var.f36895r;
                                                            d2.d(a2Var6);
                                                            a2Var6.i();
                                                            boolean z29 = l0Var.Q;
                                                            if (l0Var.f37108w == j13) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            l0Var.Q = z29 | z14;
                                                            l0Var.f37108w = j13;
                                                            j14 = cursor.getLong(31);
                                                            a2 a2Var7 = d2Var.f36895r;
                                                            d2.d(a2Var7);
                                                            a2Var7.i();
                                                            boolean z30 = l0Var.Q;
                                                            if (l0Var.f37109x == j14) {
                                                                z15 = true;
                                                            } else {
                                                                z15 = false;
                                                            }
                                                            l0Var.Q = z30 | z15;
                                                            l0Var.f37109x = j14;
                                                            if (zzpn.zza() && e().v(str, b0.G0)) {
                                                                i10 = cursor.getInt(32);
                                                                try {
                                                                    a2 a2Var8 = d2Var.f36895r;
                                                                    d2.d(a2Var8);
                                                                    a2Var8.i();
                                                                    boolean z31 = l0Var.Q;
                                                                    if (l0Var.f37110y == i10) {
                                                                        z20 = true;
                                                                    } else {
                                                                        z20 = false;
                                                                    }
                                                                    l0Var.Q = z31 | z20;
                                                                    l0Var.f37110y = i10;
                                                                    l0Var.u(cursor.getLong(35));
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    th2 = th;
                                                                    cursor2 = cursor;
                                                                    if (cursor2 != null) {
                                                                    }
                                                                }
                                                            }
                                                            if (cursor.isNull(33) && cursor.getInt(33) != 0) {
                                                                z16 = true;
                                                            } else {
                                                                z16 = false;
                                                            }
                                                            a2 a2Var9 = d2Var.f36895r;
                                                            d2.d(a2Var9);
                                                            a2Var9.i();
                                                            boolean z32 = l0Var.Q;
                                                            if (l0Var.f37111z == z16) {
                                                                z17 = true;
                                                            } else {
                                                                z17 = false;
                                                            }
                                                            l0Var.Q = z32 | z17;
                                                            l0Var.f37111z = z16;
                                                            if (!cursor.isNull(34)) {
                                                                valueOf = null;
                                                            } else {
                                                                if (cursor.getInt(34) != 0) {
                                                                    z18 = true;
                                                                } else {
                                                                    z18 = false;
                                                                }
                                                                valueOf = Boolean.valueOf(z18);
                                                            }
                                                            a2 a2Var10 = d2Var.f36895r;
                                                            d2.d(a2Var10);
                                                            a2Var10.i();
                                                            l0Var.Q |= !Objects.equals(l0Var.f37104r, valueOf);
                                                            l0Var.f37104r = valueOf;
                                                            l0Var.t(cursor.getInt(37));
                                                            l0Var.p(cursor.getInt(38));
                                                            if (!cursor.isNull(40)) {
                                                                string = "";
                                                            } else {
                                                                string = cursor.getString(40);
                                                                com.google.android.gms.common.internal.r.j(string);
                                                            }
                                                            a2 a2Var11 = d2Var.f36895r;
                                                            d2.d(a2Var11);
                                                            a2Var11.i();
                                                            boolean z33 = l0Var.Q;
                                                            if (l0Var.H == string) {
                                                                z19 = true;
                                                            } else {
                                                                z19 = false;
                                                            }
                                                            l0Var.Q = z33 | z19;
                                                            l0Var.H = string;
                                                            if (e().v(null, b0.V0)) {
                                                                if (!cursor.isNull(41)) {
                                                                    Long valueOf2 = Long.valueOf(cursor.getLong(41));
                                                                    try {
                                                                        a2 a2Var12 = d2Var.f36895r;
                                                                        d2.d(a2Var12);
                                                                        a2Var12.i();
                                                                        l0Var.Q |= !Objects.equals(l0Var.A, valueOf2);
                                                                        l0Var.A = valueOf2;
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        th2 = th;
                                                                        cursor2 = cursor;
                                                                        if (cursor2 != null) {
                                                                        }
                                                                    }
                                                                }
                                                                if (!cursor.isNull(42)) {
                                                                    Long valueOf3 = Long.valueOf(cursor.getLong(42));
                                                                    try {
                                                                        a2 a2Var13 = d2Var.f36895r;
                                                                        d2.d(a2Var13);
                                                                        a2Var13.i();
                                                                        l0Var.Q |= !Objects.equals(l0Var.B, valueOf3);
                                                                        l0Var.B = valueOf3;
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        th2 = th;
                                                                        cursor2 = cursor;
                                                                        if (cursor2 != null) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (zzov.zza() && e().v(str, b0.T0)) {
                                                                blob = cursor.getBlob(43);
                                                                try {
                                                                    a2 a2Var14 = d2Var.f36895r;
                                                                    d2.d(a2Var14);
                                                                    a2Var14.i();
                                                                    boolean z34 = l0Var.Q;
                                                                    if (l0Var.I != blob) {
                                                                        z24 = false;
                                                                    }
                                                                    l0Var.Q = z34 | z24;
                                                                    l0Var.I = blob;
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    th2 = th;
                                                                    cursor2 = cursor;
                                                                    if (cursor2 != null) {
                                                                        cursor2.close();
                                                                        throw th2;
                                                                    }
                                                                    throw th2;
                                                                }
                                                            }
                                                            l0Var.m();
                                                            if (cursor.moveToNext()) {
                                                                zzj().f37404i.b("Got multiple records for app, expected one. appId", w0.o(str));
                                                            }
                                                            cursor.close();
                                                            return l0Var;
                                                        }
                                                        a2 a2Var112 = d2Var.f36895r;
                                                        d2.d(a2Var112);
                                                        a2Var112.i();
                                                        boolean z332 = l0Var.Q;
                                                        if (l0Var.H == string) {
                                                        }
                                                        l0Var.Q = z332 | z19;
                                                        l0Var.H = string;
                                                        if (e().v(null, b0.V0)) {
                                                        }
                                                        if (zzov.zza()) {
                                                            blob = cursor.getBlob(43);
                                                            a2 a2Var142 = d2Var.f36895r;
                                                            d2.d(a2Var142);
                                                            a2Var142.i();
                                                            boolean z342 = l0Var.Q;
                                                            if (l0Var.I != blob) {
                                                            }
                                                            l0Var.Q = z342 | z24;
                                                            l0Var.I = blob;
                                                        }
                                                        l0Var.m();
                                                        if (cursor.moveToNext()) {
                                                        }
                                                        cursor.close();
                                                        return l0Var;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                    }
                                                    a2 a2Var102 = d2Var.f36895r;
                                                    d2.d(a2Var102);
                                                    a2Var102.i();
                                                    l0Var.Q |= !Objects.equals(l0Var.f37104r, valueOf);
                                                    l0Var.f37104r = valueOf;
                                                    l0Var.t(cursor.getInt(37));
                                                    l0Var.p(cursor.getInt(38));
                                                    if (!cursor.isNull(40)) {
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                }
                                                a2 a2Var92 = d2Var.f36895r;
                                                d2.d(a2Var92);
                                                a2Var92.i();
                                                boolean z322 = l0Var.Q;
                                                if (l0Var.f37111z == z16) {
                                                }
                                                l0Var.Q = z322 | z17;
                                                l0Var.f37111z = z16;
                                                if (!cursor.isNull(34)) {
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                            }
                                            a2 a2Var72 = d2Var.f36895r;
                                            d2.d(a2Var72);
                                            a2Var72.i();
                                            boolean z302 = l0Var.Q;
                                            if (l0Var.f37109x == j14) {
                                            }
                                            l0Var.Q = z302 | z15;
                                            l0Var.f37109x = j14;
                                            if (zzpn.zza()) {
                                                i10 = cursor.getInt(32);
                                                a2 a2Var82 = d2Var.f36895r;
                                                d2.d(a2Var82);
                                                a2Var82.i();
                                                boolean z312 = l0Var.Q;
                                                if (l0Var.f37110y == i10) {
                                                }
                                                l0Var.Q = z312 | z20;
                                                l0Var.f37110y = i10;
                                                l0Var.u(cursor.getLong(35));
                                            }
                                            if (cursor.isNull(33)) {
                                            }
                                            z16 = false;
                                        } catch (Throwable th12) {
                                            th = th12;
                                        }
                                        a2 a2Var62 = d2Var.f36895r;
                                        d2.d(a2Var62);
                                        a2Var62.i();
                                        boolean z292 = l0Var.Q;
                                        if (l0Var.f37108w == j13) {
                                        }
                                        l0Var.Q = z292 | z14;
                                        l0Var.f37108w = j13;
                                        j14 = cursor.getLong(31);
                                    } catch (Throwable th13) {
                                        th = th13;
                                    }
                                    a2 a2Var32 = d2Var.f36895r;
                                    d2.d(a2Var32);
                                    a2Var32.i();
                                    l0Var.Q |= !Objects.equals(l0Var.u, string2);
                                    l0Var.u = string2;
                                    if (zzpu.zza()) {
                                        h();
                                        if (e6.m0(str)) {
                                        }
                                    }
                                    j13 = cursor.getLong(30);
                                } catch (Throwable th14) {
                                    th = th14;
                                    th2 = th;
                                    cursor2 = cursor;
                                    if (cursor2 != null) {
                                    }
                                }
                                a2 a2Var22 = d2Var.f36895r;
                                d2.d(a2Var22);
                                a2Var22.i();
                                boolean z262 = l0Var.Q;
                                if (l0Var.f37102p == z12) {
                                }
                                l0Var.Q = z262 | z13;
                                l0Var.f37102p = z12;
                                l0Var.b(cursor.getString(24));
                                if (!cursor.isNull(25)) {
                                }
                                l0Var.K(j12);
                                if (!cursor.isNull(26)) {
                                }
                                if (zznm.zza()) {
                                }
                                String string22 = cursor.getString(28);
                            } catch (Throwable th15) {
                                th = th15;
                            }
                            a2 a2Var15 = d2Var.f36895r;
                            d2.d(a2Var15);
                            a2Var15.i();
                            boolean z252 = l0Var.Q;
                            if (l0Var.S == j10) {
                            }
                            l0Var.Q = z252 | z11;
                            l0Var.S = j10;
                            if (!cursor.isNull(17)) {
                            }
                            l0Var.q(j11);
                            l0Var.A(cursor.getString(18));
                            l0Var.B(cursor.getLong(19));
                            l0Var.H(cursor.getLong(20));
                            l0Var.E(cursor.getString(21));
                            if (cursor.isNull(23)) {
                            }
                            z12 = true;
                        } catch (Throwable th16) {
                            th = th16;
                        }
                        z10 = true;
                        l0Var.s(z10);
                        l0Var.I(cursor.getLong(11));
                        l0Var.F(cursor.getLong(12));
                        l0Var.D(cursor.getLong(13));
                        l0Var.z(cursor.getLong(14));
                        l0Var.w(cursor.getLong(15));
                        j10 = cursor.getLong(16);
                    } catch (Throwable th17) {
                        th = th17;
                    }
                } catch (SQLiteException e10) {
                    sQLiteException = e10;
                    zzj().f37404i.c("Error querying app. appId", w0.o(str), sQLiteException);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th18) {
                th = th18;
            }
        } catch (SQLiteException e11) {
            sQLiteException = e11;
            cursor = null;
        } catch (Throwable th19) {
            th2 = th19;
            if (cursor2 != null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b6 k0(String str, String str2) {
        Cursor cursor;
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f(str2);
        i();
        m();
        Cursor cursor2 = null;
        try {
            try {
                cursor = q().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return null;
                }
                long j10 = cursor.getLong(0);
                try {
                    Object v4 = v(cursor, 1);
                    if (v4 == null) {
                        cursor.close();
                        return null;
                    }
                    b6 b6Var = new b6(str, cursor.getString(2), str2, j10, v4);
                    if (cursor.moveToNext()) {
                        zzj().f37404i.b("Got multiple records for user property, expected one. appId", w0.o(str));
                    }
                    cursor.close();
                    return b6Var;
                } catch (SQLiteException e10) {
                    e = e10;
                    zzj().f37404i.d("Error querying user property. appId", w0.o(str), f().g(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (SQLiteException e11) {
                e = e11;
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    public final z2 l0(String str) {
        com.google.android.gms.common.internal.r.j(str);
        i();
        m();
        return z2.k(x("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final void m0(String str, String str2) {
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f(str2);
        i();
        m();
        try {
            q().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            zzj().f37404i.d("Error deleting user property. appId", w0.o(str), f().g(str2), e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z2 n0(String str) {
        SQLiteException e10;
        Cursor cursor;
        com.google.android.gms.common.internal.r.j(str);
        i();
        m();
        String[] strArr = {str};
        Cursor cursor2 = null;
        r7 = null;
        r7 = null;
        z2 z2Var = null;
        try {
            cursor = q().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", strArr);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        zzj().f37411w.a("No data found");
                        cursor.close();
                    } else {
                        z2Var = z2.d(cursor.getInt(1), cursor.getString(0));
                        cursor.close();
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    zzj().f37404i.b("Error querying database.", e10);
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (z2Var != null) {
                    }
                }
            } catch (Throwable th2) {
                Cursor cursor3 = cursor;
                th = th2;
                cursor2 = cursor3;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
            }
            throw th;
        }
        if (z2Var != null) {
            return z2.f37463c;
        }
        return z2Var;
    }

    @Override // yb.o5
    public final boolean o() {
        return false;
    }

    public final void o0(String str, String str2) {
        com.google.android.gms.common.internal.r.f(str2);
        i();
        m();
        try {
            q().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error deleting snapshot. appId", w0.o(str2), e10);
        }
    }

    public final long p() {
        Cursor cursor = null;
        try {
            try {
                cursor = q().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return -1L;
                }
                long j10 = cursor.getLong(0);
                cursor.close();
                return j10;
            } catch (SQLiteException e10) {
                zzj().f37404i.b("Error querying raw events", e10);
                if (cursor != null) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final x5 p0(String str) {
        Cursor cursor;
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        Cursor cursor2 = null;
        if (zzpu.zza() && !e().v(null, b0.A0)) {
            return null;
        }
        try {
            cursor = q().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count"}, "app_id=? AND NOT " + X(), new String[]{str}, null, null, "creation_timestamp ASC", "1");
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    String string = cursor.getString(3);
                    if (TextUtils.isEmpty(string)) {
                        zzj().f37410v.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
                        cursor.close();
                        return null;
                    }
                    try {
                        zzfy.zzj.zza zzaVar = (zzfy.zzj.zza) a6.w(zzfy.zzj.zzb(), cursor.getBlob(2));
                        q5 q5Var = q5.values()[cursor.getInt(5)];
                        if ((q5Var == q5.SGTM || q5Var == q5.GOOGLE_ANALYTICS) && cursor.getInt(6) > 0) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<zzfy.zzk> it = zzaVar.zzd().iterator();
                            while (it.hasNext()) {
                                zzfy.zzk.zza zzcd = it.next().zzcd();
                                zzcd.zzi(cursor.getInt(6));
                                arrayList.add((zzfy.zzk) ((zzjt) zzcd.zzai()));
                            }
                            zzaVar.zzb();
                            zzaVar.zza(arrayList);
                        }
                        HashMap hashMap = new HashMap();
                        String string2 = cursor.getString(4);
                        if (string2 != null) {
                            String[] split = string2.split("\r\n");
                            int length = split.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    break;
                                }
                                String str2 = split[i10];
                                if (str2.isEmpty()) {
                                    break;
                                }
                                String[] split2 = str2.split("=", 2);
                                if (split2.length != 2) {
                                    zzj().f37404i.b("Invalid upload header: ", str2);
                                    break;
                                }
                                hashMap.put(split2[0], split2[1]);
                                i10++;
                            }
                        }
                        x5 x5Var = new x5(cursor.getLong(0), (zzfy.zzj) ((zzjt) zzaVar.zzai()), string, hashMap, q5Var);
                        cursor.close();
                        return x5Var;
                    } catch (IOException e10) {
                        zzj().f37404i.c("Failed to queued MeasurementBatch from upload_queue. appId", str, e10);
                        cursor.close();
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e11) {
                e = e11;
                zzj().f37404i.c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            }
        } catch (SQLiteException e12) {
            e = e12;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final SQLiteDatabase q() {
        i();
        try {
            return this.f37036e.getWritableDatabase();
        } catch (SQLiteException e10) {
            zzj().f37407r.b("Error opening database", e10);
            throw e10;
        }
    }

    public final List<b6> q0(String str) {
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = q().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return arrayList;
                }
                do {
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j10 = cursor.getLong(2);
                    Object v4 = v(cursor, 3);
                    if (v4 == null) {
                        zzj().f37404i.b("Read invalid user property value, ignoring it. appId", w0.o(str));
                    } else {
                        arrayList.add(new b6(str, str2, string, j10, v4));
                    }
                } while (cursor.moveToNext());
                cursor.close();
                return arrayList;
            } catch (SQLiteException e10) {
                zzj().f37404i.c("Error querying user properties. appId", w0.o(str), e10);
                List<b6> emptyList = Collections.emptyList();
                if (cursor != null) {
                    cursor.close();
                }
                return emptyList;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String r() {
        Throwable th2;
        Cursor cursor;
        ?? q10 = q();
        try {
            try {
                cursor = q10.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(0);
                        cursor.close();
                        return string;
                    }
                    cursor.close();
                    return null;
                } catch (SQLiteException e10) {
                    e = e10;
                    zzj().f37404i.b("Database error getting next bundle app id", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (q10 != 0) {
                    q10.close();
                }
                throw th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursor = null;
        } catch (Throwable th4) {
            th2 = th4;
            q10 = 0;
            if (q10 != 0) {
            }
            throw th2;
        }
    }

    public final void r0() {
        m();
        q().beginTransaction();
    }

    public final long s(zzfy.zzk zzkVar) {
        i();
        m();
        com.google.android.gms.common.internal.r.j(zzkVar);
        com.google.android.gms.common.internal.r.f(zzkVar.zzz());
        byte[] zzca = zzkVar.zzca();
        long q10 = j().q(zzca);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzkVar.zzz());
        contentValues.put("metadata_fingerprint", Long.valueOf(q10));
        contentValues.put("metadata", zzca);
        try {
            q().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return q10;
        } catch (SQLiteException e10) {
            w0 zzj = zzj();
            zzj.f37404i.c("Error storing raw event metadata. appId", w0.o(zzkVar.zzz()), e10);
            throw e10;
        }
    }

    public final void s0(String str) {
        i();
        m();
        try {
            q().execSQL("delete from default_event_params where app_id=?", new String[]{str});
        } catch (SQLiteException e10) {
            zzj().f37404i.b("Error clearing default event params", e10);
        }
    }

    public final long t(String str) {
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        try {
            return q().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, e().o(str, b0.f36818q))))});
        } catch (SQLiteException e10) {
            zzj().f37404i.c("Error deleting over the limit events. appId", w0.o(str), e10);
            return 0L;
        }
    }

    public final void t0(String str) {
        v i02;
        o0("events_snapshot", str);
        Cursor cursor = null;
        try {
            try {
                cursor = q().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return;
                }
                do {
                    String string = cursor.getString(0);
                    if (string != null && (i02 = i0(str, string)) != null) {
                        L("events_snapshot", i02);
                    }
                } while (cursor.moveToNext());
                cursor.close();
            } catch (SQLiteException e10) {
                zzj().f37404i.c("Error creating snapshot. appId", w0.o(str), e10);
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final long u(String str, String[] strArr, long j10) {
        Cursor cursor = null;
        try {
            try {
                cursor = q().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    long j11 = cursor.getLong(0);
                    cursor.close();
                    return j11;
                }
                cursor.close();
                return j10;
            } catch (SQLiteException e10) {
                zzj().f37404i.c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0098, code lost:
    
        if ("_v".equals(r14) != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2 A[LOOP:0: B:17:0x0064->B:36:0x00c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[EDGE_INSN: B:37:0x00ac->B:38:0x00ac BREAK  A[LOOP:0: B:17:0x0064->B:36:0x00c2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0(String str) {
        Cursor cursor;
        boolean z10;
        boolean z11;
        v h02;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        v i02 = i0(str, "_f");
        v i03 = i0(str, "_v");
        o0("events", str);
        int i10 = 0;
        Cursor cursor2 = null;
        try {
            cursor = q().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
        } catch (SQLiteException e10) {
            e = e10;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (!cursor.moveToFirst()) {
                cursor.close();
                if (i02 != null) {
                    L("events", i02);
                } else if (i03 != null) {
                    L("events", i03);
                }
                o0("events_snapshot", str);
                return;
            }
            boolean z12 = false;
            boolean z13 = false;
            while (true) {
                try {
                    String string = cursor.getString(i10);
                    if (e().v(null, b0.Z0)) {
                        if (cursor.getLong(1) >= 1) {
                            if (!"_f".equals(string)) {
                                if ("_v".equals(string)) {
                                    z13 = true;
                                }
                            } else {
                                z12 = true;
                            }
                        }
                        if (string != null && (h02 = h0("events_snapshot", str, string)) != null) {
                            L("events", h02);
                        }
                        if (cursor.moveToNext()) {
                            break;
                        } else {
                            i10 = 0;
                        }
                    } else {
                        if (!"_f".equals(string)) {
                        }
                        z12 = true;
                        if (string != null) {
                            L("events", h02);
                        }
                        if (cursor.moveToNext()) {
                        }
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    z10 = z12;
                    z11 = z13;
                    try {
                        zzj().f37404i.c("Error querying snapshot. appId", w0.o(str), e);
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (z10 && i02 != null) {
                            L("events", i02);
                        } else if (!z11 && i03 != null) {
                            L("events", i03);
                        }
                        o0("events_snapshot", str);
                    } catch (Throwable th3) {
                        th = th3;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (z10 && i02 != null) {
                            L("events", i02);
                        } else if (!z11 && i03 != null) {
                            L("events", i03);
                        }
                        o0("events_snapshot", str);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z10 = z12;
                    z11 = z13;
                    if (cursor != null) {
                    }
                    if (z10) {
                    }
                    if (!z11) {
                        L("events", i03);
                    }
                    o0("events_snapshot", str);
                    throw th;
                }
            }
            cursor.close();
            if (!z12 && i02 != null) {
                L("events", i02);
            } else if (!z13 && i03 != null) {
                L("events", i03);
            }
            o0("events_snapshot", str);
        } catch (SQLiteException e12) {
            e = e12;
            cursor2 = cursor;
            cursor = cursor2;
            z10 = false;
            z11 = false;
            zzj().f37404i.c("Error querying snapshot. appId", w0.o(str), e);
            if (cursor != null) {
            }
            if (z10) {
            }
            if (!z11) {
                L("events", i03);
            }
            o0("events_snapshot", str);
        } catch (Throwable th5) {
            th = th5;
            cursor2 = cursor;
            cursor = cursor2;
            z10 = false;
            z11 = false;
            if (cursor != null) {
            }
            if (z10) {
            }
            if (!z11) {
            }
            o0("events_snapshot", str);
            throw th;
        }
    }

    public final Object v(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            w0 zzj = zzj();
                            zzj.f37404i.b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                            return null;
                        }
                        zzj().f37404i.a("Loaded invalid blob type value, ignoring it");
                        return null;
                    }
                    return cursor.getString(i10);
                }
                return Double.valueOf(cursor.getDouble(i10));
            }
            return Long.valueOf(cursor.getLong(i10));
        }
        zzj().f37404i.a("Loaded invalid null value from database");
        return null;
    }

    public final boolean v0(String str) {
        if ((zzpu.zza() && !e().v(null, b0.A0)) || Z(a0.a.k("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ", X()), new String[]{str}) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String w(long j10) {
        Cursor cursor;
        i();
        m();
        Cursor cursor2 = null;
        try {
            try {
                cursor = q().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(j10)});
                try {
                    if (!cursor.moveToFirst()) {
                        zzj().f37411w.a("No expired configs for apps with pending events");
                        cursor.close();
                        return null;
                    }
                    String string = cursor.getString(0);
                    cursor.close();
                    return string;
                } catch (SQLiteException e10) {
                    e = e10;
                    zzj().f37404i.b("Error selecting expired configs", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = j10;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    public final void w0() {
        m();
        q().endTransaction();
    }

    public final String x(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = q().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    String string = cursor.getString(0);
                    cursor.close();
                    return string;
                }
                cursor.close();
                return "";
            } catch (SQLiteException e10) {
                zzj().f37404i.c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final void x0() {
        i();
        m();
        if (!W()) {
            return;
        }
        s5 s5Var = this.f37204c;
        long a10 = s5Var.f37285q.f37471f.a();
        ((mp.t) zzb()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (Math.abs(elapsedRealtime - a10) > b0.f36835z.a(null).longValue()) {
            s5Var.f37285q.f37471f.b(elapsedRealtime);
            i();
            m();
            if (W()) {
                SQLiteDatabase q10 = q();
                ((mp.t) zzb()).getClass();
                int delete = q10.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(e.x())});
                if (delete > 0) {
                    zzj().f37411w.b("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016f A[EDGE_INSN: B:60:0x016f->B:26:0x016f BREAK  A[LOOP:0: B:17:0x0054->B:73:0x016c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List y(int i10, int i11, String str) {
        boolean z10;
        boolean z11;
        byte[] U;
        boolean z12;
        long j10;
        long j11;
        i();
        m();
        int i12 = 1;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.b(z10);
        if (i11 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.android.gms.common.internal.r.b(z11);
        com.google.android.gms.common.internal.r.f(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = q().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i10));
                if (!query.moveToFirst()) {
                    List emptyList = Collections.emptyList();
                    query.close();
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                while (true) {
                    long j12 = query.getLong(0);
                    try {
                        U = j().U(query.getBlob(i12));
                    } catch (IOException e10) {
                        zzj().f37404i.c("Failed to unzip queued bundle. appId", w0.o(str), e10);
                    }
                    if (!arrayList.isEmpty() && U.length + i13 > i11) {
                        break;
                    }
                    try {
                        zzfy.zzk.zza zzaVar = (zzfy.zzk.zza) a6.w(zzfy.zzk.zzw(), U);
                        if (!arrayList.isEmpty()) {
                            zzfy.zzk zzkVar = (zzfy.zzk) ((Pair) arrayList.get(0)).first;
                            zzfy.zzk zzkVar2 = (zzfy.zzk) ((zzjt) zzaVar.zzai());
                            if (zzkVar.zzae().equals(zzkVar2.zzae()) && zzkVar.zzad().equals(zzkVar2.zzad()) && zzkVar.zzau() == zzkVar2.zzau() && zzkVar.zzaf().equals(zzkVar2.zzaf())) {
                                Iterator<zzfy.zzo> it = zzkVar.zzas().iterator();
                                while (true) {
                                    j10 = -1;
                                    if (it.hasNext()) {
                                        zzfy.zzo next = it.next();
                                        if ("_npa".equals(next.zzg())) {
                                            j11 = next.zzc();
                                            break;
                                        }
                                    } else {
                                        j11 = -1;
                                        break;
                                    }
                                }
                                Iterator<zzfy.zzo> it2 = zzkVar2.zzas().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    zzfy.zzo next2 = it2.next();
                                    if ("_npa".equals(next2.zzg())) {
                                        j10 = next2.zzc();
                                        break;
                                    }
                                }
                                if (j11 == j10) {
                                    z12 = true;
                                    if (!z12) {
                                        break;
                                    }
                                }
                            }
                            z12 = false;
                            if (!z12) {
                            }
                        }
                        if (!query.isNull(2)) {
                            zzaVar.zzi(query.getInt(2));
                        }
                        i13 += U.length;
                        arrayList.add(Pair.create((zzfy.zzk) ((zzjt) zzaVar.zzai()), Long.valueOf(j12)));
                    } catch (IOException e11) {
                        zzj().f37404i.c("Failed to merge queued bundle. appId", w0.o(str), e11);
                    }
                    if (!query.moveToNext() || i13 > i11) {
                        break;
                    }
                    i12 = 1;
                }
                query.close();
                return arrayList;
            } catch (SQLiteException e12) {
                zzj().f37404i.c("Error querying bundles. appId", w0.o(str), e12);
                List emptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyList2;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final void y0() {
        m();
        q().setTransactionSuccessful();
    }

    public final List<d> z(String str, String str2, String str3) {
        com.google.android.gms.common.internal.r.f(str);
        i();
        m();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb2.append(" and name glob ?");
        }
        return A(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }
}
