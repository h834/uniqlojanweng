package sa;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class l implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30663a = 1;

    public l() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f30663a) {
            case 0:
                return ((p) obj).getClass().getCanonicalName().compareTo(((p) obj2).getClass().getCanonicalName());
            default:
                return ((Scope) obj).f8484b.compareTo(((Scope) obj2).f8484b);
        }
    }

    public l(int i10) {
    }
}
