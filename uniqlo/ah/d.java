package ah;

import a2.k;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import gl.i;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import se.l;

/* compiled from: FirebaseRemoteConfig.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ge.b f990a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f991b;

    /* renamed from: c, reason: collision with root package name */
    public final bh.b f992c;

    /* renamed from: d, reason: collision with root package name */
    public final bh.b f993d;

    /* renamed from: e, reason: collision with root package name */
    public final bh.b f994e;

    /* renamed from: f, reason: collision with root package name */
    public final com.google.firebase.remoteconfig.internal.b f995f;

    /* renamed from: g, reason: collision with root package name */
    public final bh.e f996g;
    public final com.google.firebase.remoteconfig.internal.c h;

    /* renamed from: i, reason: collision with root package name */
    public final gg.c f997i;

    /* renamed from: j, reason: collision with root package name */
    public final bh.f f998j;

    /* renamed from: k, reason: collision with root package name */
    public final ch.b f999k;

    public d(gg.c cVar, ge.b bVar, ScheduledExecutorService scheduledExecutorService, bh.b bVar2, bh.b bVar3, bh.b bVar4, com.google.firebase.remoteconfig.internal.b bVar5, bh.e eVar, com.google.firebase.remoteconfig.internal.c cVar2, bh.f fVar, ch.b bVar6) {
        this.f997i = cVar;
        this.f990a = bVar;
        this.f991b = scheduledExecutorService;
        this.f992c = bVar2;
        this.f993d = bVar3;
        this.f994e = bVar4;
        this.f995f = bVar5;
        this.f996g = eVar;
        this.h = cVar2;
        this.f998j = fVar;
        this.f999k = bVar6;
    }

    public static ArrayList j(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
            arrayList.add(hashMap);
        }
        return arrayList;
    }

    @NonNull
    public final Task<Boolean> a() {
        com.google.firebase.remoteconfig.internal.b bVar = this.f995f;
        com.google.firebase.remoteconfig.internal.c cVar = bVar.f10150g;
        cVar.getClass();
        return bVar.a(cVar.f10156a.getLong("minimum_fetch_interval_in_seconds", com.google.firebase.remoteconfig.internal.b.f10142i)).onSuccessTask(l.INSTANCE, new k(21)).onSuccessTask(this.f991b, new i(this, 11));
    }

    @NonNull
    public final HashMap b() {
        bh.i iVar;
        bh.e eVar = this.f996g;
        eVar.getClass();
        HashSet hashSet = new HashSet();
        bh.b bVar = eVar.f6798c;
        hashSet.addAll(bh.e.b(bVar));
        bh.b bVar2 = eVar.f6799d;
        hashSet.addAll(bh.e.b(bVar2));
        HashMap hashMap = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String d5 = bh.e.d(bVar, str);
            if (d5 != null) {
                eVar.a(bVar.c(), str);
                iVar = new bh.i(d5, 2);
            } else {
                String d10 = bh.e.d(bVar2, str);
                if (d10 != null) {
                    iVar = new bh.i(d10, 1);
                } else {
                    bh.e.e(str, "FirebaseRemoteConfigValue");
                    iVar = new bh.i("", 0);
                }
            }
            hashMap.put(str, iVar);
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r3.matcher(r0).matches() != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(@NonNull String str) {
        bh.e eVar = this.f996g;
        bh.b bVar = eVar.f6798c;
        String d5 = bh.e.d(bVar, str);
        Pattern pattern = bh.e.f6795f;
        Pattern pattern2 = bh.e.f6794e;
        if (d5 != null) {
            if (pattern2.matcher(d5).matches()) {
                eVar.a(bVar.c(), str);
                return true;
            }
            if (pattern.matcher(d5).matches()) {
                eVar.a(bVar.c(), str);
                return false;
            }
        }
        String d10 = bh.e.d(eVar.f6799d, str);
        if (d10 != null) {
            if (!pattern2.matcher(d10).matches()) {
            }
            return true;
        }
        bh.e.e(str, "Boolean");
        return false;
    }

    @NonNull
    public final bh.h d() {
        bh.h hVar;
        com.google.firebase.remoteconfig.internal.c cVar = this.h;
        synchronized (cVar.f10157b) {
            long j10 = cVar.f10156a.getLong("last_fetch_time_in_millis", -1L);
            int i10 = cVar.f10156a.getInt("last_fetch_status", 0);
            int[] iArr = com.google.firebase.remoteconfig.internal.b.f10143j;
            long j11 = cVar.f10156a.getLong("fetch_timeout_in_seconds", 60L);
            if (j11 >= 0) {
                long j12 = cVar.f10156a.getLong("minimum_fetch_interval_in_seconds", com.google.firebase.remoteconfig.internal.b.f10142i);
                if (j12 >= 0) {
                    hVar = new bh.h(j10, i10);
                } else {
                    throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j12 + " is an invalid argument");
                }
            } else {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j11)));
            }
        }
        return hVar;
    }

    @NonNull
    public final TreeSet e(@NonNull String str) {
        bh.e eVar = this.f996g;
        eVar.getClass();
        TreeSet treeSet = new TreeSet();
        bh.c c10 = eVar.f6798c.c();
        if (c10 != null) {
            treeSet.addAll(bh.e.c(c10, str));
        }
        bh.c c11 = eVar.f6799d.c();
        if (c11 != null) {
            treeSet.addAll(bh.e.c(c11, str));
        }
        return treeSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f(@NonNull String str) {
        Long valueOf;
        bh.e eVar = this.f996g;
        bh.b bVar = eVar.f6798c;
        bh.c c10 = bVar.c();
        Long l10 = null;
        if (c10 != null) {
            try {
                valueOf = Long.valueOf(c10.f6783b.getLong(str));
            } catch (JSONException unused) {
            }
            if (valueOf == null) {
                eVar.a(bVar.c(), str);
                return valueOf.longValue();
            }
            bh.c c11 = eVar.f6799d.c();
            if (c11 != null) {
                try {
                    l10 = Long.valueOf(c11.f6783b.getLong(str));
                } catch (JSONException unused2) {
                }
            }
            if (l10 != null) {
                return l10.longValue();
            }
            bh.e.e(str, "Long");
            return 0L;
        }
        valueOf = null;
        if (valueOf == null) {
        }
    }

    @NonNull
    public final String g(@NonNull String str) {
        bh.e eVar = this.f996g;
        bh.b bVar = eVar.f6798c;
        String d5 = bh.e.d(bVar, str);
        if (d5 != null) {
            eVar.a(bVar.c(), str);
            return d5;
        }
        String d10 = bh.e.d(eVar.f6799d, str);
        if (d10 == null) {
            bh.e.e(str, "String");
            return "";
        }
        return d10;
    }

    public final void h(boolean z10) {
        bh.f fVar = this.f998j;
        synchronized (fVar) {
            fVar.f6801b.f10170e = z10;
            if (!z10) {
                synchronized (fVar) {
                    if (!fVar.f6800a.isEmpty()) {
                        fVar.f6801b.e(0L);
                    }
                }
            }
        }
    }

    @NonNull
    public final void i(@NonNull Map map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                hashMap.put((String) entry.getKey(), new String((byte[]) value));
            } else {
                hashMap.put((String) entry.getKey(), value.toString());
            }
        }
        try {
            Date date = bh.c.h;
            new JSONObject();
            this.f994e.d(new bh.c(new JSONObject(hashMap), bh.c.h, new JSONArray(), new JSONObject(), 0L, new JSONArray())).onSuccessTask(l.INSTANCE, new a2.d(23));
        } catch (JSONException e10) {
            Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e10);
            Tasks.forResult(null);
        }
    }
}
