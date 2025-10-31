package xm;

import android.net.Uri;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xm.m;

/* compiled from: WebViewModel.kt */
/* loaded from: classes2.dex */
public final class r implements m.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f36252a;

    public r(m mVar) {
        this.f36252a = mVar;
    }

    @Override // xm.m.a
    public final void a(Uri uri, @NotNull LinkedHashMap queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        m mVar = this.f36252a;
        mVar.getClass();
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        cl.a aVar = mVar.f36245x;
        xq.b v4 = aVar.d5().v(new o(mVar), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        or.a.a(v4, mVar.f29715i);
        aVar.g1(queryMap);
    }
}
