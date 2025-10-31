package db;

import android.content.Context;
import com.google.android.gms.internal.base.zau;
import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final ib.a f11924a = new ib.a("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        n.a(context).b();
        Set set = com.google.android.gms.common.api.d.f8502a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            synchronized (com.google.android.gms.common.api.internal.f.f8531z) {
                com.google.android.gms.common.api.internal.f fVar = com.google.android.gms.common.api.internal.f.A;
                if (fVar != null) {
                    fVar.f8540q.incrementAndGet();
                    zau zauVar = fVar.f8544v;
                    zauVar.sendMessageAtFrontOfQueue(zauVar.obtainMessage(10));
                }
            }
            return;
        }
        ((com.google.android.gms.common.api.d) it.next()).getClass();
        throw new UnsupportedOperationException();
    }
}
