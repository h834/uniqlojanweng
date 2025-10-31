package ta;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import sa.p;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f31571a = new HashMap();

    @NonNull
    public final HashMap a(@NonNull String str) {
        String str2;
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f31571a.entrySet()) {
            String valueOf = String.valueOf(str);
            String valueOf2 = String.valueOf((String) entry.getKey());
            if (valueOf2.length() != 0) {
                str2 = valueOf.concat(valueOf2);
            } else {
                str2 = new String(valueOf);
            }
            hashMap.put(str2, (String) entry.getValue());
        }
        return hashMap;
    }

    public final void b(String str, String str2) {
        this.f31571a.put(str, str2);
    }

    @NonNull
    public final String toString() {
        return p.zzb(this.f31571a);
    }
}
