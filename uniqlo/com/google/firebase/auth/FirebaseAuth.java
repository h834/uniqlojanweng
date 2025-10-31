package com.google.firebase.auth;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.p002firebaseauthapi.zzabj;
import com.google.android.gms.internal.p002firebaseauthapi.zzadg;
import com.google.android.gms.internal.p002firebaseauthapi.zzadn;
import com.google.android.gms.internal.p002firebaseauthapi.zzaer;
import com.google.android.gms.internal.p002firebaseauthapi.zzafb;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.android.gms.internal.p002firebaseauthapi.zzagm;
import com.google.android.gms.internal.p002firebaseauthapi.zzahr;
import com.google.android.gms.internal.p002firebaseauthapi.zzzh;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import eb.n;
import fe.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pe.k;
import pe.o;
import pe.p;
import pe.r0;
import pe.w;
import qe.a0;
import qe.f0;
import qe.g;
import qe.h;
import qe.i0;
import qe.i1;
import qe.k0;
import qe.n0;
import qe.o0;
import qe.q;
import qe.t;
import qe.t0;
import qe.v0;
import qe.w0;
import qe.x0;
import qe.z;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public class FirebaseAuth implements qe.b {

    /* renamed from: a, reason: collision with root package name */
    public final f f9830a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f9831b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f9832c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f9833d;

    /* renamed from: e, reason: collision with root package name */
    public final zzabj f9834e;

    /* renamed from: f, reason: collision with root package name */
    public pe.f f9835f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f9836g;
    public final Object h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f9837i;

    /* renamed from: j, reason: collision with root package name */
    public String f9838j;

    /* renamed from: k, reason: collision with root package name */
    public f0 f9839k;

    /* renamed from: l, reason: collision with root package name */
    public final RecaptchaAction f9840l;

    /* renamed from: m, reason: collision with root package name */
    public final RecaptchaAction f9841m;

    /* renamed from: n, reason: collision with root package name */
    public final RecaptchaAction f9842n;

    /* renamed from: o, reason: collision with root package name */
    public final RecaptchaAction f9843o;

    /* renamed from: p, reason: collision with root package name */
    public final k0 f9844p;

    /* renamed from: q, reason: collision with root package name */
    public final o0 f9845q;

    /* renamed from: r, reason: collision with root package name */
    public final qe.c f9846r;

    /* renamed from: s, reason: collision with root package name */
    public final fg.b<oe.a> f9847s;

    /* renamed from: t, reason: collision with root package name */
    public final fg.b<of.d> f9848t;
    public i0 u;

    /* renamed from: v, reason: collision with root package name */
    public final Executor f9849v;

    /* renamed from: w, reason: collision with root package name */
    public final Executor f9850w;

    /* renamed from: x, reason: collision with root package name */
    public final Executor f9851x;

    /* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    /* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    /* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
    /* loaded from: classes2.dex */
    public class c implements v0 {
        public c() {
        }

        @Override // qe.v0
        public final void a(zzagl zzaglVar, pe.f fVar) {
            r.j(zzaglVar);
            r.j(fVar);
            fVar.e0(zzaglVar);
            FirebaseAuth firebaseAuth = FirebaseAuth.this;
            firebaseAuth.getClass();
            FirebaseAuth.e(firebaseAuth, fVar, zzaglVar, true, false);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
    /* loaded from: classes2.dex */
    public class d implements t, v0 {
        public d() {
        }

        @Override // qe.v0
        public final void a(zzagl zzaglVar, pe.f fVar) {
            r.j(zzaglVar);
            r.j(fVar);
            fVar.e0(zzaglVar);
            FirebaseAuth firebaseAuth = FirebaseAuth.this;
            firebaseAuth.getClass();
            FirebaseAuth.e(firebaseAuth, fVar, zzaglVar, true, true);
        }

        @Override // qe.t
        public final void zza(Status status) {
            int i10 = status.f8490a;
            if (i10 == 17011 || i10 == 17021 || i10 == 17005 || i10 == 17091) {
                FirebaseAuth.this.b();
            }
        }
    }

    public FirebaseAuth() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0, types: [qe.n0, com.google.firebase.auth.FirebaseAuth$d] */
    /* JADX WARN: Type inference failed for: r5v1, types: [qe.n0, com.google.firebase.auth.FirebaseAuth$d] */
    /* JADX WARN: Type inference failed for: r5v3, types: [qe.n0, com.google.firebase.auth.FirebaseAuth$d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FirebaseAuth(@NonNull f fVar, @NonNull fg.b bVar, @NonNull fg.b bVar2, @NonNull @me.b Executor executor, @NonNull @me.c Executor executor2, @NonNull @me.c ScheduledExecutorService scheduledExecutorService, @NonNull @me.d Executor executor3) {
        g gVar;
        String string;
        f fVar2;
        pe.b bVar3;
        JSONObject jSONObject;
        zzabj zzabjVar = new zzabj(fVar, executor, scheduledExecutorService);
        fVar.a();
        k0 k0Var = new k0(fVar.f13782a, fVar.f());
        o0 o0Var = o0.f28415b;
        qe.c cVar = qe.c.f28338b;
        this.f9831b = new CopyOnWriteArrayList();
        this.f9832c = new CopyOnWriteArrayList();
        this.f9833d = new CopyOnWriteArrayList();
        this.h = new Object();
        this.f9837i = new Object();
        this.f9840l = RecaptchaAction.custom("getOobCode");
        this.f9841m = RecaptchaAction.custom("signInWithPassword");
        this.f9842n = RecaptchaAction.custom("signUpPassword");
        this.f9843o = RecaptchaAction.custom("sendVerificationCode");
        RecaptchaAction.custom("mfaSmsEnrollment");
        RecaptchaAction.custom("mfaSmsSignIn");
        this.f9830a = fVar;
        this.f9834e = zzabjVar;
        this.f9844p = k0Var;
        this.f9836g = new x0();
        r.j(o0Var);
        this.f9845q = o0Var;
        r.j(cVar);
        this.f9846r = cVar;
        this.f9847s = bVar;
        this.f9848t = bVar2;
        this.f9849v = executor;
        this.f9850w = executor2;
        this.f9851x = executor3;
        String string2 = k0Var.f28400a.getString("com.google.firebase.auth.FIREBASE_USER", null);
        if (!TextUtils.isEmpty(string2)) {
            try {
                jSONObject = new JSONObject(string2);
            } catch (Exception unused) {
            }
            if (jSONObject.has("type") && "com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(jSONObject.optString("type"))) {
                gVar = k0Var.a(jSONObject);
                this.f9835f = gVar;
                boolean z10 = false;
                if (gVar != null) {
                    k0 k0Var2 = this.f9844p;
                    k0Var2.getClass();
                    String string3 = k0Var2.f28400a.getString(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", gVar.f28363b.f28383a), null);
                    zzagl zzb = string3 != null ? zzagl.zzb(string3) : null;
                    if (zzb != null) {
                        e(this, this.f9835f, zzb, false, false);
                    }
                }
                a0 a0Var = this.f9845q.f28416a;
                a0Var.getClass();
                f fVar3 = this.f9830a;
                fVar3.a();
                SharedPreferences sharedPreferences = fVar3.f13782a.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
                string = sharedPreferences.getString("firebaseAppName", "");
                fVar2 = this.f9830a;
                fVar2.a();
                if (fVar2.f13783b.equals(string)) {
                    return;
                }
                if (sharedPreferences.contains("verifyAssertionRequest")) {
                    String string4 = sharedPreferences.getString("verifyAssertionRequest", "");
                    Parcelable.Creator<zzahr> creator = zzahr.CREATOR;
                    byte[] decode = string4 == null ? null : Base64.decode(string4, 10);
                    r.j(creator);
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(decode, 0, decode.length);
                    obtain.setDataPosition(0);
                    zzahr createFromParcel = creator.createFromParcel(obtain);
                    obtain.recycle();
                    zzahr zzahrVar = createFromParcel;
                    String string5 = sharedPreferences.getString("operation", "");
                    String string6 = sharedPreferences.getString("tenantId", null);
                    String string7 = sharedPreferences.getString("firebaseUserUid", "");
                    a0Var.f28332b = sharedPreferences.getLong("timestamp", 0L);
                    if (string6 != null) {
                        r.f(string6);
                        synchronized (this.f9837i) {
                            this.f9838j = string6;
                        }
                        zzahrVar.zzb(string6);
                    }
                    string5.getClass();
                    char c10 = 65535;
                    switch (string5.hashCode()) {
                        case -98509410:
                            if (string5.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case 175006864:
                            if (string5.equals("com.google.firebase.auth.internal.NONGMSCORE_LINK")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 1450464913:
                            if (string5.equals("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN")) {
                                c10 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            if (this.f9835f.a0().equals(string7)) {
                                pe.f fVar4 = this.f9835f;
                                pe.o0 Z = pe.o0.Z(zzahrVar);
                                r.j(fVar4);
                                pe.c Y = Z.Y();
                                if (Y instanceof pe.d) {
                                    pe.d dVar = (pe.d) Y;
                                    if ("password".equals(!TextUtils.isEmpty(dVar.f27400b) ? "password" : "emailLink")) {
                                        String str = dVar.f27399a;
                                        String str2 = dVar.f27400b;
                                        r.f(str2);
                                        String Z2 = fVar4.Z();
                                        new e(this, str, true, fVar4, str2, Z2).a(this, Z2, this.f9841m);
                                        break;
                                    } else {
                                        String str3 = dVar.f27401c;
                                        r.f(str3);
                                        int i10 = pe.b.f27391c;
                                        r.f(str3);
                                        try {
                                            bVar3 = new pe.b(str3);
                                        } catch (IllegalArgumentException unused2) {
                                            bVar3 = null;
                                        }
                                        if (bVar3 != null && !TextUtils.equals(this.f9838j, bVar3.f27393b)) {
                                            z10 = true;
                                        }
                                        if (z10) {
                                            Tasks.forException(zzadg.zza(new Status(17072, null, null, null)));
                                            break;
                                        } else {
                                            new com.google.firebase.auth.a(this, true, fVar4, dVar).a(this, this.f9838j, this.f9840l);
                                            break;
                                        }
                                    }
                                } else if (Y instanceof o) {
                                    this.f9834e.zzb(this.f9830a, fVar4, (o) Y, this.f9838j, (n0) new d());
                                    break;
                                } else {
                                    this.f9834e.zzc(this.f9830a, fVar4, Y, fVar4.Z(), new d());
                                    break;
                                }
                            }
                            break;
                        case 1:
                            if (this.f9835f.a0().equals(string7)) {
                                pe.f fVar5 = this.f9835f;
                                pe.o0 Z3 = pe.o0.Z(zzahrVar);
                                r.j(fVar5);
                                if (Z3 instanceof pe.d) {
                                    new com.google.firebase.auth.b((qe.e) this, fVar5, (pe.d) Z3.Y()).a(this, fVar5.Z(), this.f9842n);
                                    break;
                                } else {
                                    this.f9834e.zza(this.f9830a, fVar5, Z3.Y(), (String) null, (n0) new d());
                                    break;
                                }
                            }
                            break;
                        case 2:
                            a(pe.o0.Z(zzahrVar));
                            break;
                    }
                    a0.b(sharedPreferences);
                    return;
                }
                if (sharedPreferences.contains("recaptchaToken")) {
                    String string8 = sharedPreferences.getString("recaptchaToken", "");
                    String string9 = sharedPreferences.getString("operation", "");
                    a0Var.f28332b = sharedPreferences.getLong("timestamp", 0L);
                    string9.getClass();
                    if (!string9.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA")) {
                        a0Var.f28331a = null;
                    } else {
                        a0Var.f28331a = Tasks.forResult(string8);
                    }
                    a0.b(sharedPreferences);
                    return;
                }
                if (sharedPreferences.contains("statusCode")) {
                    Status status = new Status(sharedPreferences.getInt("statusCode", 17062), sharedPreferences.getString("statusMessage", ""), null, null);
                    a0Var.f28332b = sharedPreferences.getLong("timestamp", 0L);
                    a0.b(sharedPreferences);
                    Tasks.forException(zzadg.zza(status));
                    return;
                }
                return;
            }
        }
        gVar = null;
        this.f9835f = gVar;
        boolean z102 = false;
        if (gVar != null) {
        }
        a0 a0Var2 = this.f9845q.f28416a;
        a0Var2.getClass();
        f fVar32 = this.f9830a;
        fVar32.a();
        SharedPreferences sharedPreferences2 = fVar32.f13782a.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        string = sharedPreferences2.getString("firebaseAppName", "");
        fVar2 = this.f9830a;
        fVar2.a();
        if (fVar2.f13783b.equals(string)) {
        }
    }

    public static void c(@NonNull FirebaseException firebaseException, @NonNull p pVar, @NonNull String str) {
        Log.e("FirebaseAuth", "Invoking verification failure callback for phone number/uid - " + str);
        pVar.f27427d.execute(new n(7, zzaer.zza(str, pVar.f27426c, null), firebaseException));
    }

    public static void d(FirebaseAuth firebaseAuth, pe.f fVar) {
        if (fVar != null) {
            Log.d("FirebaseAuth", "Notifying auth state listeners about user ( " + fVar.a0() + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        }
        firebaseAuth.f9851x.execute(new com.google.firebase.auth.d(firebaseAuth));
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(FirebaseAuth firebaseAuth, pe.f fVar, zzagl zzaglVar, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        pe.f fVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        r.j(fVar);
        r.j(zzaglVar);
        boolean z14 = firebaseAuth.f9835f != null && fVar.a0().equals(firebaseAuth.f9835f.a0());
        if (!z14 && z11) {
            return;
        }
        pe.f fVar3 = firebaseAuth.f9835f;
        if (fVar3 == null) {
            z13 = true;
            z12 = true;
        } else {
            z12 = !z14 || (fVar3.h0().zzc().equals(zzaglVar.zzc()) ^ true);
            z13 = !z14;
        }
        String str = null;
        if (firebaseAuth.f9835f != null) {
            String a02 = fVar.a0();
            pe.f fVar4 = firebaseAuth.f9835f;
            if (a02.equals(fVar4 == null ? null : fVar4.a0())) {
                firebaseAuth.f9835f.c0(fVar.Y());
                if (!fVar.b0()) {
                    firebaseAuth.f9835f.f0();
                }
                z zVar = fVar.X().f28391a.f28373t;
                if (zVar != null) {
                    arrayList2 = new ArrayList();
                    Iterator<pe.t> it = zVar.f28456a.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(it.next());
                    }
                    Iterator<w> it2 = zVar.f28457b.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(it2.next());
                    }
                } else {
                    arrayList2 = new ArrayList();
                }
                List<pe.f0> zzf = fVar.zzf();
                firebaseAuth.f9835f.i0(arrayList2);
                firebaseAuth.f9835f.g0(zzf);
                if (z10) {
                    k0 k0Var = firebaseAuth.f9844p;
                    pe.f fVar5 = firebaseAuth.f9835f;
                    k0Var.getClass();
                    r.j(fVar5);
                    ib.a aVar = k0Var.f28401b;
                    JSONObject jSONObject = new JSONObject();
                    if (g.class.isAssignableFrom(fVar5.getClass())) {
                        g gVar = (g) fVar5;
                        try {
                            jSONObject.put("cachedTokenState", gVar.zze());
                            f e10 = f.e(gVar.f28364c);
                            e10.a();
                            jSONObject.put("applicationName", e10.f13783b);
                            jSONObject.put("type", "com.google.firebase.auth.internal.DefaultFirebaseUser");
                            if (gVar.f28366e != null) {
                                JSONArray jSONArray = new JSONArray();
                                List<i1> list = gVar.f28366e;
                                int size = list.size();
                                if (list.size() > 30) {
                                    aVar.f("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", 30, Integer.valueOf(list.size()));
                                    size = 30;
                                }
                                boolean z15 = false;
                                for (int i10 = 0; i10 < size; i10++) {
                                    i1 i1Var = list.get(i10);
                                    if (i1Var.f28384b.equals("firebase")) {
                                        z15 = true;
                                    }
                                    if (i10 == size - 1 && !z15) {
                                        break;
                                    }
                                    jSONArray.put(i1Var.Y());
                                }
                                if (!z15) {
                                    int i11 = size - 1;
                                    while (true) {
                                        if (i11 >= list.size() || i11 < 0) {
                                            break;
                                        }
                                        i1 i1Var2 = list.get(i11);
                                        if (i1Var2.f28384b.equals("firebase")) {
                                            jSONArray.put(i1Var2.Y());
                                            z15 = true;
                                            break;
                                        } else {
                                            if (i11 == list.size() - 1) {
                                                jSONArray.put(i1Var2.Y());
                                            }
                                            i11++;
                                        }
                                    }
                                    if (!z15) {
                                        aVar.f("Malformed user object! No Firebase Auth provider id found. Provider user info list size: %d, trimmed size: %d", Integer.valueOf(list.size()), Integer.valueOf(size));
                                        if (list.size() < 5) {
                                            StringBuilder sb2 = new StringBuilder("Provider user info list:\n");
                                            Iterator<i1> it3 = list.iterator();
                                            while (it3.hasNext()) {
                                                sb2.append(String.format("Provider - %s\n", it3.next().f28384b));
                                            }
                                            aVar.f(sb2.toString(), new Object[0]);
                                        }
                                    }
                                }
                                jSONObject.put("userInfos", jSONArray);
                            }
                            jSONObject.put("anonymous", gVar.b0());
                            jSONObject.put("version", "2");
                            h hVar = gVar.f28370q;
                            if (hVar != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("lastSignInTimestamp", hVar.f28378a);
                                    jSONObject2.put("creationTimestamp", hVar.f28379b);
                                } catch (JSONException unused) {
                                }
                                jSONObject.put("userMetadata", jSONObject2);
                            }
                            z zVar2 = gVar.f28373t;
                            if (zVar2 != null) {
                                arrayList = new ArrayList();
                                Iterator<pe.t> it4 = zVar2.f28456a.iterator();
                                while (it4.hasNext()) {
                                    arrayList.add(it4.next());
                                }
                                Iterator<w> it5 = zVar2.f28457b.iterator();
                                while (it5.hasNext()) {
                                    arrayList.add(it5.next());
                                }
                            } else {
                                arrayList = new ArrayList();
                            }
                            if (!arrayList.isEmpty()) {
                                JSONArray jSONArray2 = new JSONArray();
                                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                                    jSONArray2.put(((k) arrayList.get(i12)).Y());
                                }
                                jSONObject.put("userMultiFactorInfo", jSONArray2);
                            }
                            List<pe.f0> list2 = gVar.u;
                            if (list2 != null && !list2.isEmpty()) {
                                JSONArray jSONArray3 = new JSONArray();
                                for (int i13 = 0; i13 < list2.size(); i13++) {
                                    pe.f0 f0Var = list2.get(i13);
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("credentialId", f0Var.f27405a);
                                    jSONObject3.put("name", f0Var.f27406b);
                                    jSONObject3.put("displayName", f0Var.f27407c);
                                    jSONArray3.put(jSONObject3);
                                }
                                jSONObject.put("passkeyInfo", jSONArray3);
                            }
                            str = jSONObject.toString();
                        } catch (Exception e11) {
                            Log.wtf(aVar.f16976a, aVar.d("Failed to turn object into JSON", new Object[0]), e11);
                            throw new zzzh(e11);
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        a0.a.r(k0Var.f28400a, "com.google.firebase.auth.FIREBASE_USER", str);
                    }
                }
                if (z12) {
                    pe.f fVar6 = firebaseAuth.f9835f;
                    if (fVar6 != null) {
                        fVar6.e0(zzaglVar);
                    }
                    h(firebaseAuth, firebaseAuth.f9835f);
                }
                if (z13) {
                    d(firebaseAuth, firebaseAuth.f9835f);
                }
                if (z10) {
                    k0 k0Var2 = firebaseAuth.f9844p;
                    k0Var2.getClass();
                    k0Var2.f28400a.edit().putString(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", fVar.a0()), zzaglVar.zzf()).apply();
                }
                fVar2 = firebaseAuth.f9835f;
                if (fVar2 == null) {
                    if (firebaseAuth.u == null) {
                        f fVar7 = firebaseAuth.f9830a;
                        r.j(fVar7);
                        firebaseAuth.u = new i0(fVar7);
                    }
                    i0 i0Var = firebaseAuth.u;
                    zzagl h02 = fVar2.h0();
                    i0Var.getClass();
                    if (h02 == null) {
                        return;
                    }
                    long zza = h02.zza();
                    if (zza <= 0) {
                        zza = 3600;
                    }
                    long zzb = (zza * 1000) + h02.zzb();
                    q qVar = i0Var.f28382a;
                    qVar.f28419a = zzb;
                    qVar.f28420b = -1L;
                    return;
                }
                return;
            }
        }
        firebaseAuth.f9835f = fVar;
        if (z10) {
        }
        if (z12) {
        }
        if (z13) {
        }
        if (z10) {
        }
        fVar2 = firebaseAuth.f9835f;
        if (fVar2 == null) {
        }
    }

    public static void f(@NonNull p pVar) {
        boolean z10;
        Task<t0> forResult;
        Task<String> task;
        pVar.getClass();
        final String str = pVar.f27428e;
        r.f(str);
        if (pVar.f27430g != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (zzaer.zza(str, pVar.f27426c, pVar.f27429f, pVar.f27427d)) {
                return;
            }
        }
        final FirebaseAuth firebaseAuth = pVar.f27424a;
        final qe.c cVar = firebaseAuth.f9846r;
        final Activity activity = pVar.f27429f;
        f fVar = firebaseAuth.f9830a;
        fVar.a();
        final boolean zza = zzadn.zza(fVar.f13782a);
        boolean z11 = pVar.h;
        boolean z12 = pVar.f27431i;
        final RecaptchaAction recaptchaAction = firebaseAuth.f9843o;
        cVar.getClass();
        final o0 o0Var = o0.f28415b;
        if (!zzafb.zza(fVar)) {
            firebaseAuth.f9836g.getClass();
            Log.i("c", "ForceRecaptchaV2Flow from phoneAuthOptions = " + z11 + ", ForceRecaptchav2Flow from firebaseSettings = false");
            final TaskCompletionSource<t0> taskCompletionSource = new TaskCompletionSource<>();
            a0 a0Var = o0Var.f28416a;
            a0Var.getClass();
            if (System.currentTimeMillis() - a0Var.f28332b < 3600000) {
                task = a0Var.f28331a;
            } else {
                task = null;
            }
            if (task != null) {
                if (task.isSuccessful()) {
                    forResult = Tasks.forResult(new w0(task.getResult(), null, null));
                } else {
                    Log.e("c", "Error in previous reCAPTCHAV2 flow: " + task.getException().getMessage());
                    Log.e("c", "Continuing with application verification as normal");
                }
            }
            if (!z11 && !z12) {
                if (firebaseAuth.f9839k == null) {
                    firebaseAuth.f9839k = new f0(fVar, firebaseAuth);
                }
                firebaseAuth.f9839k.a(firebaseAuth.f9838j, Boolean.FALSE).continueWithTask(new o1.d(25, 0)).addOnCompleteListener(new OnCompleteListener() { // from class: qe.j0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task2) {
                        boolean z13;
                        String str2;
                        TaskCompletionSource<t0> taskCompletionSource2 = taskCompletionSource;
                        String str3 = str;
                        Activity activity2 = activity;
                        boolean z14 = zza;
                        o0 o0Var2 = o0Var;
                        c cVar2 = c.this;
                        cVar2.getClass();
                        if (!task2.isSuccessful()) {
                            Log.e("c", "Failed to initialize reCAPTCHA config: " + task2.getException().getMessage());
                        }
                        FirebaseAuth firebaseAuth2 = firebaseAuth;
                        if (firebaseAuth2.g() != null) {
                            f0 g4 = firebaseAuth2.g();
                            synchronized (g4.f28351a) {
                                zzagm zzagmVar = g4.f28353c;
                                if (zzagmVar != null && zzagmVar.zzc("PHONE_PROVIDER")) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                            }
                            if (z13) {
                                f0 g10 = firebaseAuth2.g();
                                synchronized (firebaseAuth2.f9837i) {
                                    str2 = firebaseAuth2.f9838j;
                                }
                                g10.b(str2, Boolean.FALSE, recaptchaAction).addOnSuccessListener(new p0(taskCompletionSource2)).addOnFailureListener(new q0(cVar2, firebaseAuth2, str3, activity2, z14, o0Var2, taskCompletionSource2));
                                return;
                            }
                        }
                        cVar2.b(firebaseAuth2, str3, activity2, z14, false, o0Var2, taskCompletionSource2);
                    }
                });
            } else {
                cVar.b(firebaseAuth, str, activity, zza, z11, o0Var, taskCompletionSource);
            }
            forResult = taskCompletionSource.getTask();
        } else {
            forResult = Tasks.forResult(new w0(null, null, null));
        }
        forResult.addOnCompleteListener(new r0(firebaseAuth, pVar, str));
    }

    @NonNull
    @Keep
    public static FirebaseAuth getInstance() {
        return (FirebaseAuth) f.d().b(FirebaseAuth.class);
    }

    public static void h(FirebaseAuth firebaseAuth, pe.f fVar) {
        String str;
        if (fVar != null) {
            Log.d("FirebaseAuth", "Notifying id token listeners about user ( " + fVar.a0() + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        }
        if (fVar != null) {
            str = fVar.zzd();
        } else {
            str = null;
        }
        firebaseAuth.f9851x.execute(new com.google.firebase.auth.c(firebaseAuth, new kg.b(str)));
    }

    @NonNull
    public final Task<Object> a(@NonNull pe.c cVar) {
        pe.b bVar;
        pe.c Y = cVar.Y();
        if (Y instanceof pe.d) {
            pe.d dVar = (pe.d) Y;
            boolean z10 = true;
            if (!(!TextUtils.isEmpty(dVar.f27401c))) {
                String str = dVar.f27399a;
                String str2 = dVar.f27400b;
                r.j(str2);
                String str3 = this.f9838j;
                return new e(this, str, false, null, str2, str3).a(this, str3, this.f9841m);
            }
            String str4 = dVar.f27401c;
            r.f(str4);
            int i10 = pe.b.f27391c;
            r.f(str4);
            try {
                bVar = new pe.b(str4);
            } catch (IllegalArgumentException unused) {
                bVar = null;
            }
            if (bVar == null || TextUtils.equals(this.f9838j, bVar.f27393b)) {
                z10 = false;
            }
            if (z10) {
                return Tasks.forException(zzadg.zza(new Status(17072, null, null, null)));
            }
            return new com.google.firebase.auth.a(this, false, null, dVar).a(this, this.f9838j, this.f9840l);
        }
        boolean z11 = Y instanceof o;
        f fVar = this.f9830a;
        zzabj zzabjVar = this.f9834e;
        if (z11) {
            return zzabjVar.zza(fVar, (o) Y, this.f9838j, (v0) new c());
        }
        return zzabjVar.zza(fVar, Y, this.f9838j, new c());
    }

    public final void b() {
        k0 k0Var = this.f9844p;
        r.j(k0Var);
        pe.f fVar = this.f9835f;
        SharedPreferences sharedPreferences = k0Var.f28400a;
        if (fVar != null) {
            sharedPreferences.edit().remove(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", fVar.a0())).apply();
            this.f9835f = null;
        }
        sharedPreferences.edit().remove("com.google.firebase.auth.FIREBASE_USER").apply();
        h(this, null);
        d(this, null);
        i0 i0Var = this.u;
        if (i0Var != null) {
            q qVar = i0Var.f28382a;
            qVar.f28421c.removeCallbacks(qVar.f28422d);
        }
    }

    public final synchronized f0 g() {
        return this.f9839k;
    }

    @NonNull
    @Keep
    public static FirebaseAuth getInstance(@NonNull f fVar) {
        return (FirebaseAuth) fVar.b(FirebaseAuth.class);
    }
}
