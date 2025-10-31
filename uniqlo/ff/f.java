package ff;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicReference;
import l2.m;
import org.json.JSONObject;
import xe.a0;

/* compiled from: SettingsController.java */
/* loaded from: classes2.dex */
public final class f implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13815a;

    /* renamed from: b, reason: collision with root package name */
    public final i f13816b;

    /* renamed from: c, reason: collision with root package name */
    public final hb.b f13817c;

    /* renamed from: d, reason: collision with root package name */
    public final dt.i f13818d;

    /* renamed from: e, reason: collision with root package name */
    public final m f13819e;

    /* renamed from: f, reason: collision with root package name */
    public final j f13820f;

    /* renamed from: g, reason: collision with root package name */
    public final a0 f13821g;
    public final AtomicReference<c> h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicReference<TaskCompletionSource<c>> f13822i;

    public f(Context context, i iVar, dt.i iVar2, hb.b bVar, m mVar, b bVar2, a0 a0Var) {
        AtomicReference<c> atomicReference = new AtomicReference<>();
        this.h = atomicReference;
        this.f13822i = new AtomicReference<>(new TaskCompletionSource());
        this.f13815a = context;
        this.f13816b = iVar;
        this.f13818d = iVar2;
        this.f13817c = bVar;
        this.f13819e = mVar;
        this.f13820f = bVar2;
        this.f13821g = a0Var;
        atomicReference.set(a.b(iVar2));
    }

    public static void c(JSONObject jSONObject, String str) {
        StringBuilder o10 = a0.a.o(str);
        o10.append(jSONObject.toString());
        String sb2 = o10.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", sb2, null);
        }
    }

    public final c a(d dVar) {
        boolean z10;
        c cVar = null;
        try {
            if (!d.SKIP_CACHE_LOOKUP.equals(dVar)) {
                JSONObject n10 = this.f13819e.n();
                if (n10 != null) {
                    c d5 = this.f13817c.d(n10);
                    if (d5 != null) {
                        c(n10, "Loaded cached settings: ");
                        this.f13818d.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!d.IGNORE_CACHE_EXPIRATION.equals(dVar)) {
                            if (d5.f13805c < currentTimeMillis) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                    Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                                }
                            }
                        }
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            cVar = d5;
                        } catch (Exception e10) {
                            e = e10;
                            cVar = d5;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return cVar;
                        }
                    } else {
                        Log.e("FirebaseCrashlytics", "Failed to parse cached settings data.", null);
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
        return cVar;
    }

    public final c b() {
        return this.h.get();
    }
}
