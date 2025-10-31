package wa;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.p;
import java.util.Arrays;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class c implements a.d {

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public static final c f34131b = new c(new Bundle());

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f34132a;

    public /* synthetic */ c(Bundle bundle) {
        this.f34132a = bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        Bundle bundle = ((c) obj).f34132a;
        Bundle bundle2 = this.f34132a;
        if (bundle2 != null && bundle != null) {
            if (bundle2.size() == bundle.size()) {
                Set<String> keySet = bundle2.keySet();
                if (keySet.containsAll(bundle.keySet())) {
                    for (String str : keySet) {
                        if (!p.a(bundle2.get(str), bundle.get(str))) {
                        }
                    }
                    return true;
                }
            }
        } else if (bundle2 == bundle) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34132a});
    }
}
