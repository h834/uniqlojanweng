package yb;

import com.google.android.gms.internal.measurement.zzo;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class w1 implements zzo {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37412a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f37413b;

    public w1(r1 r1Var, String str) {
        this.f37412a = str;
        this.f37413b = r1Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzo
    public final String zza(String str) {
        Map map = (Map) this.f37413b.f37242e.getOrDefault(this.f37412a, null);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
