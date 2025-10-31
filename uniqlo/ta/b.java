package ta;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import sa.p;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f31572a = new HashMap();

    public b() {
        a("&pa", "purchase");
    }

    public final void a(String str, String str2) {
        this.f31572a.put(str, str2);
    }

    @NonNull
    public final String toString() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f31572a.entrySet()) {
            if (((String) entry.getKey()).startsWith("&")) {
                hashMap.put(((String) entry.getKey()).substring(1), (String) entry.getValue());
            } else {
                hashMap.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return p.zzb(hashMap);
    }
}
