package hb;

import android.content.Context;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.common.internal.w;
import com.google.android.gms.internal.base.zaf;
import com.google.android.gms.tasks.Task;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class d extends com.google.android.gms.common.api.c {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a f15765a = new com.google.android.gms.common.api.a("ClientTelemetry.API", new c(), new a.g());

    public d(Context context, w wVar) {
        super(context, (com.google.android.gms.common.api.a<w>) f15765a, wVar, c.a.f8499c);
    }

    public final Task<Void> a(v vVar) {
        s.a aVar = new s.a();
        aVar.f8632c = new fb.d[]{zaf.zaa};
        aVar.f8631b = false;
        aVar.f8630a = new b(vVar, 0);
        return doBestEffortWrite(aVar.a());
    }
}
