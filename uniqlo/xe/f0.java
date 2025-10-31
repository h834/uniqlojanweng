package xe;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import xe.g0;
import ye.f;

/* compiled from: IdManager.java */
/* loaded from: classes2.dex */
public final class f0 implements g0 {

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f35570g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = Pattern.quote("/");

    /* renamed from: a, reason: collision with root package name */
    public final lh.d f35571a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f35572b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35573c;

    /* renamed from: d, reason: collision with root package name */
    public final gg.c f35574d;

    /* renamed from: e, reason: collision with root package name */
    public final a0 f35575e;

    /* renamed from: f, reason: collision with root package name */
    public c f35576f;

    public f0(Context context, String str, gg.c cVar, a0 a0Var) {
        if (str != null) {
            this.f35572b = context;
            this.f35573c = str;
            this.f35574d = cVar;
            this.f35575e = a0Var;
            this.f35571a = new lh.d();
            return;
        }
        throw new IllegalArgumentException("appIdentifier must not be null");
    }

    @NonNull
    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f35570g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(3:3|(1:5)|6)|7|(7:19|20|10|11|12|13|14)|9|10|11|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        android.util.Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", r0);
     */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e0 b(boolean z10) {
        String a10;
        ye.f.f37512d.getClass();
        String str = null;
        if (!Boolean.valueOf(!Looper.getMainLooper().isCurrentThread()).booleanValue()) {
            String invoke = ye.e.f37511a.invoke();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", invoke, null);
            }
            f.a aVar = ye.f.f37512d;
        }
        gg.c cVar = this.f35574d;
        if (z10) {
            try {
                a10 = ((gg.f) Tasks.await(cVar.a(), 10000L, TimeUnit.MILLISECONDS)).a();
            } catch (Exception e10) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e10);
            }
            str = (String) Tasks.await(cVar.getId(), 10000L, TimeUnit.MILLISECONDS);
            return new e0(str, a10);
        }
        a10 = null;
        str = (String) Tasks.await(cVar.getId(), 10000L, TimeUnit.MILLISECONDS);
        return new e0(str, a10);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0011, B:13:0x0022, B:17:0x0026, B:19:0x0053, B:21:0x006c, B:23:0x0070, B:24:0x0088, B:26:0x008b, B:28:0x0093, B:29:0x00f3, B:32:0x00a5, B:34:0x00b9, B:38:0x00c4, B:39:0x00d2), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0026 A[Catch: all -> 0x001c, TRY_ENTER, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0011, B:13:0x0022, B:17:0x0026, B:19:0x0053, B:21:0x006c, B:23:0x0070, B:24:0x0088, B:26:0x008b, B:28:0x0093, B:29:0x00f3, B:32:0x00a5, B:34:0x00b9, B:38:0x00c4, B:39:0x00d2), top: B:3:0x0007 }] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized g0.a c() {
        boolean z10;
        String str;
        try {
            c cVar = this.f35576f;
            boolean z11 = false;
            if (cVar != null && (cVar.f35553b != null || !this.f35575e.b())) {
                z10 = false;
                if (z10) {
                    return this.f35576f;
                }
                nd.d dVar = nd.d.f24381w;
                dVar.n("Determining Crashlytics installation ID...");
                SharedPreferences sharedPreferences = this.f35572b.getSharedPreferences("com.google.firebase.crashlytics", 0);
                String string = sharedPreferences.getString("firebase.installation.id", null);
                dVar.n("Cached Firebase Installation ID: " + string);
                if (this.f35575e.b()) {
                    e0 b9 = b(false);
                    dVar.n("Fetched Firebase Installation ID: " + b9.f35565a);
                    if (b9.f35565a == null) {
                        if (string == null) {
                            str = "SYN_" + UUID.randomUUID().toString();
                        } else {
                            str = string;
                        }
                        b9 = new e0(str, null);
                    }
                    if (Objects.equals(b9.f35565a, string)) {
                        this.f35576f = new c(sharedPreferences.getString("crashlytics.installation.id", null), b9.f35565a, b9.f35566b);
                    } else {
                        this.f35576f = new c(a(sharedPreferences, b9.f35565a), b9.f35565a, b9.f35566b);
                    }
                } else {
                    if (string != null && string.startsWith("SYN_")) {
                        z11 = true;
                    }
                    if (z11) {
                        this.f35576f = new c(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
                    } else {
                        this.f35576f = new c(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
                    }
                }
                dVar.n("Install IDs: " + this.f35576f);
                return this.f35576f;
            }
            z10 = true;
            if (z10) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final String d() {
        String str;
        lh.d dVar = this.f35571a;
        Context context = this.f35572b;
        synchronized (dVar) {
            if (dVar.f22458a == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                dVar.f22458a = installerPackageName;
            }
            if ("".equals(dVar.f22458a)) {
                str = null;
            } else {
                str = dVar.f22458a;
            }
        }
        return str;
    }
}
