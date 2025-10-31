package va;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.internal.auth.zzam;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class g extends a.AbstractC0105a {
    @Override // com.google.android.gms.common.api.a.AbstractC0105a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, Object obj, d.a aVar, d.b bVar) {
        return new zzam(context, looper, eVar, aVar, bVar);
    }
}
