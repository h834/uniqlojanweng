package ah;

import ag.e0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import bh.j;
import com.google.android.gms.common.api.internal.b;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* compiled from: RemoteConfigComponent.java */
/* loaded from: classes2.dex */
public final class h implements dh.a {

    /* renamed from: j, reason: collision with root package name */
    public static final Random f1005j = new Random();

    /* renamed from: k, reason: collision with root package name */
    public static final HashMap f1006k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1007a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f1008b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f1009c;

    /* renamed from: d, reason: collision with root package name */
    public final fe.f f1010d;

    /* renamed from: e, reason: collision with root package name */
    public final gg.c f1011e;

    /* renamed from: f, reason: collision with root package name */
    public final ge.b f1012f;

    /* renamed from: g, reason: collision with root package name */
    public final fg.b<je.a> f1013g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f1014i;

    /* compiled from: RemoteConfigComponent.java */
    /* loaded from: classes2.dex */
    public static class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public static final AtomicReference<a> f1015a = new AtomicReference<>();

        @Override // com.google.android.gms.common.api.internal.b.a
        public final void a(boolean z10) {
            Random random = h.f1005j;
            synchronized (h.class) {
                Iterator it = h.f1006k.values().iterator();
                while (it.hasNext()) {
                    ((d) it.next()).h(z10);
                }
            }
        }
    }

    public h() {
        throw null;
    }

    public h(Context context, @me.b ScheduledExecutorService scheduledExecutorService, fe.f fVar, gg.c cVar, ge.b bVar, fg.b<je.a> bVar2) {
        boolean z10;
        this.f1007a = new HashMap();
        this.f1014i = new HashMap();
        this.f1008b = context;
        this.f1009c = scheduledExecutorService;
        this.f1010d = fVar;
        this.f1011e = cVar;
        this.f1012f = bVar;
        this.f1013g = bVar2;
        fVar.a();
        this.h = fVar.f13784c.f13795b;
        AtomicReference<a> atomicReference = a.f1015a;
        Application application = (Application) context.getApplicationContext();
        AtomicReference<a> atomicReference2 = a.f1015a;
        if (atomicReference2.get() == null) {
            a aVar = new a();
            while (true) {
                if (atomicReference2.compareAndSet(null, aVar)) {
                    z10 = true;
                    break;
                } else if (atomicReference2.get() != null) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                com.google.android.gms.common.api.internal.b.b(application);
                com.google.android.gms.common.api.internal.b.f8514e.a(aVar);
            }
        }
        Tasks.call(scheduledExecutorService, new a8.g(this, 3));
    }

    @Override // dh.a
    public final void a(@NonNull ue.c cVar) {
        ch.b bVar = c("firebase").f999k;
        bVar.f7436d.add(cVar);
        Task<bh.c> b9 = bVar.f7433a.b();
        b9.addOnSuccessListener(bVar.f7435c, new e0(1, bVar, b9, cVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized d b(fe.f fVar, String str, gg.c cVar, ge.b bVar, ScheduledExecutorService scheduledExecutorService, bh.b bVar2, bh.b bVar3, bh.b bVar4, com.google.firebase.remoteconfig.internal.b bVar5, bh.e eVar, com.google.firebase.remoteconfig.internal.c cVar2, ch.b bVar6) {
        boolean z10;
        ge.b bVar7;
        if (!this.f1007a.containsKey(str)) {
            if (str.equals("firebase")) {
                fVar.a();
                if (fVar.f13783b.equals("[DEFAULT]")) {
                    z10 = true;
                    if (!z10) {
                        bVar7 = bVar;
                    } else {
                        bVar7 = null;
                    }
                    Context context = this.f1008b;
                    synchronized (this) {
                        d dVar = new d(cVar, bVar7, scheduledExecutorService, bVar2, bVar3, bVar4, bVar5, eVar, cVar2, new bh.f(fVar, cVar, bVar5, bVar3, context, str, cVar2, this.f1009c), bVar6);
                        bVar3.b();
                        bVar4.b();
                        bVar2.b();
                        this.f1007a.put(str, dVar);
                        f1006k.put(str, dVar);
                    }
                }
            }
            z10 = false;
            if (!z10) {
            }
            Context context2 = this.f1008b;
            synchronized (this) {
            }
        }
        return (d) this.f1007a.get(str);
    }

    public final synchronized d c(String str) {
        bh.b d5;
        bh.b d10;
        bh.b d11;
        com.google.firebase.remoteconfig.internal.c cVar;
        bh.e eVar;
        final j jVar;
        d5 = d(str, "fetch");
        d10 = d(str, "activate");
        d11 = d(str, "defaults");
        cVar = new com.google.firebase.remoteconfig.internal.c(this.f1008b.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", this.h, str, "settings"), 0));
        eVar = new bh.e(this.f1009c, d10, d11);
        fe.f fVar = this.f1010d;
        fg.b<je.a> bVar = this.f1013g;
        fVar.a();
        if (fVar.f13783b.equals("[DEFAULT]") && str.equals("firebase")) {
            jVar = new j(bVar);
        } else {
            jVar = null;
        }
        if (jVar != null) {
            mb.b bVar2 = new mb.b() { // from class: ah.g
                @Override // mb.b
                public final void a(String str2, bh.c cVar2) {
                    JSONObject optJSONObject;
                    j jVar2 = j.this;
                    je.a aVar = jVar2.f6810a.get();
                    if (aVar != null) {
                        JSONObject jSONObject = cVar2.f6786e;
                        if (jSONObject.length() >= 1) {
                            JSONObject jSONObject2 = cVar2.f6783b;
                            if (jSONObject2.length() >= 1 && (optJSONObject = jSONObject.optJSONObject(str2)) != null) {
                                String optString = optJSONObject.optString("choiceId");
                                if (!optString.isEmpty()) {
                                    synchronized (jVar2.f6811b) {
                                        if (!optString.equals(jVar2.f6811b.get(str2))) {
                                            jVar2.f6811b.put(str2, optString);
                                            Bundle bundle = new Bundle();
                                            bundle.putString("arm_key", str2);
                                            bundle.putString("arm_value", jSONObject2.optString(str2));
                                            bundle.putString("personalization_id", optJSONObject.optString("personalizationId"));
                                            bundle.putInt("arm_index", optJSONObject.optInt("armIndex", -1));
                                            bundle.putString("group", optJSONObject.optString("group"));
                                            aVar.c("fp", "personalization_assignment", bundle);
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putString("_fpid", optString);
                                            aVar.c("fp", "_fpc", bundle2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            };
            synchronized (eVar.f6796a) {
                eVar.f6796a.add(bVar2);
            }
        }
        return b(this.f1010d, str, this.f1011e, this.f1012f, this.f1009c, d5, d10, d11, e(str, d5, cVar), eVar, cVar, new ch.b(d10, new ch.a(d10, d11), this.f1009c));
    }

    public final bh.b d(String str, String str2) {
        bh.g gVar;
        bh.b bVar;
        String format = String.format("%s_%s_%s_%s.json", "frc", this.h, str, str2);
        ScheduledExecutorService scheduledExecutorService = this.f1009c;
        Context context = this.f1008b;
        HashMap hashMap = bh.g.f6803c;
        synchronized (bh.g.class) {
            HashMap hashMap2 = bh.g.f6803c;
            if (!hashMap2.containsKey(format)) {
                hashMap2.put(format, new bh.g(context, format));
            }
            gVar = (bh.g) hashMap2.get(format);
        }
        HashMap hashMap3 = bh.b.f6776d;
        synchronized (bh.b.class) {
            String str3 = gVar.f6805b;
            HashMap hashMap4 = bh.b.f6776d;
            if (!hashMap4.containsKey(str3)) {
                hashMap4.put(str3, new bh.b(scheduledExecutorService, gVar));
            }
            bVar = (bh.b) hashMap4.get(str3);
        }
        return bVar;
    }

    public final synchronized com.google.firebase.remoteconfig.internal.b e(String str, bh.b bVar, com.google.firebase.remoteconfig.internal.c cVar) {
        gg.c cVar2;
        fg.b gVar;
        fg.b bVar2;
        ScheduledExecutorService scheduledExecutorService;
        Random random;
        String str2;
        fe.f fVar;
        cVar2 = this.f1011e;
        fe.f fVar2 = this.f1010d;
        fVar2.a();
        if (fVar2.f13783b.equals("[DEFAULT]")) {
            gVar = this.f1013g;
        } else {
            gVar = new re.g(3);
        }
        bVar2 = gVar;
        scheduledExecutorService = this.f1009c;
        random = f1005j;
        fe.f fVar3 = this.f1010d;
        fVar3.a();
        str2 = fVar3.f13784c.f13794a;
        fVar = this.f1010d;
        fVar.a();
        return new com.google.firebase.remoteconfig.internal.b(cVar2, bVar2, scheduledExecutorService, random, bVar, new ConfigFetchHttpClient(this.f1008b, fVar.f13784c.f13795b, str2, str, cVar.f10156a.getLong("fetch_timeout_in_seconds", 60L), cVar.f10156a.getLong("fetch_timeout_in_seconds", 60L)), cVar, this.f1014i);
    }
}
