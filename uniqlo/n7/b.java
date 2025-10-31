package n7;

import android.net.Uri;
import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.p;

/* compiled from: AffiliateDataManager.kt */
/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f24280a;

    public b(@NotNull c remote) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        this.f24280a = remote;
    }

    @Override // n7.a
    @NotNull
    public final p<SPAResponseT<String>> Z(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        c cVar = this.f24280a;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        return cVar.f24281a.a(uri2);
    }
}
