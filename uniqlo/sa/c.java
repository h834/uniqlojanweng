package sa;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzfa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sa.c;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public class c<T extends c> {

    /* renamed from: b, reason: collision with root package name */
    public ta.b f30644b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f30643a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f30645c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f30646d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f30647e = new ArrayList();

    @NonNull
    public final HashMap a() {
        String str;
        HashMap hashMap = new HashMap(this.f30643a);
        ta.b bVar = this.f30644b;
        if (bVar != null) {
            hashMap.putAll(new HashMap(bVar.f31572a));
        }
        Iterator it = this.f30646d.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            hashMap.putAll(((ta.c) it.next()).a(j.a(i10, "&promo")));
            i10++;
        }
        Iterator it2 = this.f30647e.iterator();
        int i11 = 1;
        while (it2.hasNext()) {
            hashMap.putAll(((ta.a) it2.next()).a(j.a(i11, "&pr")));
            i11++;
        }
        int i12 = 1;
        for (Map.Entry entry : this.f30645c.entrySet()) {
            List<ta.a> list = (List) entry.getValue();
            String a10 = j.a(i12, "&il");
            int i13 = 1;
            for (ta.a aVar : list) {
                String valueOf = String.valueOf(a10);
                String valueOf2 = String.valueOf(j.a(i13, "pi"));
                if (valueOf2.length() != 0) {
                    str = valueOf.concat(valueOf2);
                } else {
                    str = new String(valueOf);
                }
                hashMap.putAll(aVar.a(str));
                i13++;
            }
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                hashMap.put(String.valueOf(a10).concat("nm"), (String) entry.getKey());
            }
            i12++;
        }
        return hashMap;
    }

    @NonNull
    public final void b(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            this.f30643a.put(str, str2);
        } else {
            zzfa.zze("HitBuilder.set() called with a null paramName.");
        }
    }

    @NonNull
    public final void c(int i10, @NonNull String str) {
        b(j.a(i10, "&cd"), str);
    }
}
