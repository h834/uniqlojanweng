package ab;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.internal.p001authapiphone.zzw;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.0.2 */
/* loaded from: classes.dex */
public final class b extends a.AbstractC0105a {
    @Override // com.google.android.gms.common.api.a.AbstractC0105a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, e eVar, Object obj, com.google.android.gms.common.api.internal.e eVar2, m mVar) {
        return new zzw(context, looper, eVar, eVar2, mVar);
    }
}
