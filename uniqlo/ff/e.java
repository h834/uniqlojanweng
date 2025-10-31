package ff;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import l2.m;
import org.json.JSONObject;

/* compiled from: SettingsController.java */
/* loaded from: classes2.dex */
public final class e implements SuccessContinuation<Void, Void> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ye.f f13813a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f13814b;

    public e(f fVar, ye.f fVar2) {
        this.f13814b = fVar;
        this.f13813a = fVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.content.SharedPreferences$Editor] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.io.FileWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // com.google.android.gms.tasks.SuccessContinuation
    @NonNull
    public final Task<Void> then(Void r10) {
        Exception e10;
        ?? r1;
        Closeable closeable;
        JSONObject jSONObject = (JSONObject) this.f13813a.f37515c.f37506a.submit(new a8.g(this, 2)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            f fVar = this.f13814b;
            c d5 = fVar.f13817c.d(jSONObject);
            long j10 = d5.f13805c;
            m mVar = fVar.f13819e;
            mVar.getClass();
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j10);
                r1 = new FileWriter((File) mVar.f22135a);
                try {
                    try {
                        r1.write(jSONObject.toString());
                        r1.flush();
                        closeable = r1;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable2 = r1;
                        xe.g.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e11) {
                    e10 = e11;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e10);
                    closeable = r1;
                    xe.g.b(closeable, "Failed to close settings writer.");
                    f.c(jSONObject, "Loaded settings: ");
                    String str = fVar.f13816b.f13828f;
                    r1 = fVar.f13815a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r1.putString("existing_instance_identifier", str);
                    r1.apply();
                    fVar.h.set(d5);
                    fVar.f13822i.get().trySetResult(d5);
                    return Tasks.forResult(null);
                }
            } catch (Exception e12) {
                e10 = e12;
                r1 = 0;
            } catch (Throwable th3) {
                th = th3;
                xe.g.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            xe.g.b(closeable, "Failed to close settings writer.");
            f.c(jSONObject, "Loaded settings: ");
            String str2 = fVar.f13816b.f13828f;
            r1 = fVar.f13815a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r1.putString("existing_instance_identifier", str2);
            r1.apply();
            fVar.h.set(d5);
            fVar.f13822i.get().trySetResult(d5);
        }
        return Tasks.forResult(null);
    }
}
