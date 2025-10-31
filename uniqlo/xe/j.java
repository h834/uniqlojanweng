package xe;

import android.util.Log;
import androidx.annotation.NonNull;
import gh.b;
import java.io.IOException;
import java.util.Objects;

/* compiled from: CrashlyticsAppQualitySessionsSubscriber.java */
/* loaded from: classes2.dex */
public final class j implements gh.b {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f35594a;

    /* renamed from: b, reason: collision with root package name */
    public final i f35595b;

    public j(a0 a0Var, df.d dVar) {
        this.f35594a = a0Var;
        this.f35595b = new i(dVar);
    }

    @Override // gh.b
    public final void a(@NonNull b.C0199b c0199b) {
        String str = "App Quality Sessions session changed: " + c0199b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
        i iVar = this.f35595b;
        String str2 = c0199b.f14798a;
        synchronized (iVar) {
            if (!Objects.equals(iVar.f35586c, str2)) {
                df.d dVar = iVar.f35584a;
                String str3 = iVar.f35585b;
                if (str3 != null && str2 != null) {
                    try {
                        dVar.b(str3, "aqs.".concat(str2)).createNewFile();
                    } catch (IOException e10) {
                        Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e10);
                    }
                }
                iVar.f35586c = str2;
            }
        }
    }

    @Override // gh.b
    public final boolean b() {
        return this.f35594a.b();
    }

    @Override // gh.b
    @NonNull
    public final b.a c() {
        return b.a.CRASHLYTICS;
    }
}
