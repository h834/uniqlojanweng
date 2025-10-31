package qe;

import com.google.android.gms.internal.p002firebaseauthapi.zzzh;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final ib.a f28446a = new ib.a("GetTokenResultFactory", new String[0]);

    public static pe.g a(String str) {
        Map hashMap;
        try {
            hashMap = x.b(str);
        } catch (zzzh e10) {
            f28446a.b(e10, "Error parsing token claims", new Object[0]);
            hashMap = new HashMap();
        }
        return new pe.g(hashMap);
    }
}
