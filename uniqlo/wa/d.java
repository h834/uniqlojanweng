package wa;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.internal.p000authapi.zbo;
import wa.a;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class d extends a.AbstractC0105a {
    @Override // com.google.android.gms.common.api.a.AbstractC0105a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, Object obj, d.a aVar, d.b bVar) {
        return new zbo(context, looper, eVar, (a.C0494a) obj, aVar, bVar);
    }
}
