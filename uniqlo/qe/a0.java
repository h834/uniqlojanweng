package qe;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzal;
import com.google.android.gms.tasks.Task;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class a0 {

    /* renamed from: c, reason: collision with root package name */
    public static final zzal<String> f28329c = zzal.zza("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp");

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f28330d = new a0();

    /* renamed from: a, reason: collision with root package name */
    public Task<String> f28331a;

    /* renamed from: b, reason: collision with root package name */
    public long f28332b = 0;

    public static void a(Context context, Status status) {
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        edit.putInt("statusCode", status.f8490a);
        edit.putString("statusMessage", status.f8491b);
        edit.putLong("timestamp", System.currentTimeMillis());
        edit.commit();
    }

    public static void b(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        zzal<String> zzalVar = f28329c;
        int size = zzalVar.size();
        int i10 = 0;
        while (i10 < size) {
            String str = zzalVar.get(i10);
            i10++;
            edit.remove(str);
        }
        edit.commit();
    }
}
