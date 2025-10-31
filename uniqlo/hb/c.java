package hb;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.internal.w;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class c extends a.AbstractC0105a {
    @Override // com.google.android.gms.common.api.a.AbstractC0105a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, Object obj, com.google.android.gms.common.api.internal.e eVar2, m mVar) {
        return new e(context, looper, eVar, (w) obj, eVar2, mVar);
    }
}
